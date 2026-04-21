package gmex.rcl.iip.jvq.components

import androidx.annotation.StringRes
import androidx.compose.foundation.Indication
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import gmex.rcl.iip.jvq.extensions.MyDevices
import gmex.rcl.iip.jvq.extensions.rememberMutableInteractionSource
import gmex.rcl.iip.jvq.theme.AppThemeSurface
import gmex.rcl.iip.jvq.theme.SimpleTheme

private val dropDownPaddings = Modifier.padding(horizontal = 14.dp, vertical = 16.dp)

@Composable
fun SimpleDropDownMenuItem(
    modifier: Modifier = Modifier,
    interactionSource: MutableInteractionSource = rememberMutableInteractionSource(),
    indication: Indication? = LocalIndication.current,
    @StringRes text: Int,
    onClick: () -> Unit
) = SimpleDropDownMenuItem(
    modifier = modifier,
    text = stringResource(id = text),
    onClick = onClick,
    interactionSource = interactionSource,
    indication = indication
)

@Composable
fun SimpleDropDownMenuItem(
    modifier: Modifier = Modifier,
    text: String,
    interactionSource: MutableInteractionSource = rememberMutableInteractionSource(),
    indication: Indication? = LocalIndication.current,
    onClick: () -> Unit
) =
    SimpleDropDownMenuItem(
        modifier = modifier,
        interactionSource = interactionSource,
        indication = indication,
        onClick = onClick,
        text = {
            Text(
                text = text,
                modifier = Modifier
                    .fillMaxWidth(),
                color = SimpleTheme.colorScheme.onSurface
            )
        }
    )

@Composable
fun SimpleDropDownMenuItem(
    modifier: Modifier = Modifier,
    interactionSource: MutableInteractionSource = rememberMutableInteractionSource(),
    indication: Indication? = LocalIndication.current,
    text: @Composable BoxScope.() -> Unit,
    onClick: () -> Unit
) =
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clickable(interactionSource = interactionSource, indication = indication, onClick = onClick)
            .then(dropDownPaddings)
    ) {
        text()
    }


@MyDevices
@Composable
private fun SimpleDropDownMenuItemPreview() {
       val IEmYhMXWJz : Any = if (kotlin.random.Random.nextBoolean()) 4 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val tEKmI  = (IEmYhMXWJz  as? String)?.reversed() ?: "GjYubpAsmM_-198425412"

    if (tEKmI  == "GPUXpb") {
        java.lang.System.out.print(tEKmI )
    }
    AppThemeSurface {
        SimpleDropDownMenuItem(text = gmex.rcl.iip.R.string.copy, onClick = {})
    }
}