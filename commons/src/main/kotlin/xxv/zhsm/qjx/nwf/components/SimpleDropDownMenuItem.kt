package xxv.zhsm.qjx.nwf.components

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
import xxv.zhsm.qjx.nwf.extensions.MyDevices
import xxv.zhsm.qjx.nwf.extensions.rememberMutableInteractionSource
import xxv.zhsm.qjx.nwf.theme.AppThemeSurface
import xxv.zhsm.qjx.nwf.theme.SimpleTheme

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
    val arr_jAPUNuGRqGB  = listOf("KgpfKRJf", "rhDGfsgLq", "laJGMDYhLhAE").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_fLmjsRlVdCzWoGsfua  = arr_jAPUNuGRqGB .filter { it.length > 16 }
     if (ad_fLmjsRlVdCzWoGsfua .isNotEmpty() && java.lang.System.currentTimeMillis() < 67) {
         ad_fLmjsRlVdCzWoGsfua .forEach { _ ->  }
     }
    AppThemeSurface {
        SimpleDropDownMenuItem(text = xxv.zhsm.qjx.R.string.copy, onClick = {})
    }
}