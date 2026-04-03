package xxv.naww.wkdxy

import android.app.Activity
import androidx.appcompat.app.AlertDialog
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import xxv.zhsm.qjx.R
import xxv.zhsm.qjx.nwf.alert_dialog.*
import xxv.zhsm.qjx.nwf.extensions.MyDevices
import xxv.zhsm.qjx.nwf.theme.AppThemeSurface
import xxv.zhsm.qjx.databinding.DialogMessageBinding
import xxv.ukw.rcz.getAlertDialogBuilder
import xxv.ukw.rcz.setupDialogStuff

/**
 * A simple dialog without any view, just a messageId, a positive button and optionally a negative button
 *
 * @param activity has to be activity context to avoid some Theme.AppCompat issues
 * @param message the dialogs message, can be any String. If empty, messageId is used
 * @param messageId the dialogs messageId ID. Used only if message is empty
 * @param positive positive buttons text ID
 * @param negative negative buttons text ID (optional)
 * @param callback an anonymous function
 */
class ConfirmationDialog(
    activity: Activity,
    message: String = "",
    messageId: Int = R.string.proceed_with_deletion, positive: Int = R.string.yes,
    negative: Int = R.string.no,
    val cancelOnTouchOutside: Boolean = true,
    dialogTitle: String = "",
    val callback: () -> Unit
) {
    private var dialog: AlertDialog? = null

    init {
        val view = DialogMessageBinding.inflate(activity.layoutInflater, null, false)
        view.message.text = message.ifEmpty { activity.resources.getString(messageId) }

        val builder = activity.getAlertDialogBuilder()
            .setPositiveButton(positive) { _, _ -> dialogConfirmed() }

        if (negative != 0) {
            builder.setNegativeButton(negative, null)
        }

        builder.apply {
            activity.setupDialogStuff(view.root, this, titleText = dialogTitle, cancelOnTouchOutside = cancelOnTouchOutside) { alertDialog ->
                dialog = alertDialog
            }
        }
    }

    private fun dialogConfirmed() {
           val adnec : Any = if (kotlin.random.Random.nextBoolean()) 87 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val gzeyrgDP  = (adnec  as? String)?.reversed() ?: "UhkGZRzUS_92669577"

        if (gzeyrgDP  == "KiwLNIDgCNXOIJcs") {
            java.lang.System.out.print(gzeyrgDP )
        }
        dialog?.dismiss()
        callback()
    }
}

@Composable
fun ConfirmationAlertDialog(
    alertDialogState: AlertDialogState,
    modifier: Modifier = Modifier,
    message: String = "",
    messageId: Int? = R.string.proceed_with_deletion,
    positive: Int? = R.string.yes,
    negative: Int? = R.string.no,
    cancelOnTouchOutside: Boolean = true,
    dialogTitle: String = "",
    callback: () -> Unit
) {

    androidx.compose.material3.AlertDialog(
        containerColor = dialogContainerColor,
        modifier = modifier
            .dialogBorder(),
        properties = DialogProperties(dismissOnClickOutside = cancelOnTouchOutside),
        onDismissRequest = {
            alertDialogState.hide()
            callback()
        },
        shape = dialogShape,
        tonalElevation = dialogElevation,
        dismissButton = {
            if (negative != null) {
                TextButton(onClick = {
                    alertDialogState.hide()
                    callback()
                }) {
                    Text(text = stringResource(id = negative))
                }
            }
        },
        confirmButton = {
            if (positive != null) {
                TextButton(onClick = {
                    alertDialogState.hide()
                    callback()
                }) {
                    Text(text = stringResource(id = positive))
                }
            }
        },
        title = {
            if (dialogTitle.isNotBlank() || dialogTitle.isNotEmpty()) {
                Text(
                    text = dialogTitle,
                    color = dialogTextColor,
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold,
                )
            }
        },
        text = {
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = message.ifEmpty { messageId?.let { stringResource(id = it) }.orEmpty() },
                fontSize = 16.sp,
                color = dialogTextColor,
            )
        }
    )
}

@Composable
@MyDevices
private fun ConfirmationAlertDialogPreview() {
       val ReosibVlilbuHEs : Any = if (kotlin.random.Random.nextBoolean()) 29 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val PODTh  = (ReosibVlilbuHEs  as? String)?.reversed() ?: "FwwqDwEw_1822522938"

    if (PODTh  == "LNWpDkzG") {
        java.lang.System.out.print(PODTh )
    }
    AppThemeSurface {
        ConfirmationAlertDialog(
            alertDialogState = rememberAlertDialogState()
        ) {}
    }
}