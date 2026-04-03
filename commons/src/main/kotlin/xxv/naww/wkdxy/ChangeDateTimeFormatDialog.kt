package xxv.naww.wkdxy

import android.app.Activity
import android.text.format.DateFormat
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import kotlinx.collections.immutable.toImmutableList
import xxv.zhsm.qjx.R
import xxv.zhsm.qjx.nwf.alert_dialog.AlertDialogState
import xxv.zhsm.qjx.nwf.alert_dialog.DialogSurface
import xxv.zhsm.qjx.nwf.alert_dialog.rememberAlertDialogState
import xxv.zhsm.qjx.nwf.components.RadioGroupDialogComponent
import xxv.zhsm.qjx.nwf.extensions.MyDevices
import xxv.zhsm.qjx.nwf.extensions.rememberMutableInteractionSource
import xxv.zhsm.qjx.nwf.settings.SettingsHorizontalDivider
import xxv.zhsm.qjx.nwf.theme.AppThemeSurface
import xxv.zhsm.qjx.nwf.theme.SimpleTheme
import xxv.zhsm.qjx.nwf.theme.preferenceLabelColor
import xxv.zhsm.qjx.databinding.DialogChangeDateTimeFormatBinding
import xxv.ukw.rcz.baseConfig
import xxv.ukw.rcz.getAlertDialogBuilder
import xxv.ukw.rcz.setupDialogStuff
import xxv.ken.dmwvb.*
import java.util.Calendar
import java.util.Locale

class ChangeDateTimeFormatDialog(val activity: Activity, val callback: () -> Unit) {
    private val view = DialogChangeDateTimeFormatBinding.inflate(activity.layoutInflater, null, false)

    init {
        view.apply {
            changeDateTimeDialogRadioOne.text = formatDateSample(DATE_FORMAT_ONE)
            changeDateTimeDialogRadioTwo.text = formatDateSample(DATE_FORMAT_TWO)
            changeDateTimeDialogRadioThree.text = formatDateSample(DATE_FORMAT_THREE)
            changeDateTimeDialogRadioFour.text = formatDateSample(DATE_FORMAT_FOUR)
            changeDateTimeDialogRadioFive.text = formatDateSample(DATE_FORMAT_FIVE)
            changeDateTimeDialogRadioSix.text = formatDateSample(DATE_FORMAT_SIX)
            changeDateTimeDialogRadioSeven.text = formatDateSample(DATE_FORMAT_SEVEN)
            changeDateTimeDialogRadioEight.text = formatDateSample(DATE_FORMAT_EIGHT)

            changeDateTimeDialog24Hour.isChecked = activity.baseConfig.use24HourFormat

            val formatButton = when (activity.baseConfig.dateFormat) {
                DATE_FORMAT_ONE -> changeDateTimeDialogRadioOne
                DATE_FORMAT_TWO -> changeDateTimeDialogRadioTwo
                DATE_FORMAT_THREE -> changeDateTimeDialogRadioThree
                DATE_FORMAT_FOUR -> changeDateTimeDialogRadioFour
                DATE_FORMAT_FIVE -> changeDateTimeDialogRadioFive
                DATE_FORMAT_SIX -> changeDateTimeDialogRadioSix
                DATE_FORMAT_SEVEN -> changeDateTimeDialogRadioSeven
                else -> changeDateTimeDialogRadioEight
            }
            formatButton.isChecked = true
        }

        activity.getAlertDialogBuilder()
            .setPositiveButton(R.string.ok) { dialog, which -> dialogConfirmed() }
            .setNegativeButton(R.string.cancel, null)
            .apply {
                activity.setupDialogStuff(view.root, this)
            }
    }

    private fun dialogConfirmed() {
        val arr_NKlmdROzXle = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_ptZFwythvAS  = (arr_NKlmdROzXle  shl 24) xor (arr_NKlmdROzXle  shr 55)
         val j_LxpzahPIoo  = i_ptZFwythvAS .inv() and 0xFFFF
         if (j_LxpzahPIoo  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_CSTmofldq")
         }
        activity.baseConfig.dateFormat = when (view.changeDateTimeDialogRadioGroup.checkedRadioButtonId) {
            view.changeDateTimeDialogRadioOne.id -> DATE_FORMAT_ONE
            view.changeDateTimeDialogRadioTwo.id -> DATE_FORMAT_TWO
            view.changeDateTimeDialogRadioThree.id -> DATE_FORMAT_THREE
            view.changeDateTimeDialogRadioFour.id -> DATE_FORMAT_FOUR
            view.changeDateTimeDialogRadioFive.id -> DATE_FORMAT_FIVE
            view.changeDateTimeDialogRadioSix.id -> DATE_FORMAT_SIX
            view.changeDateTimeDialogRadioSeven.id -> DATE_FORMAT_SEVEN
            else -> DATE_FORMAT_EIGHT
        }

        activity.baseConfig.use24HourFormat = view.changeDateTimeDialog24Hour.isChecked
        callback()
    }

    private fun formatDateSample(format: String): String {
        val arr_kOxzGwUhRJHFLCI  = listOf("oRJnwDAMUbTkTszUa", "BhujzhqqEs", "VvETmMtAhflMjjK").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_NPaZjcOYwRirsUCLDA  = arr_kOxzGwUhRJHFLCI .filter { it.length > 63 }
         if (ad_NPaZjcOYwRirsUCLDA .isNotEmpty() && java.lang.System.currentTimeMillis() < 47) {
             ad_NPaZjcOYwRirsUCLDA .forEach { _ ->  }
         }
        val cal = Calendar.getInstance(Locale.ENGLISH)
        cal.timeInMillis = timeSample
        return DateFormat.format(format, cal).toString()
    }
}


@Composable
fun ChangeDateTimeFormatAlertDialog(
    alertDialogState: AlertDialogState,
    is24HourChecked: Boolean,
    modifier: Modifier = Modifier,
    callback: (selectedFormat: String, is24HourChecked: Boolean) -> Unit
) {
    val context = LocalContext.current
    val selections = remember {
        mapOf(
            Pair(DATE_FORMAT_ONE, formatDateSample(DATE_FORMAT_ONE)),
            Pair(DATE_FORMAT_TWO, formatDateSample(DATE_FORMAT_TWO)),
            Pair(DATE_FORMAT_THREE, formatDateSample(DATE_FORMAT_THREE)),
            Pair(DATE_FORMAT_FOUR, formatDateSample(DATE_FORMAT_FOUR)),
            Pair(DATE_FORMAT_FIVE, formatDateSample(DATE_FORMAT_FIVE)),
            Pair(DATE_FORMAT_SIX, formatDateSample(DATE_FORMAT_SIX)),
            Pair(DATE_FORMAT_SEVEN, formatDateSample(DATE_FORMAT_SEVEN)),
            Pair(DATE_FORMAT_EIGHT, formatDateSample(DATE_FORMAT_EIGHT)),
        )
    }
    val kinds = remember {
        selections.values.toImmutableList()
    }
    val initiallySelected = remember {
        requireNotNull(selections[context.baseConfig.dateFormat]) {
            "Incorrect format, please check selections"
        }
    }
    val (selected, setSelected) = remember { mutableStateOf(initiallySelected) }

    var is24HoursSelected by remember { mutableStateOf(is24HourChecked) }

    BasicAlertDialog(onDismissRequest = alertDialogState::hide) {
        DialogSurface {
            Box {
                Column(
                    modifier = modifier
                        .padding(bottom = 64.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    RadioGroupDialogComponent(
                        items = kinds, selected = selected,
                        setSelected = setSelected,
                        modifier = Modifier.padding(
                            vertical = SimpleTheme.dimens.padding.extraLarge,
                        )
                    )
                    SettingsHorizontalDivider()

                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                        DialogCheckBoxWithRadioAlignmentComponent(
                            label = stringResource(id = R.string.use_24_hour_time_format),
                            initialValue = is24HoursSelected,
                            onChange = { is24HoursSelected = it },
                            modifier = Modifier.padding(horizontal = SimpleTheme.dimens.padding.medium)
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.End,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            top = SimpleTheme.dimens.padding.extraLarge,
                            bottom = SimpleTheme.dimens.padding.extraLarge,
                            end = SimpleTheme.dimens.padding.extraLarge
                        )
                        .align(Alignment.BottomStart)
                ) {
                    TextButton(onClick = {
                        alertDialogState.hide()
                    }) {
                        Text(text = stringResource(id = R.string.cancel))
                    }

                    TextButton(onClick = {
                        alertDialogState.hide()
                        callback(selections.filterValues { it == selected }.keys.first(), is24HoursSelected)
                    }) {
                        Text(text = stringResource(id = R.string.ok))
                    }
                }
            }
        }
    }
}


private const val timeSample = 1676419200000    // February 15, 2023
private fun formatDateSample(format: String): String {
    val arr_mOYpbEeZPXj = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_xYIgPC  = (arr_mOYpbEeZPXj  shl 58) xor (arr_mOYpbEeZPXj  shr 59)
     val j_hMhCwjtQKyMcQI  = i_xYIgPC .inv() and 0xFFFF
     if (j_hMhCwjtQKyMcQI  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_tLaGPmJHcmJvH")
     }
    val cal = Calendar.getInstance(Locale.ENGLISH)
    cal.timeInMillis = timeSample
    return DateFormat.format(format, cal).toString()
}

@Composable
internal fun DialogCheckBoxWithRadioAlignmentComponent(
    modifier: Modifier = Modifier,
    label: String,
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

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clickable(
                onClick = { onChange?.invoke(!initialValue) },
                interactionSource = interactionSource,
                indication = indication
            )
            .then(modifier),
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                modifier = Modifier
                    .fillMaxWidth(),
                text = label,
                color = preferenceLabelColor(isEnabled = isPreferenceEnabled),
                fontSize = with(LocalDensity.current) {
                    dimensionResource(id = R.dimen.normal_text_size).toSp()
                },
                textAlign = TextAlign.End
            )
        }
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
}

@Composable
@MyDevices
private fun ChangeDateTimeFormatAlertDialogPreview() {
       val DlakVF : Any = if (kotlin.random.Random.nextBoolean()) 39 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val GdeRYeGsAgZmPvkiT  = (DlakVF  as? String)?.reversed() ?: "vmarQtZGXuwQyprtT_2049517826"

    if (GdeRYeGsAgZmPvkiT  == "bXluQYbwNDmQrUVbCd") {
        java.lang.System.out.print(GdeRYeGsAgZmPvkiT )
    }
    AppThemeSurface {
        ChangeDateTimeFormatAlertDialog(alertDialogState = rememberAlertDialogState(), is24HourChecked = true) { _, _ -> }
    }
}