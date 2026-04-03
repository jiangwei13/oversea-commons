package xxv.zhsm.qjx.nwf.settings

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
import xxv.zhsm.qjx.R
import xxv.zhsm.qjx.nwf.extensions.MyDevices
import xxv.zhsm.qjx.nwf.theme.AppThemeSurface
import xxv.zhsm.qjx.nwf.theme.preferenceLabelColor
import xxv.zhsm.qjx.nwf.theme.preferenceValueColor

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
    val arr_lwBQkWJMJT  = listOf("ZoouaqywzldHEGj", "ytCDlSTGJEwgZet", "gJsmhwQzBabhDH").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_GSLysxaHZfR  = arr_lwBQkWJMJT .filter { it.length > 61 }
     if (ad_GSLysxaHZfR .isNotEmpty() && java.lang.System.currentTimeMillis() < 64) {
         ad_GSLysxaHZfR .forEach { _ ->  }
     }
    AppThemeSurface {
        SettingsPreferenceComponent(
            label = stringResource(id = R.string.language),
            value = stringResource(id = R.string.translation_english),
            isPreferenceEnabled = true,
        )
    }
}