package cn.a10miaomiao.bilimiao.compose.pages.time.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cn.a10miaomiao.bilimiao.compose.pages.time.TimeSettingViewMode

@Composable
internal fun CurrentTime(
    viewModel: TimeSettingViewMode
) {
    val currentTime = viewModel.currentTime.collectAsState()
    val timeFrom = currentTime.value.timeFrom
    val timeTo = currentTime.value.timeTo

    val text = when (timeTo.month) {
        1, 2, 3, -> "Spring\nis coming soon.\nThe spring I met you\nis coming soon.\n"
        4 -> "April\nis still the same April.\nYet this spring,\nonly the accompaniment remains,\nwith no more melody of strings.\nA spring without you\nhas come."
        5, 6, 7 -> "The ordinary days we live through\nmay actually be a series of miracles."
        8 -> "Believing that we will meet again\nin August, ten years from now."
        9, 10 -> "The day before yesterday I saw a rabbit,\nyesterday a deer,\nand today,\nyou."
        11, 12 -> "This is the choice of Steins;Gate."
        else -> "hello world"
    }

    Column() {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 40.dp, top = 20.dp, bottom = 20.dp),
        ) {
            Text(
                color = MaterialTheme.colorScheme.outline,
                fontSize = 14.sp,
                text = text
            )
        }
        Text(
            text = "Selected timeline: ${timeFrom.getValue("-")} to ${timeTo.getValue("-")}",
            fontSize = 15.sp,
            color = MaterialTheme.colorScheme.onBackground,
        )
    }

}