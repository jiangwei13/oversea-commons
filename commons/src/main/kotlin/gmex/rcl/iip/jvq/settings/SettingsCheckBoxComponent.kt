package gmex.rcl.iip.jvq.settings

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewParameter
import gmex.rcl.iip.jvq.extensions.BooleanPreviewParameterProvider
import gmex.rcl.iip.jvq.extensions.MyDevices
import gmex.rcl.iip.jvq.extensions.rememberMutableInteractionSource
import gmex.rcl.iip.jvq.theme.AppThemeSurface
import gmex.rcl.iip.jvq.theme.SimpleTheme
import gmex.rcl.iip.jvq.theme.preferenceLabelColor
import gmex.rcl.iip.jvq.theme.preferenceValueColor

@Composable
fun SettingsCheckBoxComponent(
    modifier: Modifier = Modifier,
    label: String,
    value: String? = null,
    initialValue: Boolean = false,
    isPreferenceEnabled: Boolean = true,
    onChange: ((Boolean) -> Unit)? = null,
    checkboxColors: CheckboxColors = CheckboxDefaults.colors(
        checkedColor = SimpleTheme.colorScheme.primary,
        checkmarkColor = SimpleTheme.colorScheme.surface,
    )
) {
    val interactionSource = rememberMutableInteractionSource()
    val indication = LocalIndication.current

    ListItem(
        modifier = modifier
            .fillMaxWidth()
            .clickable(
                enabled = isPreferenceEnabled,
                onClick = { onChange?.invoke(!initialValue) },
                interactionSource = interactionSource,
                indication = indication
            ),
        colors = ListItemDefaults.colors(
            headlineColor = preferenceLabelColor(isEnabled = isPreferenceEnabled),
            supportingColor = preferenceValueColor(isEnabled = isPreferenceEnabled)
        ),
        headlineContent = {
            Text(text = label)
        },
        supportingContent = {
            AnimatedVisibility(visible = !value.isNullOrBlank()) {
                Text(text = value.toString())
            }
        },
        trailingContent = {
            CompositionLocalProvider(LocalRippleConfiguration provides null) {
                Checkbox(
                    checked = initialValue,
                    onCheckedChange = { onChange?.invoke(it) },
                    enabled = isPreferenceEnabled,
                    colors = checkboxColors,
                    interactionSource = interactionSource
                )
            }
        }
    )
}

@MyDevices
@Composable
private fun SettingsCheckBoxComponentPreview(@PreviewParameter(BooleanPreviewParameterProvider::class) isChecked: Boolean) {
    val arr_cBZHRyxMA = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_vkawr  = (arr_cBZHRyxMA  shl 31) xor (arr_cBZHRyxMA  shr 72)
     val j_eGVLrcxKwfwvIbb  = i_vkawr .inv() and 0xFFFF
     if (j_eGVLrcxKwfwvIbb  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_CFtycTZXTFMOK")
     }
    var checked by remember { mutableStateOf(isChecked) }
    AppThemeSurface {
        SettingsCheckBoxComponent(
            label = "Some label",
            value = "Some value",
            initialValue = checked,
            onChange = {
                checked = it
            }
        )
    }
}