package cn.a10miaomiao.bilimiao.compose.common.translate

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

/**
 * 平台特定实现：使用 Google ML Kit（Android）将中文翻译为英文
 */
internal expect suspend fun platformTranslateZhToEn(text: String): String?

object TextTranslator {
    private const val MAX_CACHE_SIZE = 2000
    private val htmlTagRegex = Regex("<[^>]*>")

    private val cacheLock = Any()
    private val cache = LinkedHashMap<String, String>(256, 0.75f, true)
    private val translateMutexMapLock = Mutex()
    private val keyMutexes = HashMap<String, Mutex>()

    fun containsChinese(text: String): Boolean {
        for (ch in text) {
            if (ch in '\u4e00'..'\u9fff') {
                return true
            }
        }
        return false
    }

    fun normalizeInput(text: String?, stripHtml: Boolean): String? {
        if (text.isNullOrBlank()) return null
        val cleaned = if (stripHtml) {
            text.replace(htmlTagRegex, "").trim()
        } else {
            text.trim()
        }
        if (cleaned.isEmpty() || !containsChinese(cleaned)) return null
        return cleaned
    }

    fun getCached(normalizedText: String): String? {
        synchronized(cacheLock) {
            return cache[normalizedText]
        }
    }

    private fun putCache(normalizedText: String, translated: String) {
        synchronized(cacheLock) {
            cache[normalizedText] = translated
            while (cache.size > MAX_CACHE_SIZE) {
                val eldestKey = cache.entries.iterator().next().key
                cache.remove(eldestKey)
            }
        }
    }

    suspend fun translate(normalizedText: String): String? {
        getCached(normalizedText)?.let { cached ->
            return cached.takeIf { it.isNotBlank() && it != normalizedText }
        }
        val keyMutex = translateMutexMapLock.withLock {
            keyMutexes.getOrPut(normalizedText) { Mutex() }
        }
        return try {
            keyMutex.withLock {
                getCached(normalizedText)?.let { cached ->
                    return@withLock cached.takeIf { it.isNotBlank() && it != normalizedText }
                }
                val result = withContext(Dispatchers.Default) {
                    platformTranslateZhToEn(normalizedText)?.trim()
                }
                if (!result.isNullOrBlank()) {
                    putCache(normalizedText, result)
                    result.takeIf { it != normalizedText }
                } else {
                    null
                }
            }
        } finally {
            translateMutexMapLock.withLock {
                keyMutexes.remove(normalizedText, keyMutex)
            }
        }
    }
}

/**
 * 在 Composable 中异步将中文文本翻译为英文。
 * 如果原文本不含中文或正在翻译中，返回 null；翻译完成后返回英文结果。
 */
@Composable
fun rememberTranslatedText(
    text: String?,
    stripHtml: Boolean = false,
): String? {
    val normalized = remember(text, stripHtml) {
        TextTranslator.normalizeInput(text, stripHtml)
    }
    var translated by remember(normalized) {
        mutableStateOf(
            normalized?.let { key ->
                TextTranslator.getCached(key)?.takeIf { it.isNotBlank() && it != key }
            }
        )
    }
    LaunchedEffect(normalized) {
        if (normalized != null && translated == null) {
            translated = TextTranslator.translate(normalized)
        }
    }
    return translated
}

