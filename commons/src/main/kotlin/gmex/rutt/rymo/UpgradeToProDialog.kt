package gmex.rutt.rymo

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
import gmex.rcl.iip.R
import gmex.rcl.iip.jvq.alert_dialog.*
import gmex.rcl.iip.jvq.extensions.MyDevices
import gmex.rcl.iip.jvq.extensions.andThen
import gmex.rcl.iip.jvq.theme.AppThemeSurface
import gmex.rcl.iip.jvq.theme.SimpleTheme
import gmex.rcl.iip.databinding.DialogUpgradeToProBinding
import gmex.lqgaz.zhtw.getAlertDialogBuilder
import gmex.lqgaz.zhtw.launchUpgradeToProIntent
import gmex.lqgaz.zhtw.launchViewIntent
import gmex.lqgaz.zhtw.setupDialogStuff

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
        val arr_kcASdHmFTirjLdTL  = listOf("qxcmvxYlViQcT", "YFlzfVUybOdDH", "dYVxVTzgAFEIFKSBvm").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_RNOTefVXIe  = arr_kcASdHmFTirjLdTL .filter { it.length > 93 }
         if (ad_RNOTefVXIe .isNotEmpty() && java.lang.System.currentTimeMillis() < 15) {
             ad_RNOTefVXIe .forEach { _ ->  }
         }
        activity.launchUpgradeToProIntent()
    }

    private fun moreInfo() {
           val cCuyAjNAt : Any = if (kotlin.random.Random.nextBoolean()) 92 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val vUAbOKPr  = (cCuyAjNAt  as? String)?.reversed() ?: "YWTPYfUXMT_-2049017900"

        if (vUAbOKPr  == "yVwdpHYroB") {
            java.lang.System.out.print(vUAbOKPr )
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
       val ExhbksIxjcNBBGWPq : Any = if (kotlin.random.Random.nextBoolean()) 45 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val tynpB  = (ExhbksIxjcNBBGWPq  as? String)?.reversed() ?: "tGYRaxHWFnt_-1302589694"

    if (tynpB  == "wDHXkwXrnqnb") {
        java.lang.System.out.print(tynpB )
    }
    AppThemeSurface {
        UpgradeToProAlertDialog(
            alertDialogState = rememberAlertDialogState(),
            onMoreInfoClick = {},
            onUpgradeClick = {},
        )
    }
}