package com.a10miaomiao.bilimiao

import android.Manifest
import android.app.Activity
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.ActivityInfo
import android.content.pm.PackageManager
import android.content.res.Configuration
import android.graphics.Color
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.util.TypedValue
import android.view.DisplayCutout
import android.view.View
import android.view.ViewGroup
import android.view.WindowInsets
import android.view.WindowManager
import android.widget.FrameLayout
import android.widget.RelativeLayout
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback
import androidx.activity.compose.setContent
import androidx.activity.result.ActivityResult
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color as ComposeColor
import androidx.browser.customtabs.CustomTabColorSchemeParams
import androidx.browser.customtabs.CustomTabsIntent
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import cn.a10miaomiao.bilimiao.compose.MainActivityComposeHost
import cn.a10miaomiao.bilimiao.compose.MainActivityComposeNavigator
import cn.a10miaomiao.bilimiao.compose.StartViewState
import cn.a10miaomiao.bilimiao.compose.base.BottomSheetState
import cn.a10miaomiao.bilimiao.compose.base.ComposePage
import cn.a10miaomiao.bilimiao.compose.common.ComposeHostBridge
import cn.a10miaomiao.bilimiao.compose.common.WindowSizeState
import cn.a10miaomiao.bilimiao.compose.common.back.AppBackHandler
import cn.a10miaomiao.bilimiao.compose.common.emitter.SharedFlowEmitter
import cn.a10miaomiao.bilimiao.compose.common.mypage.PageConfigState
import cn.a10miaomiao.bilimiao.compose.components.player.BiliVideoScaffold
import com.a10miaomiao.bilimiao.comm.BiliGeetestUtilImpl
import com.a10miaomiao.bilimiao.comm.BilimiaoStatService
import com.a10miaomiao.bilimiao.comm.datastore.SettingConstants
import com.a10miaomiao.bilimiao.comm.datastore.SettingPreferences
import com.a10miaomiao.bilimiao.comm.delegate.player.BasePlayerDelegate
import com.a10miaomiao.bilimiao.comm.delegate.player.PlayerDelegateImpl
import com.a10miaomiao.bilimiao.comm.delegate.theme.ThemeDelegate
import com.a10miaomiao.bilimiao.comm.navigation.openBottomSheet
import com.a10miaomiao.bilimiao.comm.scanner.BilimiaoScanner
import com.a10miaomiao.bilimiao.comm.utils.BiliGeetestUtil
import com.a10miaomiao.bilimiao.comm.utils.ScreenDpiUtil
import cn.a10miaomiao.bilimiao.compose.common.auth.GeetestVerifier
import cn.a10miaomiao.bilimiao.compose.common.auth.GeetestVerifierAndroid
import cn.a10miaomiao.bilimiao.compose.common.proxy.ProxyRepository
import cn.a10miaomiao.bilimiao.compose.common.proxy.ProxyRepositoryAndroid
import cn.a10miaomiao.bilimiao.compose.common.platform.AppInfo
import cn.a10miaomiao.bilimiao.compose.common.platform.AppInfoAndroid
import cn.a10miaomiao.bilimiao.compose.common.platform.DensitySettingLauncher
import cn.a10miaomiao.bilimiao.compose.common.platform.FileStorage
import cn.a10miaomiao.bilimiao.compose.common.platform.FileStorageAndroid
import cn.a10miaomiao.bilimiao.compose.common.download.DownloadManager
import cn.a10miaomiao.bilimiao.compose.common.download.DownloadManagerAndroid
import cn.a10miaomiao.bilimiao.compose.platform.AndroidPlatformContext as ComposePlatformContext
import cn.a10miaomiao.bilimiao.cover.CoverActivity
import com.a10miaomiao.bilimiao.activity.DensitySettingLauncherAndroid
import com.a10miaomiao.bilimiao.config.config
import com.a10miaomiao.bilimiao.service.PlaybackService
import com.a10miaomiao.bilimiao.store.Store
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.common.util.concurrent.ListenableFuture
import com.google.common.util.concurrent.MoreExecutors
import com.materialkolor.hct.Hct
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.mapNotNull
import kotlinx.coroutines.launch
import org.kodein.di.DI
import org.kodein.di.DIAware
import org.kodein.di.bindSingleton
import org.kodein.di.instance

class MainActivity : ComponentActivity(), DIAware {

    override val di: DI = DI.lazy {
        bindSingleton { this@MainActivity }
        store.loadStoreModules(this)
        bindSingleton { startViewState }
        bindSingleton<BasePlayerDelegate> { basePlayerDelegate }
        bindSingleton { themeDelegate }
        bindSingleton { biliGeetestUtil }
        bindSingleton<GeetestVerifier> { GeetestVerifierAndroid(biliGeetestUtil) }
        bindSingleton<ProxyRepository> { ProxyRepositoryAndroid(this@MainActivity) }
        bindSingleton<AppInfo> { AppInfoAndroid(this@MainActivity) }
        bindSingleton<FileStorage> { FileStorageAndroid(this@MainActivity) }
        bindSingleton<DownloadManager> { DownloadManagerAndroid(this@MainActivity) }
        bindSingleton<DensitySettingLauncher> { DensitySettingLauncherAndroid(this@MainActivity) }
    }

    private val store by lazy { Store(this, di) }
    private val themeDelegate by lazy { ThemeDelegate(this, di) }
    private val biliGeetestUtil: BiliGeetestUtil by lazy { BiliGeetestUtilImpl(this, lifecycle) }

    private val messageDialogState = cn.a10miaomiao.bilimiao.compose.components.dialogs.MessageDialogState()
    private val bottomSheetState = BottomSheetState()
    private val pageConfigState = PageConfigState()
    private val emitter = SharedFlowEmitter()
    private val composeNavigator = MainActivityComposeNavigator(
        launchUrl = ::launchWebBrowser,
        scannerLauncher = { callback ->
            BilimiaoScanner.openScanner(
                this,
                themeDelegate.themeColor.toInt(),
                callback,
            )
        },
    )
    private var appBarBackgroundColor by mutableStateOf(ComposeColor.Unspecified)
    private val composeHostBridge = object : ComposeHostBridge {
        override val context: Context
            get() = this@MainActivity

        override val activity: Activity
            get() = this@MainActivity

        override fun finishHost() {
            finish()
        }

        override fun onBackPressed() {
            this@MainActivity.onBackPressed()
        }

        override fun startActivity(intent: Intent) {
            this@MainActivity.startActivity(intent)
        }

        override fun runOnUiThread(action: () -> Unit) {
            this@MainActivity.runOnUiThread(action)
        }
    }
    private val composeHostDi by lazy {
        DI.lazy {
            extend(di)
            bindSingleton<ComposeHostBridge> { composeHostBridge }
            bindSingleton { Bundle() }
            bindSingleton { messageDialogState }
            bindSingleton { emitter }
            bindSingleton { composeNavigator.pageNavigation }
            bindSingleton<cn.a10miaomiao.bilimiao.compose.common.navigation.PageNavigator> { composeNavigator.pageNavigation }
            bindSingleton { bottomSheetState }
        }
    }
    /** MediaController connection to PlaybackService (the notification bar player controller) */
    private var mediaControllerFuture: ListenableFuture<MediaController>? = null
    private var pendingDeepLink: Uri? = null

    /**
     * System back fallback callback: registered on [onBackPressedDispatcher], with lower priority than page-level BackHandler
     * (local back actions such as the comment panel and edit mode are consumed first). Reaching here means there is no local back action,
     * so the Compose layer handles overlays, page navigation (back to home), and double-back-to-exit.
     *
     * Normally overlays have already been handled in [onBackPressed] (which returns false here);
     * this check is kept to cover cases where callers bypass [onBackPressed] and dispatch directly to the dispatcher
     * (such as system predictive back).
     */
    private val globalBackCallback = object : OnBackPressedCallback(true) {
        override fun handleOnBackPressed() {
            if (composeNavigator.handleOverlayBack()) return
            composeNavigator.handleNavigationBack()
        }
    }

    private val startViewState by lazy {
        StartViewState(
            fullScreenPlayer = basePlayerDelegate.fullscreenController.isFullscreen,
            pictureInPicture = basePlayerDelegate.pictureInPicture,
            scope = lifecycleScope,
        )
    }
    /**
     * Platform action context (open link / clipboard / window capabilities)
     *
     * Uses this Activity as the window host: window capabilities such as screen orientation and keep-screen-on act directly on the current window,
     * and are replaced with new instances when the Activity is recreated; it is the same instance injected into [basePlayerDelegate].
     */
    private val composePlatformContext by lazy {
        ComposePlatformContext(this) { aid -> CoverActivity.launch(this, aid) }
    }

    private val basePlayerDelegate: PlayerDelegateImpl by lazy {
        // Initialize platform providers (ExoPlayerMediampPlayer requires AndroidPlatformContext)
        com.a10miaomiao.bilimiao.comm.platform.PlatformProviders.context = com.a10miaomiao.bilimiao.comm.platform.AndroidPlatformContext(application as android.app.Application)
        val playerStore: com.a10miaomiao.bilimiao.comm.store.PlayerStore by di.instance()
        val playListStore: com.a10miaomiao.bilimiao.comm.store.PlayListStore by di.instance()
        val appStore: com.a10miaomiao.bilimiao.comm.store.AppStore by di.instance()
        PlayerDelegateImpl(
            playerStore = playerStore,
            playListStore = playListStore,
            isLockScreenOrientationPortraitProvider = { appStore.state.isLockScreenOrientationPortrait },
            // Window capabilities uniformly go through the Compose-layer PlatformContext (sharing the same instance as the UI)
            setRequestedOrientation = { composePlatformContext.setRequestedOrientation(it) },
        ).also {
            it.createPlayer()
            it.onShowPlayerChanged = { show ->
                startViewState.playerState.setShowPlayer(show)
                findViewById<View>(android.R.id.content).rootWindowInsets?.let(::setWindowInsets)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_NOTHING)
        }
        super.onCreate(savedInstanceState)
        themeDelegate.onCreate(savedInstanceState)

        BilimiaoStatService.setAuthorizedState(this, false)
        BilimiaoStatService.start(this)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                    1
                )
            }
        }

        store.onCreate(savedInstanceState)
        pendingDeepLink = intent.data
        // Global back fallback: runs after page-level BackHandler (registered with lowest priority first),
        // handling page navigation and double-back-to-exit; it never finishes directly when there is no local interception.
        onBackPressedDispatcher.addCallback(this, globalBackCallback)
        initRootView(savedInstanceState)

        lifecycleScope.launch {
            store.appStore.stateFlow.mapNotNull { it.theme }
                .flowOn(Dispatchers.Main)
                .collect {
                    val themeColor = it.color
                    val bgColor = if (it.appBarType == 0) {
                        val hct = Hct.fromInt(themeColor)
                        val isDark = when (it.darkMode) {
                            0 -> themeDelegate.isSystemInDark()
                            1 -> false
                            else -> true
                        }
                        val tone = if (isDark) 20.0 else 90.0
                        Hct.from(hct.hue, 10.0, tone).toInt()
                    } else {
                        config.blockBackgroundColor
                    }
                    themeDelegate.setThemeColor(themeColor)
                    appBarBackgroundColor = ComposeColor(
                        (bgColor and 0x00FFFFFF) or (0xF8000000).toInt()
                    )
                }
        }
        lifecycleScope.launch {
            store.appStore.stateFlow.mapNotNull {
                it.isLockScreenOrientationPortrait
            }.flowOn(Dispatchers.Main).collect {
                if (!basePlayerDelegate.fullscreenController.isFullscreen.value) {
                    requestedOrientation = when (it) {
                        true -> ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
                        else -> ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
                    }
                }
            }
        }
    }

    private fun initRootView(savedInstanceState: Bundle?) {
        basePlayerDelegate.onCreate()
        // Playback session survives across screens: after recreation, restore the player view as long as a playback source still exists (including background playback)
        startViewState.playerState.setShowPlayer(basePlayerDelegate.isOpened())
        updateSmallModePlayerMaxHeight()

        setContent {
            val appState = store.appStore.stateFlow.collectAsState().value
            // Same Activity-level instance injected into PlayerDelegate, so no remember is needed
            val platformContext = composePlatformContext
            MainActivityComposeHost(
                navigator = composeNavigator,
                hostDi = composeHostDi,
                startViewState = startViewState,
                appState = appState,
                pageConfigState = pageConfigState,
                emitter = emitter,
                messageDialogState = messageDialogState,
                bottomSheetState = bottomSheetState,
                platformContext = platformContext,
                playerDelegate = basePlayerDelegate,
                playerContent = {
                    BiliVideoScaffold(
                        delegate = basePlayerDelegate,
                        modifier = Modifier.fillMaxSize(),
                        onBack = { basePlayerDelegate.closePlayer() },
                        onToggleFullscreen = { basePlayerDelegate.fullscreenController.toggleFullscreen() },
                    )
                },
                onBackClick = ::onBackPressed,
                onExitApp = { finish() },
                initialDeepLink = pendingDeepLink,
                onInitialDeepLinkConsumed = {
                    pendingDeepLink = null
                },
                onReady = {
                    pendingDeepLink?.let {
                        if (composeNavigator.navigateByUri(it)) {
                            pendingDeepLink = null
                        }
                    }
                },
            )
        }

        findViewById<View>(android.R.id.content).post {
            val contentView = findViewById<View>(android.R.id.content)
            contentView.rootWindowInsets?.let(::setWindowInsets)
            contentView.setOnApplyWindowInsetsListener { _, insets ->
                setWindowInsets(insets)
                insets
            }
            // Window size fallback event source: works around the system bug where "size-related configuration changes are not dispatched to the View"
            // (this bug causes LocalWindowInfo.containerSize not to refresh). Observed on APIs 30~33;
            // a typical symptom is that after exiting fullscreen from landscape back to portrait, the scaffold layout is still arranged as landscape (the appbar stuck at the side);
            // fixed since API 34, so only register below 34; 34+ continues to use the official currentWindowAdaptiveInfo.
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                if (contentView.width > 0) {
                    WindowSizeState.widthPx.value = contentView.width
                }
                contentView.addOnLayoutChangeListener { _, left, _, right, _, _, _, _, _ ->
                    WindowSizeState.widthPx.value = right - left
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        pendingDeepLink = intent.data
        pendingDeepLink?.let {
            if (composeNavigator.navigateByUri(it)) {
                pendingDeepLink = null
            }
        }
    }



    fun openBottomSheet(page: ComposePage) {
        bottomSheetState.open(page)
    }

    fun goBackHome() {
        composeNavigator.goBackHome()
    }

    fun setWindowInsets(insets: WindowInsets) {
        val left = insets.systemWindowInsetLeft
        val top = insets.systemWindowInsetTop
        val right = insets.stableInsetRight
        val bottom = insets.systemWindowInsetBottom
        val displayCutout = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            insets.displayCutout
        } else {
            null
        }
        setWindowInsets(left, top, right, bottom, displayCutout)
    }

    fun setWindowInsets(
        left: Int,
        top: Int,
        right: Int,
        bottom: Int,
        displayCutout: DisplayCutout?
    ) {
        // PlayerDelegateImpl.setWindowInsets is a no-op (Compose VideoScaffold handles insets itself)
        basePlayerDelegate.setWindowInsets(left, top, right, bottom)
    }

    override fun onResume() {
        super.onResume()
        basePlayerDelegate.onResume()
        startPlaybackService()
        BilimiaoStatService.onResume(this)
    }

    /**
     * Start and bind PlaybackService
     *
     * PlaybackService is a MediaSessionService that holds the MediaSession of the notification bar player controller.
     * The player (ExoPlayer created by PlayerDelegateImpl) is taken over by it via MediaSessionBridge,
     * so here we only need to ensure the service is started (bound via MediaController) and associate it with the player delegate
     * (the notification bar's "Stop" action closes the player accordingly).
     */
    private fun startPlaybackService() {
        val instance = PlaybackService.instance
        if (instance != null) {
            instance.setPlayerDelegate(basePlayerDelegate)
            return
        }
        // If binding is in progress, wait for the callback; if it has completed but the service is gone (e.g. reclaimed by the system), rebind
        mediaControllerFuture?.let {
            if (!it.isDone) return
            MediaController.releaseFuture(it)
        }
        val sessionToken = SessionToken(this, ComponentName(this, PlaybackService::class.java))
        val future = MediaController.Builder(this, sessionToken).buildAsync()
        future.addListener({
            PlaybackService.instance?.setPlayerDelegate(basePlayerDelegate)
        }, MoreExecutors.directExecutor())
        mediaControllerFuture = future
    }

    override fun onPause() {
        super.onPause()
        basePlayerDelegate.onPause()
        BilimiaoStatService.onPause(this)
    }

    override fun onDestroy() {
        mediaControllerFuture?.let { MediaController.releaseFuture(it) }
        mediaControllerFuture = null
        basePlayerDelegate.onDestroy()
        store.onDestroy()
        super.onDestroy()
    }

    override fun onStart() {
        super.onStart()
        basePlayerDelegate.onStart()
    }

    override fun onStop() {
        super.onStop()
        basePlayerDelegate.onStop()
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        when (requestCode) {
            BilimiaoScanner.REQUEST_CODE -> {
                BilimiaoScanner.onActivityResult(ActivityResult(resultCode, data))
            }
        }
    }

    /**
     * Open the system notification settings page
     *
     * minSdk 24, so no version branch is needed: the app-level notification settings entry is [Settings.ACTION_APP_NOTIFICATION_SETTINGS].
     * Some ROMs don't implement this entry, so fall back to the app details page.
     */
    private fun jumpNotificationSetting() {
        runCatching {
            startActivity(
                Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS)
                    .putExtra(Settings.EXTRA_APP_PACKAGE, packageName)
            )
        }.onFailure {
            runCatching {
                startActivity(
                    Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS)
                        .setData(Uri.fromParts("package", packageName, null))
                )
            }
        }
    }

    private fun showNotificationPermissionTips() {
        MaterialAlertDialogBuilder(this).apply {
            setTitle("Request Notification Permission")
            setMessage("Starting with Android 13, you need to grant notification permission. Until you grant this permission to the app, it will not be able to send notifications.\nAffected features: notification bar player controller, download progress notifications")
            setCancelable(false)
            setPositiveButton("Grant") { _, _ ->
                jumpNotificationSetting()
            }
            setNegativeButton("Deny", null)
        }.show()
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 1) {
            val i = permissions.indexOf(Manifest.permission.POST_NOTIFICATIONS)
            if (i != -1 && grantResults[i] != PackageManager.PERMISSION_GRANTED) {
                showNotificationPermissionTips()
            }
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onPictureInPictureModeChanged(
        isInPictureInPictureMode: Boolean,
        newConfig: Configuration
    ) {
        super.onPictureInPictureModeChanged(isInPictureInPictureMode, newConfig)
        basePlayerDelegate.onPictureInPictureModeChanged(isInPictureInPictureMode)
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        startViewState.playerState.setOrientation(newConfig.orientation)
        updateSmallModePlayerMaxHeight()
        basePlayerDelegate.onConfigurationChanged(newConfig.orientation)
        basePlayerDelegate.fullscreenController.onOrientationChanged(newConfig.orientation)
        findViewById<View>(android.R.id.content).rootWindowInsets?.let(::setWindowInsets)
    }

    override fun onBackPressed() {
        // Fully equivalent to the system back action: overlays (BottomSheet / fullscreen playback / search box / drawer) are handled first,
        // and the rest is delegated to the system dispatcher (page-level BackHandler → navigation and exit in globalBackCallback).
        // The app bar back button also goes through here, so the two behave consistently.
        if (composeNavigator.handleOverlayBack()) return
        super.onBackPressed()
    }

    override fun attachBaseContext(newBase: Context) {
        val configuration = newBase.resources.configuration
        ScreenDpiUtil.readCustomConfiguration(configuration)
        val newContext = newBase.createConfigurationContext(configuration)
        super.attachBaseContext(newContext)
    }

    private fun launchWebBrowser(uri: Uri) {
        val typedValue = TypedValue()
        val attrId = com.google.android.material.R.attr.colorSurfaceVariant
        theme.resolveAttribute(attrId, typedValue, true)
        val intent = CustomTabsIntent.Builder()
            .setDefaultColorSchemeParams(
                CustomTabColorSchemeParams.Builder()
                    .setToolbarColor(ContextCompat.getColor(this, typedValue.resourceId))
                    .build()
            )
            .build()
        intent.launchUrl(this, uri)
    }

    /**
     * Update the portrait mini-window player height (limited by screen size and video aspect ratio)
     *
     * Called on configuration changes / video aspect ratio changes; writes to [PlayerState.setSmallModePlayerHeight].
     */
    private fun updateSmallModePlayerMaxHeight() {
        val metrics = resources.displayMetrics
        val playerState = startViewState.playerState
        val minHeightPx = (200 * metrics.density).toInt()
        val maxHeightPx = minOf(
            (metrics.widthPixels / playerState.playerVideoRatio).toInt(),
            metrics.heightPixels / 2,
        ).coerceAtLeast(minHeightPx)
        val currentHeightPx = playerState.portraitPlayerLayoutState.currentHeightPx
            .coerceIn(minHeightPx, maxHeightPx)
        playerState.setSmallModePlayerHeight(minHeightPx, currentHeightPx, maxHeightPx)
    }
}
