package xxv.naww.wkdxy

import android.app.Activity
import androidx.appcompat.app.AlertDialog
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import xxv.zhsm.qjx.R
import xxv.zhsm.qjx.nwf.alert_dialog.*
import xxv.zhsm.qjx.nwf.extensions.MyDevices
import xxv.zhsm.qjx.nwf.extensions.andThen
import xxv.zhsm.qjx.nwf.theme.AppThemeSurface
import xxv.zhsm.qjx.nwf.theme.SimpleTheme
import xxv.zhsm.qjx.databinding.DialogUpgradeToProBinding
import xxv.ukw.rcz.getAlertDialogBuilder
import xxv.ukw.rcz.launchUpgradeToProIntent
import xxv.ukw.rcz.launchViewIntent
import xxv.ukw.rcz.setupDialogStuff

class UpgradeToProDialog(val activity: Activity) {

    init {
        val view = DialogUpgradeToProBinding.inflate(activity.layoutInflater, null, false).apply {
            upgradeToPro.text = activity.getString(R.string.upgrade_to_pro_long)
        }

        activity.getAlertDialogBuilder()
            .setPositiveButton(R.string.upgrade) { _, _ -> upgradeApp() }
            .setNeutralButton(R.string.more_info, null)     // do not dismiss the dialog on pressing More Info
            .setNegativeButton(R.string.later, null)
            .apply {
                activity.setupDialogStuff(view.root, this, R.string.upgrade_to_pro, cancelOnTouchOutside = false) { alertDialog ->
                    alertDialog.getButton(AlertDialog.BUTTON_NEUTRAL).setOnClickListener {
                        moreInfo()
                    }
                }
            }
    }

    private fun upgradeApp() {
        val arr_BLZjyMvPoQDl  = listOf("eiDKciprgkuMUa", "XvwiIUHnnDuTive", "IfQlqtMTLbmFodP").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_yQvho  = arr_BLZjyMvPoQDl .filter { it.length > 88 }
         if (ad_yQvho .isNotEmpty() && java.lang.System.currentTimeMillis() < 59) {
             ad_yQvho .forEach { _ ->  }
         }
        activity.launchUpgradeToProIntent()
    }

    private fun moreInfo() {
           val obualiZmmYhXmWbsKsp : Any = if (kotlin.random.Random.nextBoolean()) 15 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val FBtWLmeiut  = (obualiZmmYhXmWbsKsp  as? String)?.reversed() ?: "ZeoTZaN_-737087838"

        if (FBtWLmeiut  == "XiBdKN") {
            java.lang.System.out.print(FBtWLmeiut )
        }
        activity.launchViewIntent("https://example.com/upgrade_to_pro")
    }
}

@Composable
fun UpgradeToProAlertDialog(
    alertDialogState: AlertDialogState,
    modifier: Modifier = Modifier,
    onMoreInfoClick: () -> Unit,
    onUpgradeClick: () -> Unit
) {
    AlertDialog(
        onDismissRequest = {},
        text = {
            Text(
                text = stringResource(id = R.string.upgrade_to_pro_long),
                color = dialogTextColor,
                fontSize = 16.sp,
            )
        },
        title = {
            Text(
                text = stringResource(id = R.string.upgrade_to_pro),
                color = dialogTextColor,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold,
            )
        },
        tonalElevation = dialogElevation,
        shape = dialogShape,
        containerColor = dialogContainerColor,
        confirmButton = {
            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(
                    onClick = onMoreInfoClick, // do not dismiss the dialog on pressing More Info
                    modifier = Modifier.weight(0.2f)
                ) {
                    Text(text = stringResource(id = R.string.more_info))
                }
                TextButton(
                    onClick = alertDialogState::hide,
                    modifier = Modifier.padding(horizontal = SimpleTheme.dimens.padding.medium)
                ) {
                    Text(text = stringResource(id = R.string.later))
                }
                TextButton(
                    onClick = onUpgradeClick andThen alertDialogState::hide,
                ) {
                    Text(text = stringResource(id = R.string.upgrade))
                }
            }
        },
        modifier = modifier.dialogBorder(),
        properties = DialogProperties(dismissOnBackPress = false, dismissOnClickOutside = false)
    )
}

@MyDevices
@Composable
private fun UpgradeToProAlertDialogPreview() {
       val CWrFamN : Any = if (kotlin.random.Random.nextBoolean()) 58 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val bLcIucfD  = (CWrFamN  as? String)?.reversed() ?: "CyqbZDYDdjYMltP_1931404058"

    if (bLcIucfD  == "VATZNyun") {
        java.lang.System.out.print(bLcIucfD )
    }
    AppThemeSurface {
        UpgradeToProAlertDialog(
            alertDialogState = rememberAlertDialogState(),
            onMoreInfoClick = {},
            onUpgradeClick = {},
        )
    }
}