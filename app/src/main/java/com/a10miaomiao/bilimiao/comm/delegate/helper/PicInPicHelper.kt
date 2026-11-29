package com.a10miaomiao.bilimiao.comm.delegate.helper

import android.app.Activity
import android.app.PictureInPictureParams
import android.app.RemoteAction
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.graphics.drawable.Icon
import android.os.Build
import android.util.Rational
import androidx.annotation.RequiresApi
import androidx.core.content.ContextCompat
import com.a10miaomiao.bilimiao.R

/**
 * Picture-in-picture helper class (simplified, no longer depends on GSY DanmakuVideoPlayer)
 *
 * The new architecture is based on mediamp (ExoPlayer), and picture-in-picture is handled at the Activity level.
 * The video frame is rendered through Compose VideoScaffold and automatically goes fullscreen when entering PiP mode.
 *
 * The original GSY-related player operations (pause/play/seek remote control) are now handled by PlaybackService's MediaSession.
 */
@RequiresApi(Build.VERSION_CODES.O)
class PicInPicHelper(
    val activity: Activity,
) {

    companion object {
        val ACTION_PLAY = "cn.a10miaomiao.bilimiao.action.play"
        val ACTION_PAUSE = "cn.a10miaomiao.bilimiao.action.pause"
        val ACTION_NEXT = "cn.a10miaomiao.bilimiao.action.next"
        val ACTION_PREV = "cn.a10miaomiao.bilimiao.action.prev"
    }

    private val builder = PictureInPictureParams.Builder()

    var isInPictureInPictureMode = false

    private val broadcastReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            // Picture-in-picture remote control is handled by PlaybackService's MediaSession
            // This receiver is kept for compatibility with legacy logic; it can be a no-op in the new architecture
        }
    }

    /**
     * Enter picture-in-picture mode
     * @param aspectRatio Aspect ratio
     */
    fun enterPictureInPictureMode(aspectRatio: Rational) {
        try {
            builder.setAspectRatio(aspectRatio).build()
            activity.enterPictureInPictureMode(
                builder.build()
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun onPictureInPictureModeChanged(isInPictureInPictureMode: Boolean) {
        this.isInPictureInPictureMode = isInPictureInPictureMode
        if (isInPictureInPictureMode) {
            try {
                activity.registerReceiver(
                    broadcastReceiver,
                    IntentFilter().apply {
                        addAction(ACTION_PLAY)
                        addAction(ACTION_PAUSE)
                        addAction(ACTION_NEXT)
                        addAction(ACTION_PREV)
                    },
                    ContextCompat.RECEIVER_NOT_EXPORTED,
                )
            } catch (_: Exception) {
            }
        } else {
            try {
                activity.unregisterReceiver(broadcastReceiver)
            } catch (_: Exception) {
            }
        }
    }
}
