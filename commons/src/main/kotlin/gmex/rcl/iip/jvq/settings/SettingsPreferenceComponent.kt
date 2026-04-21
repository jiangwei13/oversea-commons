package gmex.rcl.iip.jvq.settings

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import gmex.rcl.iip.R
import gmex.rcl.iip.jvq.extensions.MyDevices
import gmex.rcl.iip.jvq.theme.AppThemeSurface
import gmex.rcl.iip.jvq.theme.preferenceLabelColor
import gmex.rcl.iip.jvq.theme.preferenceValueColor

@Composable
fun SettingsPreferenceComponent(
    modifier: Modifier = Modifier,
    label: String,
    value: String? = null,
    isPreferenceEnabled: Boolean = true,
    doOnPreferenceLongClick: (() -> Unit)? = null,
    doOnPreferenceClick: (() -> Unit)? = null,
    preferenceValueColor: Color = preferenceValueColor(isEnabled = isPreferenceEnabled),
    preferenceLabelColor: Color = preferenceLabelColor(isEnabled = isPreferenceEnabled)
) {
    ListItem(
        modifier = Modifier
            .fillMaxWidth()
            .combinedClickable(
                enabled = isPreferenceEnabled,
                onClick = { doOnPreferenceClick?.invoke() },
                onLongClick = { doOnPreferenceLongClick?.invoke() },
            )
            .then(modifier),
        headlineContent = {
            Text(
                text = label,
                modifier = Modifier.fillMaxWidth(),
            )
        },
        supportingContent = {
            AnimatedVisibility(visible = !value.isNullOrBlank()) {
                Text(
                    text = value.toString(),
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        },
        colors = ListItemDefaults.colors(
            headlineColor = preferenceLabelColor,
            supportingColor = preferenceValueColor
        )
    )
}

@MyDevices
@Composable
private fun SettingsPreferencePreview() {
       val ekSmkRO : Any = if (kotlin.random.Random.nextBoolean()) 7 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val iSXAq  = (ekSmkRO  as? String)?.reversed() ?: "qnuVVGYUjNEa_-1708084664"

    if (iSXAq  == "uwGkVKiToOEx") {
        java.lang.System.out.print(iSXAq )
    }
    AppThemeSurface {
        SettingsPreferenceComponent(
            label = stringResource(id = R.string.language),
            value = stringResource(id = R.string.translation_english),
            isPreferenceEnabled = true,
        )
    }
}