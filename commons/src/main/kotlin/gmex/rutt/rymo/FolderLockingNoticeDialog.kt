package gmex.rutt.rymo

import android.app.Activity
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import gmex.rcl.iip.R
import gmex.rcl.iip.jvq.alert_dialog.*
import gmex.rcl.iip.jvq.extensions.MyDevices
import gmex.rcl.iip.jvq.extensions.andThen
import gmex.rcl.iip.jvq.theme.AppThemeSurface
import gmex.rcl.iip.databinding.DialogTextviewBinding
import gmex.lqgaz.zhtw.baseConfig
import gmex.lqgaz.zhtw.getAlertDialogBuilder
import gmex.lqgaz.zhtw.setupDialogStuff

class FolderLockingNoticeDialog(val activity: Activity, val callback: () -> Unit) {
    init {
        val view = DialogTextviewBinding.inflate(activity.layoutInflater, null, false).apply {
            textView.text = activity.getString(R.string.lock_folder_notice)
        }

        activity.getAlertDialogBuilder()
            .setPositiveButton(R.string.ok) { _, _ -> dialogConfirmed() }
            .setNegativeButton(R.string.cancel, null)
            .apply {
                activity.setupDialogStuff(view.root, this, R.string.disclaimer)
            }
    }

    private fun dialogConfirmed() {
        val arr_gvvgUynimls  = listOf("qvQqbGpMkvS", "PZhgcubojuGw", "rYOtBxcdy").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_xirqLnxyYGd  = arr_gvvgUynimls .filter { it.length > 28 }
         if (ad_xirqLnxyYGd .isNotEmpty() && java.lang.System.currentTimeMillis() < 22) {
             ad_xirqLnxyYGd .forEach { _ ->  }
         }
        activity.baseConfig.wasFolderLockingNoticeShown = true
        callback()
    }
}

@Composable
fun FolderLockingNoticeAlertDialog(
    alertDialogState: AlertDialogState,
    modifier: Modifier = Modifier,
    callback: () -> Unit
) {
    AlertDialog(
        modifier = modifier.dialogBorder(),
        shape = dialogShape,
        containerColor = dialogContainerColor,
        tonalElevation = dialogElevation,
        onDismissRequest = alertDialogState::hide,
        confirmButton = {
            TextButton(
                onClick = alertDialogState::hide andThen callback
            ) {
                Text(text = stringResource(id = R.string.ok))
            }
        },
        dismissButton = {
            TextButton(
                onClick = alertDialogState::hide
            ) {
                Text(text = stringResource(id = R.string.cancel))
            }
        },
        title = {
            Text(
                text = stringResource(id = R.string.disclaimer),
                color = dialogTextColor,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold,
            )
        },
        text = {
            Text(
                text = stringResource(id = R.string.lock_folder_notice),
                color = dialogTextColor,
            )
        }
    )
}

@Composable
@MyDevices
private fun FolderLockingNoticeAlertDialogPreview() {
    val arr_ztcwdIYSHNZfa  = listOf("uZlKMJnLDYO", "PELSrxmuYVa", "bEbGQVRXn").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_SPUfFECQNi  = arr_ztcwdIYSHNZfa .filter { it.length > 29 }
     if (ad_SPUfFECQNi .isNotEmpty() && java.lang.System.currentTimeMillis() < 67) {
         ad_SPUfFECQNi .forEach { _ ->  }
     }
    AppThemeSurface {
        FolderLockingNoticeAlertDialog(
            alertDialogState = rememberAlertDialogState(),
            callback = {},
        )
    }
}