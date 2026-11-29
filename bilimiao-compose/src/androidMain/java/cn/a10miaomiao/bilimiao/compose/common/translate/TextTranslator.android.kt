package cn.a10miaomiao.bilimiao.compose.common.translate

import com.google.android.gms.tasks.Task
import com.google.mlkit.common.model.DownloadConditions
import com.google.mlkit.nl.translate.TranslateLanguage
import com.google.mlkit.nl.translate.Translation
import com.google.mlkit.nl.translate.Translator
import com.google.mlkit.nl.translate.TranslatorOptions
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

private object AndroidMlKitTranslatorHolder {
    private val options = TranslatorOptions.Builder()
        .setSourceLanguage(TranslateLanguage.CHINESE)
        .setTargetLanguage(TranslateLanguage.ENGLISH)
        .build()

    private val translator: Translator by lazy {
        Translation.getClient(options)
    }

    private val modelMutex = Mutex()
    @Volatile
    private var isModelReady = false

    private suspend fun ensureModelReady(): Boolean {
        if (isModelReady) return true
        return modelMutex.withLock {
            if (isModelReady) return@withLock true
            try {
                val conditions = DownloadConditions.Builder().build()
                translator.downloadModelIfNeeded(conditions).awaitTask()
                isModelReady = true
                true
            } catch (_: Exception) {
                false
            }
        }
    }

    suspend fun translate(text: String): String? {
        if (!ensureModelReady()) return null
        return try {
            translator.translate(text).awaitTask()
        } catch (_: Exception) {
            null
        }
    }
}

private suspend fun <T> Task<T>.awaitTask(): T = suspendCancellableCoroutine { cont ->
    addOnSuccessListener { result ->
        if (cont.isActive) {
            cont.resume(result)
        }
    }
    addOnFailureListener { e ->
        if (cont.isActive) {
            cont.resumeWithException(e)
        }
    }
    addOnCanceledListener {
        if (cont.isActive) {
            cont.cancel()
        }
    }
}

internal actual suspend fun platformTranslateZhToEn(text: String): String? {
    return AndroidMlKitTranslatorHolder.translate(text)
}

