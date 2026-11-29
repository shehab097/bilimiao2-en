package com.a10miaomiao.bilimiao

import android.content.Context
import android.content.Intent
import android.content.pm.ApplicationInfo
import android.content.pm.PackageManager
import android.os.Build
import android.os.Looper
import android.widget.Toast
import androidx.core.content.pm.PackageInfoCompat
import com.a10miaomiao.bilimiao.activity.LogViewerActivity
import com.a10miaomiao.bilimiao.comm.BilimiaoStatService
import com.a10miaomiao.bilimiao.comm.utils.miaoLogger
import java.text.SimpleDateFormat
import java.util.*
import kotlin.system.exitProcess


/**
 * Reference: https://www.jianshu.com/p/0ea4615674f0
 */
class AppCrashHandler private constructor(
    private val context: Context
) : Thread.UncaughtExceptionHandler {
    // Used for formatting dates
    private val mDateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
    private val appChannel = context.packageManager
        .getApplicationInfo(
            context.packageName,
            PackageManager.GET_META_DATA
        ).metaData.getString("app_channel") ?: "Unknown"

    // Singleton pattern
    companion object {
        private var instance: AppCrashHandler? = null
        fun getInstance(context: Context): AppCrashHandler? {
            if (instance == null) {
                synchronized(AppCrashHandler::class) {
                    instance = AppCrashHandler(context)
                }
            }
            return instance
        }
    }

    /**
     * Constructor initialization
     */
    init {
        // Set this class as the app's default uncaught exception handler
        Thread.setDefaultUncaughtExceptionHandler(this)
    }

    /**
     * Called when an UncaughtException occurs
     * @param t
     * @param e
     */
    override fun uncaughtException(t: Thread, e: Throwable) {
        handleException(e)
        try {
            Thread.sleep(2000)
        } catch (e: Exception) {
        }
        exitProcess(0)
    }

    /**
     * Custom error handling
     * @param e
     */
    private fun handleException(e: Throwable) {
        miaoLogger() error e.message
        e.printStackTrace()
        Thread {
            Looper.prepare()
            Toast.makeText(context, "The app crashed, meow >﹏<", Toast.LENGTH_SHORT).show()
            Looper.loop()
        }.start()

        // Navigate to the log viewer screen
        val intent = Intent(context, LogViewerActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
        intent.putExtra("log_summary", getLogSummary(e))
        context.startActivity(intent)
        /**
         * You can perform some business operations here,
         * such as saving the crash log to a file, etc.
         */
        BilimiaoStatService.recordException(context, e)
    }

    /**
     * Collect parameter information
     * @param info
     */
    private fun putInfoToMap(info: MutableMap<String, String>) {
        info["Device model"] = Build.MODEL
        info["Device brand"] = Build.BOARD
        info["Hardware name"] = Build.HARDWARE
        info["Hardware manufacturer"] = Build.MANUFACTURER
        info["System version"] = Build.VERSION.RELEASE
        info["System version code"] = "${Build.VERSION.SDK_INT}"
        info["Channel"] = appChannel

        val pm = context.packageManager
        val pi = pm.getPackageInfo(context.packageName, PackageManager.GET_ACTIVITIES)
        if (pi != null) {
            info["App version"] = pi.versionName ?: "unknown"
            info["App version code"] = "${PackageInfoCompat.getLongVersionCode(pi)}"
        }
    }

    /**
     * Get log header information
     * @return StringBuffer
     */
    private fun getLogHeader(): StringBuffer {
        val info = LinkedHashMap<String, String>()
        val sb = StringBuffer()
        sb.append(">>>>Time: ${mDateFormat.format(Date())}\n")
        putInfoToMap(info)
        info.entries.forEach {
            sb.append("${it.key}: ${it.value}\n")
        }
        return sb
    }

    /**
     * Get log summary
     * @param e
     * @return Log summary
     */
    private fun getLogSummary(e: Throwable): String {
        val sb = getLogHeader().append("\n")
        sb.append("Exception class: ${e.javaClass}\n")
        sb.append("Exception message: ${e.message}\n\n")
        for (i in e.stackTrace.indices) {
            sb.append("****Stack trace ${i + 1}\n")
            sb.append("Class name: ${e.stackTrace[i].className}\n")
            sb.append("Method: ${e.stackTrace[i].methodName}\n")
            sb.append("File: ${e.stackTrace[i].fileName}\n")
            sb.append("Line: ${e.stackTrace[i].lineNumber}\n\n")
        }
        return sb.toString().trim()
    }
}
