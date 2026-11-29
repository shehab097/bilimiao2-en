package com.a10miaomiao.bilimiao.comm

import android.app.Activity
import android.util.Log
import android.widget.Toast
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.OnLifecycleEvent
import androidx.lifecycle.coroutineScope
import com.a10miaomiao.bilimiao.comm.miao.MiaoJson
import com.a10miaomiao.bilimiao.comm.network.MiaoHttp
import com.a10miaomiao.bilimiao.comm.utils.BiliGeetestUtil
import com.geetest.sdk.GT3ConfigBean
import com.geetest.sdk.GT3ErrorBean
import com.geetest.sdk.GT3GeetestUtils
import com.geetest.sdk.GT3Listener
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.json.JSONObject

class BiliGeetestUtilImpl(
    val activity: Activity,
    val lifecycle: Lifecycle,
) : BiliGeetestUtil, DefaultLifecycleObserver {

    private val TAG = "BiliGeetestUtilImpl"

    private var gtCallBack: BiliGeetestUtil.GTCallBack? = null

//    var recaptchaToken = ""

    private val gt3Listener = object : GT3Listener() {
        /**
         * Captcha loaded
         * @param duration Loading time and version info, in JSON format
         */
        override fun onDialogReady(duration: String) {
            Log.e(TAG, "GT3BaseListener-->onDialogReady-->$duration")
        }

        /**
         * Image captcha result callback
         * @param code 1 = success, 0 = failure
         */
        override fun onReceiveCaptchaCode(code: Int) {
            Log.e(TAG, "GT3BaseListener-->onReceiveCaptchaCode-->$code")
        }

        /**
         * Custom api2 callback
         * @param result api2 request upload parameters
         */
        override fun onDialogResult(result: String) {
            lifecycle.coroutineScope.launch(Dispatchers.Main) {
                try {
                    val resultBean = MiaoJson.fromJson<BiliGeetestUtil.GT3ResultBean>(result)
                    gtCallBack?.onGTDialogResult(resultBean)
                    gt3GeetestUtils.showSuccessDialog()
                } catch (e: Exception) {
                    Toast.makeText(activity, "Verification callback error: ${e.message ?: e.toString()}", Toast.LENGTH_SHORT)
                        .show()
                    gt3GeetestUtils.showFailedDialog()
                }
            }
            // Enable custom api2 logic
        }

        /**
         * Statistics info, see the integration docs
         * @param result
         */
        override fun onStatistics(result: String) {
            Log.e(TAG, "GT3BaseListener-->onStatistics-->$result")
        }

        /**
         * Captcha closed
         * @param num 1 = closed via the captcha close button, 2 = closed by tapping the screen, 3 = closed via the back key
         */
        override fun onClosed(num: Int) {
        }

        /**
         * Verification success callback
         * @param result
         */
        override fun onSuccess(result: String) {
            Log.e(TAG, "GT3BaseListener-->onSuccess-->$result")
        }

        /**
         * Verification failure callback
         * @param errorBean Version, error code, error description, etc.
         */
        override fun onFailed(errorBean: GT3ErrorBean) {
            Toast.makeText(activity, "Verification failed: ${errorBean.errorDesc}", Toast.LENGTH_SHORT)
                .show()
            gt3GeetestUtils.dismissGeetestDialog()
            Log.e(TAG, "GT3BaseListener-->onFailed-->$errorBean")
        }

        /**
         * Custom api1 callback
         */
        override fun onButtonClick() {
            lifecycle.coroutineScope.launch(Dispatchers.Main) {
                try {
                    val api1Json = gtCallBack?.getGTApiJson()
                    if (api1Json == null) {
                        gt3GeetestUtils.dismissGeetestDialog()
                    } else {
                        gt3ConfigBean.api1Json = api1Json
                        // Continue verification
                        gt3GeetestUtils.getGeetest()
                    }
                } catch (e: Exception) {
                    Toast.makeText(activity, "Network error: $e", Toast.LENGTH_SHORT)
                        .show()
                    gt3GeetestUtils.dismissGeetestDialog()
                    e.printStackTrace()
                }
            }
        }
    }

    // Configure the GT3ConfigBean file; this can also be done before calling startCustomFlow
    private val gt3ConfigBean = GT3ConfigBean()

    private val gt3GeetestUtils = GT3GeetestUtils(activity)

    init {
        gt3ConfigBean.run {
            pattern = 1;
            // Whether the dialog dismisses when tapping the gray area; defaults to not dismissing
            isCanceledOnTouchOutside = false;
            // Set the language; if null, use the system default language
            lang = null;
            // Set the WebView loading timeout in milliseconds (default 10000); only applies to static file loading, not prior HTTP requests
            timeout = 10000;
            // Set the WebView request timeout (user selects or slides to complete; the frontend requests the backend API), in milliseconds, default 10000
            webviewTimeout = 10000;
            listener = gt3Listener
        }
        gt3GeetestUtils.init(gt3ConfigBean)
        lifecycle.addObserver(this)
    }

    override fun startCustomFlow(callBack: BiliGeetestUtil.GTCallBack) {
        this.gtCallBack = callBack
        // Start verification
        gt3GeetestUtils.startCustomFlow()
    }

    override fun onDestroy(owner: LifecycleOwner) {
        super.onDestroy(owner)
        gt3GeetestUtils.destory()
    }
}