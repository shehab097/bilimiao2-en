package cn.a10miaomiao.bilimiao.compose.pages.message.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import cn.a10miaomiao.bilimiao.compose.common.translate.rememberTranslatedText
import com.a10miaomiao.bilimiao.comm.utils.NumberUtil
import com.a10miaomiao.bilimiao.comm.utils.UrlUtil
import coil3.compose.AsyncImage

@Composable
internal fun MessageItemBox(
    avatar: String,
    nickname: String,
    actionText: String,
    title: String,
    sourceContent: String,
    time: Long,
    onUserClick: () -> Unit,
    onDetailClick: () -> Unit,
    onMessageClick: (() -> Unit),
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp),
    ) {
        AsyncImage(
            model = UrlUtil.autoHttps(avatar) + "@200w_200h",
            contentDescription = null,
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .clickable(onClick = onUserClick)
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 10.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    buildAnnotatedString {
                        if (nickname.isNotBlank()) {
                            withStyle(
                                style = SpanStyle(
                                    fontWeight = FontWeight.Bold
                                )
                            ) {
                                append(nickname)
                            }
                            if (actionText.isNotBlank() && !actionText.startsWith(" ")) {
                                append(" ")
                            }
                        }
                        append(actionText)
                    },
                    color = MaterialTheme.colorScheme.onBackground,
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier.padding(bottom = 5.dp),
                )
            }
            if (sourceContent.isNotBlank()) {
                val translatedSourceContent = rememberTranslatedText(sourceContent)
                Column(
                    modifier = Modifier
                        .clickable(onClick = onMessageClick)
                        .padding(bottom = 5.dp),
                ) {
                    Text(
                        text = translatedSourceContent ?: sourceContent,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colorScheme.onBackground,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                    if (translatedSourceContent != null) {
                        Text(
                            text = sourceContent,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(top = 2.dp),
                        )
                    }
                }
            }
            Row {
                Text(
                    text = NumberUtil.converCTime(time),
                    color = MaterialTheme.colorScheme.outline,
                    style = MaterialTheme.typography.labelSmall,
                )
            }
        }
        val translatedTitle = rememberTranslatedText(title)
        Column(
            modifier = Modifier
                .width(88.dp)
                .clickable(onClick = onDetailClick),
        ) {
            Text(
                text = translatedTitle ?: title,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodyMedium,
            )
            if (translatedTitle != null) {
                Text(
                    text = title,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.outline,
                    style = MaterialTheme.typography.labelSmall,
                    modifier = Modifier.padding(top = 2.dp),
                )
            }
        }
    }
}