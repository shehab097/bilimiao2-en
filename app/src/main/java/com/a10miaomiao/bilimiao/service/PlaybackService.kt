package com.a10miaomiao.bilimiao.service

import android.app.PendingIntent
import android.content.Intent
import android.os.Build
import androidx.annotation.OptIn
import androidx.media3.common.ForwardingPlayer
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.session.MediaSession
import androidx.media3.session.MediaSessionService
import com.a10miaomiao.bilimiao.MainActivity
import com.a10miaomiao.bilimiao.comm.datastore.SettingPreferences
import com.a10miaomiao.bilimiao.comm.datastore.appDataStore
import com.a10miaomiao.bilimiao.comm.delegate.player.BasePlayerDelegate
import com.a10miaomiao.bilimiao.comm.delegate.player.MediaSessionBridge
import com.a10miaomiao.bilimiao.comm.utils.miaoLogger
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class PlaybackService : MediaSessionService(), MediaSession.Callback, MediaSessionBridge.Connector {

    companion object {
        var instance: PlaybackService? = null
            private set
    }

    private var exoPlayer: ExoPlayer? = null

    /**
     * Service-owned placeholder player
     *
     * Handed to the MediaSession before the real player (PlayerDelegateImpl's ExoPlayer) takes over,
     * so the MediaSession doesn't have to hold a nullable player; released immediately after the real player takes over.
     */
    private var defaultPlayer: ExoPlayer? = null
    private var mediaSession: MediaSession? = null

    private val serviceJob = SupervisorJob()
    private val serviceScope = CoroutineScope(Dispatchers.Main + serviceJob)

    private var showNotification = true
    private var playerDelegate: BasePlayerDelegate? = null

    override fun onCreate() {
        super.onCreate()
        instance = this
        initializeSessionAndPlayer()
        // Establish a bridge with the player: take over immediately if the player already exists, otherwise wait for its creation callback
        MediaSessionBridge.registerConnector(this)
        serviceScope.launch {
            initPlayerSetting()
        }
    }

    private suspend fun initPlayerSetting() {
        var isInitial = true
        appDataStore.data.map {
            it[SettingPreferences.PlayerNotification] ?: true
        }.collect {
            showNotification = it
            if (isInitial) {
                isInitial = false
            } else {
                if (showNotification) {
                    exoPlayer?.let {
                        mediaSession?.player = MyForwardingPlayer(it)
                    }
                    // MediaSession has switched back to the real player; release the placeholder player used while it was disabled
                    defaultPlayer?.takeIf { it !== exoPlayer }?.release()
                    defaultPlayer = null
                } else {
                    // Disable the notification bar controller: MediaSession switches to a placeholder player that doesn't play
                    val blankPlayer = defaultPlayer ?: defaultExoPlayer().also { defaultPlayer = it }
                    mediaSession?.player = blankPlayer
                }
            }
        }
    }

    private fun initializeSessionAndPlayer() {
        val player = defaultExoPlayer()
        val intent = Intent(this, MainActivity::class.java)
        val pIntent: PendingIntent = PendingIntent.getActivity(
            this,
            1,
            intent,
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                PendingIntent.FLAG_MUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
            } else {
                PendingIntent.FLAG_UPDATE_CURRENT
            }
        )
        mediaSession = MediaSession.Builder(this, player)
            .setCallback(this)
            .setSessionActivity(pIntent)
            .build()
        defaultPlayer = player
        exoPlayer = player
    }

    /**
     * Take over the player ([MediaSessionBridge.Connector] callback)
     *
     * The player instance is created and held by PlayerDelegateImpl; the service only hands it to the MediaSession,
     * and media3 automatically generates the notification bar player controller during playback. Taking over the same instance repeatedly is idempotent.
     */
    override fun attachPlayer(player: ExoPlayer) {
        if (exoPlayer === player) {
            if (showNotification) {
                mediaSession?.player = MyForwardingPlayer(player)
            }
            return
        }
        exoPlayer = player
        if (showNotification) {
            // First switch MediaSession to the real player, then release the service-created placeholder player;
            // while the notification bar controller is disabled, the placeholder player is still held by MediaSession and is released when re-enabled
            mediaSession?.player = MyForwardingPlayer(player)
            defaultPlayer?.takeIf { it !== player }?.release()
            defaultPlayer = null
        }
    }

    fun setPlayerDelegate(delegate: BasePlayerDelegate) {
        playerDelegate = delegate
    }

    private fun defaultExoPlayer() = ExoPlayer.Builder(this).build()

    // The user dismissed the app from the recent tasks
    override fun onTaskRemoved(rootIntent: Intent?) {
//        val player = mediaSession?.player!!
//        if (!player.playWhenReady
//            || player.mediaItemCount == 0
//            || player.playbackState == Player.STATE_ENDED) {
//            // Stop the service if not playing, continue playing in the background
//            // otherwise.
//            stopSelf()
//        }
    }

    override fun onGetSession(controllerInfo: MediaSession.ControllerInfo): MediaSession? {
        return mediaSession
    }

    // Remember to release the player and media session in onDestroy
    override fun onDestroy() {
        MediaSessionBridge.unregisterConnector(this)
        // First release the MediaSession (drop the reference to the player), then release the service-created placeholder player;
        // the external player is held by PlayerDelegateImpl and is not the service's responsibility to release
        mediaSession?.release()
        mediaSession = null
        defaultPlayer?.release()
        defaultPlayer = null
        instance = null
        super.onDestroy()
        miaoLogger() debug "PlaybackService.onDestroy"
    }

    @OptIn(UnstableApi::class)
    inner class MyForwardingPlayer(player: Player) : ForwardingPlayer(player) {
        override fun stop() {
            super.stop()
            playerDelegate?.closePlayer()
        }
    }

}