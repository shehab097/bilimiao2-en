package com.a10miaomiao.bilimiao.comm

import android.app.Activity
import android.content.Context
import com.baidu.mobstat.StatService

/**
 * bilimiao statistics service
 * Currently integrated with Baidu Mobile Statistics
 */
object BilimiaoStatService {

    fun recordException(context: Context, e: Throwable) {
        StatService.recordException(context, e)
    }

    fun setAuthorizedState(activity: Activity, agree: Boolean) {
        StatService.setAuthorizedState(activity, agree)
    }

    fun start(activity: Activity) {
        StatService.start(activity)
    }
    fun onResume(activity: Activity) {
        StatService.onResume(activity)
    }

    fun onPause(activity: Activity) {
        StatService.onPause(activity)
    }
}
