package cn.a10miaomiao.bilimiao.compose.components.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun ListStateBox(
    modifier: Modifier = Modifier,
    loading: Boolean = false,
    finished: Boolean = false,
    fail: String? = null,
    listData: List<*>? = null,
    loadMore: () -> Unit = {},
) {
    Box(modifier) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            if (finished) {
                Text(
                    "No more items",
                    modifier = Modifier.padding(start = 5.dp),
                    color = MaterialTheme.colorScheme.outline,
                    fontSize = 14.sp,
                )
            } else if (fail?.isNotBlank() == true) {
                TextButton(onClick = loadMore) {
                    Text(
                        fail,
                        modifier = Modifier.padding(start = 5.dp),
                        color = MaterialTheme.colorScheme.outline,
                        fontSize = 14.sp,
                    )
                }
            } else if (loading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    strokeWidth = 3.dp,
                )
                Text(
                    "Loading...",
                    modifier = Modifier.padding(start = 5.dp),
                    color = MaterialTheme.colorScheme.outline,
                    fontSize = 14.sp,
                )
            } else if (listData?.size == 0){
                Text(
                    "Nothing here",
                    modifier = Modifier.padding(start = 5.dp),
                    color = MaterialTheme.colorScheme.outline,
                    fontSize = 14.sp,
                )
            } else {
                TextButton(onClick = loadMore) {
                    Text(
                        "Load more",
                        modifier = Modifier.padding(start = 5.dp),
                        color = MaterialTheme.colorScheme.outline,
                        fontSize = 14.sp,
                    )
                }
            }
        }
    }
    LaunchedEffect(Unit) {
        if (!loading && !finished && fail != null && listData?.size != 0) {
            loadMore()
        }
    }
}