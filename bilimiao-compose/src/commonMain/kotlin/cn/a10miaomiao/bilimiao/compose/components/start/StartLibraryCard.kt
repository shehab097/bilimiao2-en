package cn.a10miaomiao.bilimiao.compose.components.start

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import org.jetbrains.compose.resources.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import bilimiao.bilimiao_compose.generated.resources.Res
import bilimiao.bilimiao_compose.generated.resources.ic_nav_watchlater
import bilimiao.bilimiao_compose.generated.resources.ic_nav_history
import bilimiao.bilimiao_compose.generated.resources.ic_nav_fav
import bilimiao.bilimiao_compose.generated.resources.ic_nav_bangumi
import org.jetbrains.compose.resources.DrawableResource
import cn.a10miaomiao.bilimiao.compose.base.ComposePage
import cn.a10miaomiao.bilimiao.compose.common.translate.rememberTranslatedText
import cn.a10miaomiao.bilimiao.compose.components.miao.MiaoOutlinedCard
import cn.a10miaomiao.bilimiao.compose.pages.mine.HistoryPage
import cn.a10miaomiao.bilimiao.compose.pages.mine.MyBangumiPage
import cn.a10miaomiao.bilimiao.compose.pages.mine.WatchLaterPage
import cn.a10miaomiao.bilimiao.compose.pages.user.UserFavouriteDetailPage
import cn.a10miaomiao.bilimiao.compose.pages.user.UserFavouritePage
import cn.a10miaomiao.bilimiao.compose.pages.video.VideoDetailPage
import com.a10miaomiao.bilimiao.comm.store.UserLibraryStore
import com.a10miaomiao.bilimiao.comm.toast.GlobalToaster
import org.kodein.di.compose.rememberInstance


@Composable
fun StartLibraryCard(
    userId: Long?,
    navigateTo: (ComposePage) -> Unit,
) {
    val userLibraryStore by rememberInstance<UserLibraryStore>()
    val userLibraryState by userLibraryStore.stateFlow.collectAsState()
    val isLogin = userId != null
    BoxWithConstraints {
        val columnCount = if (maxWidth < 300.dp) 1 else 2
        val items = listOf<@Composable (Long?, Boolean, UserLibraryStore.State, (ComposePage) -> Unit) -> Unit>(
            ::LibraryFavouriteCard,
            ::LibraryBangumiCard,
            ::LibraryHistoryCard,
            ::LibraryWatchLaterCard,
        )
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items.chunked(columnCount).forEach { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    rowItems.forEach { item ->
                        Box(
                            modifier = Modifier.weight(1f),
                        ) {
                            item(userId, isLogin, userLibraryState, navigateTo)
                        }
                    }
                    if (rowItems.size < columnCount) {
                        repeat(columnCount - rowItems.size) {
                            Box(
                                modifier = Modifier.weight(1f),
                            ) {}
                        }
                    }
                }
            }
        }
    }
}


@Composable
private fun LibraryFavouriteCard(
    userId: Long?,
    isLogin: Boolean,
    userLibraryState: UserLibraryStore.State,
    navigateTo: (ComposePage) -> Unit,
) {
    LibraryItemCard(
        "Favorites",
        Res.drawable.ic_nav_fav,
        onClick = {
            if (userId != null) {
                navigateTo(UserFavouritePage(userId.toString()))
            } else {
                GlobalToaster.show("Please log in first")
            }
        },
    ) {
        if (isLogin) {
            val favourite = userLibraryState.favourite
            Text(
                text = favourite.defaultFavTitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .clickable {
                        if (favourite.defaultFavId.isNotEmpty()) {
                            navigateTo(
                                UserFavouriteDetailPage(
                                    id = favourite.defaultFavId,
                                    title = favourite.defaultFavTitle,
                                )
                            )
                        } else {
                            GlobalToaster.show("No default favorites folder")
                        }
                    }
                    .padding(vertical = 4.dp, horizontal = 8.dp)
            )
            Text(
                text = "Subscriptions",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .clickable {
                        if (userId != null) {
                            navigateTo(UserFavouritePage(
                                mid = userId.toString(),
                                type = "collected"
                            ))
                        } else {
                            GlobalToaster.show("Please log in first")
                        }
                    }
                    .padding(vertical = 4.dp, horizontal = 8.dp)
            )
        } else {
            Text(
                text = "Not logged in",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.outline,
            )
        }
    }
}


@Composable
private fun LibraryBangumiCard(
    userId: Long?,
    isLogin: Boolean,
    userLibraryState: UserLibraryStore.State,
    navigateTo: (ComposePage) -> Unit,
) {
    LibraryItemCard(
        "Following",
        Res.drawable.ic_nav_bangumi,
        onClick = {
            if (userId != null) {
                navigateTo(MyBangumiPage())
            } else {
                GlobalToaster.show("Please log in first")
            }
        },
    ) {
        if (isLogin) {
            Text(
                text = "My Anime",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .clickable {
                        navigateTo(MyBangumiPage(
                           type = "bangumi",
                        ))
                    }
                    .padding(vertical = 4.dp, horizontal = 8.dp)
            )
            Text(
                text = "My Shows",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .clickable {
                        navigateTo(MyBangumiPage(
                            type = "cinema",
                        ))
                    }
                    .padding(vertical = 4.dp, horizontal = 8.dp)
            )
        } else {
            Text(
                text = "Not logged in",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.outline,
            )
        }
    }
}


@Composable
private fun LibraryHistoryCard(
    userId: Long?,
    isLogin: Boolean,
    userLibraryState: UserLibraryStore.State,
    navigateTo: (ComposePage) -> Unit,
) {
    LibraryItemCard(
        "History",
        Res.drawable.ic_nav_history,
        onClick = {
            navigateTo(HistoryPage())
        },
    ) {
        userLibraryState.history.forEach {
            val translatedTitle = rememberTranslatedText(it.title)
            Text(
                text = translatedTitle ?: it.title,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .clickable {
                        navigateTo(VideoDetailPage(
                            id = it.aid.toString(),
                        ))
                    }
                    .padding(vertical = 4.dp, horizontal = 8.dp)
            )
        }
        if (userLibraryState.history.isEmpty()) {
            Text(
                text = "No history",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.outline,
            )
            // 占位
            Text(
                modifier = Modifier
                    .padding(vertical = 4.dp, horizontal = 8.dp),
                text = "",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.outline,
            )
        }
    }
}


@Composable
private fun LibraryWatchLaterCard(
    userId: Long?,
    isLogin: Boolean,
    userLibraryState: UserLibraryStore.State,
    navigateTo: (ComposePage) -> Unit,
) {
    LibraryItemCard(
        "Watch Later",
        Res.drawable.ic_nav_watchlater,
        onClick = {
            if (userId != null) {
                navigateTo(WatchLaterPage())
            } else {
                GlobalToaster.show("Please log in first")
            }
        },
    ) {
        if (isLogin) {
            userLibraryState.watchLater.forEach {
                val translatedTitle = rememberTranslatedText(it.title)
                Text(
                    text = translatedTitle ?: it.title,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .clickable {
                            navigateTo(VideoDetailPage(
                                id = it.aid.toString(),
                            ))
                        }
                        .padding(vertical = 4.dp, horizontal = 8.dp)
                )
            }
            if (userLibraryState.watchLater.isEmpty()) {
                Text(
                    modifier = Modifier
                        .padding(vertical = 4.dp, horizontal = 8.dp),
                    text = "No watch later items",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.outline,
                )
                // 占位
                Text(
                    modifier = Modifier
                        .padding(vertical = 4.dp, horizontal = 8.dp),
                    text = "",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.outline,
                )
            }
        } else {
            Text(
                text = "Not logged in",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.outline,
            )
        }
    }
}


@Composable
private fun LibraryItemCard(
    cardName: String,
    iconResId: DrawableResource,
    onClick: () -> Unit,
    content: @Composable ColumnScope.() -> Unit
) {
    MiaoOutlinedCard(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
        ) {
            Image(
                modifier = Modifier
                    .size(30.dp)
                    .padding(end = 8.dp),
                painter = painterResource(iconResId),
                contentDescription = null,
            )
            Text(
                text = cardName,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
        Column(
            modifier = Modifier
                .padding(horizontal = 8.dp)
                .padding(bottom = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            content = content,
        )
    }
}
