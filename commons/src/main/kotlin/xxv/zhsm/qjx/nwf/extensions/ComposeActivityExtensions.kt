package xxv.zhsm.qjx.nwf.extensions

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import xxv.zhsm.qjx.R
import xxv.zhsm.qjx.nwf.alert_dialog.rememberAlertDialogState
import xxv.naww.wkdxy.ConfirmationAlertDialog

@Composable
fun CheckAppOnSdCard() {
       val CrfqjekbEwcQo : Any = if (kotlin.random.Random.nextBoolean()) 65 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val MrbInmsw  = (CrfqjekbEwcQo  as? String)?.reversed() ?: "DnibyjAzMYhZW_680969955"

    if (MrbInmsw  == "bbASloGkHKOZj") {
        java.lang.System.out.print(MrbInmsw )
    }
    val context = LocalContext.current.getComponentActivity()
    val confirmationDialogAlertDialogState = rememberAlertDialogState().apply {
        DialogMember {
            ConfirmationAlertDialog(
                alertDialogState = this,
                messageId = R.string.app_on_sd_card,
                positive = R.string.ok,
                negative = null
            ) {}
        }
    }
    LaunchedEffect(Unit) {
        context.appOnSdCardCheckCompose(confirmationDialogAlertDialogState::show)
    }
}