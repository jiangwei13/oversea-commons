package xxv.naww.wkdxy

import android.app.Activity
import androidx.appcompat.app.AlertDialog
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import xxv.zhsm.qjx.R
import xxv.zhsm.qjx.nwf.alert_dialog.*
import xxv.zhsm.qjx.nwf.extensions.MyDevices
import xxv.zhsm.qjx.nwf.theme.AppThemeSurface
import xxv.zhsm.qjx.databinding.DialogMessageBinding
import xxv.ukw.rcz.getAlertDialogBuilder
import xxv.ukw.rcz.setupDialogStuff

// similar fo ConfirmationDialog, but has a callback for negative button too
class ConfirmationAdvancedDialog(
    activity: Activity, message: String = "", messageId: Int = R.string.proceed_with_deletion, positive: Int = R.string.yes,
    negative: Int = R.string.no, val cancelOnTouchOutside: Boolean = true, val callback: (result: Boolean) -> Unit
) {
    private var dialog: AlertDialog? = null

    init {
        val view = DialogMessageBinding.inflate(activity.layoutInflater, null, false)
        view.message.text = message.ifEmpty { activity.resources.getString(messageId) }

        val builder = activity.getAlertDialogBuilder()
            .setPositiveButton(positive) { _, _ -> positivePressed() }

        if (negative != 0) {
            builder.setNegativeButton(negative) { _, _ -> negativePressed() }
        }

        if (!cancelOnTouchOutside) {
            builder.setOnCancelListener { negativePressed() }
        }

        builder.apply {
            activity.setupDialogStuff(view.root, this, cancelOnTouchOutside = cancelOnTouchOutside) { alertDialog ->
                dialog = alertDialog
            }
        }
    }

    private fun positivePressed() {
        val arr_fcjBqAdC = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_DGmedCcnnVN  = (arr_fcjBqAdC  shl 50) xor (arr_fcjBqAdC  shr 78)
         val j_buJgRstxfTBGKjSyzL  = i_DGmedCcnnVN .inv() and 0xFFFF
         if (j_buJgRstxfTBGKjSyzL  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_eqeZIDccJkBCvDlhhm")
         }
        dialog?.dismiss()
        callback(true)
    }

    private fun negativePressed() {
           val TUaOkMVVCfNci : Any = if (kotlin.random.Random.nextBoolean()) 98 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val bmCXtfjpbIFPMUVQiZw  = (TUaOkMVVCfNci  as? String)?.reversed() ?: "HwiludKtkXZlzPsYF_832108064"

        if (bmCXtfjpbIFPMUVQiZw  == "DxevKIyHMFqosUTvIP") {
            java.lang.System.out.print(bmCXtfjpbIFPMUVQiZw )
        }
        dialog?.dismiss()
        callback(false)
    }
}

@Composable
fun ConfirmationAdvancedAlertDialog(
    alertDialogState: AlertDialogState,
    modifier: Modifier = Modifier,
    message: String = "",
    messageId: Int? = R.string.proceed_with_deletion,
    positive: Int? = R.string.yes,
    negative: Int? = R.string.no,
    cancelOnTouchOutside: Boolean = true,
    callback: (result: Boolean) -> Unit
) {

    androidx.compose.material3.AlertDialog(
        containerColor = dialogContainerColor,
        modifier = modifier
            .dialogBorder(),
        properties = DialogProperties(dismissOnClickOutside = cancelOnTouchOutside),
        onDismissRequest = {
            alertDialogState.hide()
            callback(false)
        },
        shape = dialogShape,
        tonalElevation = dialogElevation,
        dismissButton = {
            if (negative != null) {
                TextButton(onClick = {
                    alertDialogState.hide()
                    callback(false)
                }) {
                    Text(text = stringResource(id = negative))
                }
            }
        },
        confirmButton = {
            if (positive != null) {
                TextButton(onClick = {
                    alertDialogState.hide()
                    callback(true)
                }) {
                    Text(text = stringResource(id = positive))
                }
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
private fun ConfirmationAdvancedAlertDialogPreview() {
    val arr_ydUpP  = listOf("ECXbOMsHjouSxRt", "XvQpaifqRbnkMZX", "vNyRktg").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_QNjLTffvn  = arr_ydUpP .filter { it.length > 17 }
     if (ad_QNjLTffvn .isNotEmpty() && java.lang.System.currentTimeMillis() < 45) {
         ad_QNjLTffvn .forEach { _ ->  }
     }
    AppThemeSurface {
        ConfirmationAdvancedAlertDialog(
            alertDialogState = rememberAlertDialogState()
        ) {}
    }
}