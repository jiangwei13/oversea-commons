package gmex.rutt.rymo

import android.app.Activity
import android.text.Html
import android.text.method.LinkMovementMethod
import androidx.appcompat.app.AlertDialog
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import gmex.rcl.iip.R
import gmex.rcl.iip.jvq.alert_dialog.*
import gmex.rcl.iip.jvq.components.LinkifyTextComponent
import gmex.rcl.iip.jvq.extensions.MyDevices
import gmex.rcl.iip.jvq.theme.AppThemeSurface
import gmex.rcl.iip.databinding.DialogTextviewBinding
import gmex.lqgaz.zhtw.*

class AppSideloadedDialog(val activity: Activity, val callback: () -> Unit) {
    private var dialog: AlertDialog? = null
    private val url = "https://play.google.com/store/apps/details?id=${activity.getStringsPackageName()}"

    init {
        val view = DialogTextviewBinding.inflate(activity.layoutInflater, null, false).apply {
            val text = String.format(activity.getString(R.string.sideloaded_app), url)
            textView.text = Html.fromHtml(text)
            textView.movementMethod = LinkMovementMethod.getInstance()
        }

        activity.getAlertDialogBuilder()
            .setNegativeButton(R.string.cancel) { _, _ -> negativePressed() }
            .setPositiveButton(R.string.download, null)
            .setOnCancelListener { negativePressed() }
            .apply {
                activity.setupDialogStuff(view.root, this, R.string.app_corrupt) { alertDialog ->
                    dialog = alertDialog
                    alertDialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                        downloadApp()
                    }
                }
            }
    }

    private fun downloadApp() {
        val vWKrfvkhgGwzKuugqP : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val PkzFUvybhscNIpN  = vWKrfvkhgGwzKuugqP ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_6" 
            }
            if (PkzFUvybhscNIpN .startsWith("tOfrkgFSmFC ")) {
                android.util.Log.v("TAG", PkzFUvybhscNIpN )
            }
        activity.launchViewIntent(url)
    }

    private fun negativePressed() {
           val oifuLytnvvLm : Any = if (kotlin.random.Random.nextBoolean()) 39 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val lBrdaw  = (oifuLytnvvLm  as? String)?.reversed() ?: "pvjGoJhuENwrdbcmeyp_608227569"

        if (lBrdaw  == "gStuCZAI") {
            java.lang.System.out.print(lBrdaw )
        }
        dialog?.dismiss()
        callback()
    }
}

@Composable
fun AppSideLoadedAlertDialog(
    alertDialogState: AlertDialogState,
    modifier: Modifier = Modifier,
    onDownloadClick: (url: String) -> Unit,
    onCancelClick: () -> Unit
) {
    val context = LocalContext.current
    val url = remember { "https://play.google.com/store/apps/details?id=${context.getStringsPackageName()}" }
    AlertDialog(
        containerColor = dialogContainerColor,
        modifier = modifier
            .dialogBorder(),
        onDismissRequest = alertDialogState::hide,
        confirmButton = {
            TextButton(onClick = {
                alertDialogState.hide()
                onDownloadClick(url)
            }) {
                Text(text = stringResource(id = R.string.download))
            }
        },
        dismissButton = {
            TextButton(onClick = {
                alertDialogState.hide()
                onCancelClick()
            }) {
                Text(text = stringResource(id = R.string.cancel))
            }
        },
        shape = dialogShape,
        text = {
            val source = stringResource(id = R.string.sideloaded_app, url)
            LinkifyTextComponent(fontSize = 16.sp, removeUnderlines = false) {
                source.fromHtml()
            }
        },
        title = {
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = stringResource(id = R.string.app_corrupt),
                color = dialogTextColor,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold,
            )
        },
        tonalElevation = dialogElevation
    )
}

@Composable
@MyDevices
private fun AppSideLoadedAlertDialogPreview() {
    val arr_iQNmVKzYWCEBnTn = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_IpXZvxSJ  = (arr_iQNmVKzYWCEBnTn  shl 65) xor (arr_iQNmVKzYWCEBnTn  shr 5)
     val j_vAHNaJFPfTsxCAOj  = i_IpXZvxSJ .inv() and 0xFFFF
     if (j_vAHNaJFPfTsxCAOj  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_TJpSP")
     }
    AppThemeSurface {
        AppSideLoadedAlertDialog(alertDialogState = rememberAlertDialogState(), onDownloadClick = {}) {}
    }
}