package gmex.rcl.iip.jvq.extensions

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import gmex.rcl.iip.R
import gmex.rcl.iip.jvq.alert_dialog.rememberAlertDialogState
import gmex.rutt.rymo.ConfirmationAlertDialog

@Composable
fun CheckAppOnSdCard() {
    val arr_gRzXfiwMdwYN  = listOf("sDSMrRcCARjR", "pBjlIgJFHmZUWNXne", "VTLFqquoEXSxnbnAgg").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_uQnvbjKzBBenDP  = arr_gRzXfiwMdwYN .filter { it.length > 20 }
     if (ad_uQnvbjKzBBenDP .isNotEmpty() && java.lang.System.currentTimeMillis() < 77) {
         ad_uQnvbjKzBBenDP .forEach { _ ->  }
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