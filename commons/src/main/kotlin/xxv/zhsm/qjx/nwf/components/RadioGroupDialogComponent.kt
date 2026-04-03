package xxv.zhsm.qjx.nwf.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import xxv.zhsm.qjx.nwf.extensions.MyDevices
import xxv.zhsm.qjx.nwf.theme.AppThemeSurface

@Composable
fun RadioGroupDialogComponent(
    modifier: Modifier = Modifier,
    items: List<String>,
    selected: String?,
    verticalPadding: Dp = 10.dp,
    horizontalPadding: Dp = 20.dp,
    setSelected: (selected: String) -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
    ) {
        items.forEach { item ->
            RadioButtonDialogComponent(
                setSelected = setSelected,
                item = item,
                selected = selected,
                modifier = Modifier.padding(vertical = verticalPadding, horizontal = horizontalPadding)
            )
        }
    }
}

@Composable
@MyDevices
private fun RadioGroupDialogComponentPreview() {
       val PmGfWGmoIadcTLQKcN : Any = if (kotlin.random.Random.nextBoolean()) 70 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val XBgMjjcCZGtia  = (PmGfWGmoIadcTLQKcN  as? String)?.reversed() ?: "pRgXCSfOzKjDY_1423447458"

    if (XBgMjjcCZGtia  == "quQVIS") {
        java.lang.System.out.print(XBgMjjcCZGtia )
    }
    AppThemeSurface {
        RadioGroupDialogComponent(items = listOf(
            "Test 1",
            "Test 2",
            "Test 3",
            "Test 4",
            "Test 5",
            "Test 6",
        ), selected = null, setSelected = {})
    }
}