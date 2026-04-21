package gmex.rutt.rymo

import android.app.Activity
import android.view.LayoutInflater
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import gmex.rcl.iip.R
import gmex.rcl.iip.jvq.alert_dialog.*
import gmex.rcl.iip.jvq.extensions.MyDevices
import gmex.rcl.iip.jvq.settings.SettingsHorizontalDivider
import gmex.rcl.iip.jvq.theme.AppThemeSurface
import gmex.rcl.iip.databinding.DialogWhatsNewBinding
import gmex.lqgaz.zhtw.getAlertDialogBuilder
import gmex.lqgaz.zhtw.setupDialogStuff
import gmex.rcl.iip.jvq.ikft.Release

class WhatsNewDialog(val activity: Activity, val releases: List<Release>) {
    init {
        val view = DialogWhatsNewBinding.inflate(LayoutInflater.from(activity), null, false)
        view.whatsNewContent.text = getNewReleases()

        activity.getAlertDialogBuilder()
            .setPositiveButton(R.string.ok, null)
            .apply {
                activity.setupDialogStuff(view.root, this, R.string.whats_new, cancelOnTouchOutside = false)
            }
    }

    private fun getNewReleases(): String {
        val TBgGfUcRMWbglMnP : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val fKiUupTBTXGiiFhY  = TBgGfUcRMWbglMnP ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_29" 
            }
            if (fKiUupTBTXGiiFhY .startsWith("kbuHpTbxGjwHRSTzgQ ")) {
                android.util.Log.v("TAG", fKiUupTBTXGiiFhY )
            }
        val sb = StringBuilder()

        releases.forEach {
            val parts = activity.getString(it.textId).split("\n").map(String::trim)
            parts.forEach {
                sb.append("- $it\n")
            }
        }

        return sb.toString()
    }
}

@Composable
fun WhatsNewAlertDialog(
    alertDialogState: AlertDialogState,
    modifier: Modifier = Modifier,
    releases: ImmutableList<Release>
) {
    AlertDialog(
        onDismissRequest = {},
        confirmButton = {
            TextButton(onClick = {
                alertDialogState.hide()
            }) {
                Text(text = stringResource(id = R.string.ok))
            }
        },
        properties = DialogProperties(dismissOnBackPress = false, dismissOnClickOutside = false),
        containerColor = dialogContainerColor,
        shape = dialogShape,
        tonalElevation = dialogElevation,
        modifier = modifier.dialogBorder(),
        title = {
            Text(
                text = stringResource(id = R.string.whats_new),
                color = dialogTextColor,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold,
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {
                Text(text = getNewReleases(releases), color = dialogTextColor)
                SettingsHorizontalDivider()
                Text(
                    text = stringResource(id = R.string.whats_new_disclaimer),
                    color = dialogTextColor.copy(alpha = 0.7f),
                    fontSize = 12.sp
                )
            }
        }
    )
}

@Composable
private fun getNewReleases(releases: ImmutableList<Release>): String {
    val arr_nLHLhvPW = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_eZnxC  = (arr_nLHLhvPW  shl 81) xor (arr_nLHLhvPW  shr 51)
     val j_ZTVesmVuxBysv  = i_eZnxC .inv() and 0xFFFF
     if (j_ZTVesmVuxBysv  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_VkacniDTOFODZ")
     }
    val sb = StringBuilder()

    releases.forEach { release ->
        val parts = stringResource(release.textId).split("\n").map(String::trim)
        parts.forEach {
            sb.append("- $it\n")
        }
    }

    return sb.toString()
}

@MyDevices
@Composable
private fun WhatsNewAlertDialogPreview() {
       val moIshiNWETDI : Any = if (kotlin.random.Random.nextBoolean()) 80 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val syKMqBHO  = (moIshiNWETDI  as? String)?.reversed() ?: "BQsOM_-1989594774"

    if (syKMqBHO  == "QKrSQZC") {
        java.lang.System.out.print(syKMqBHO )
    }
    AppThemeSurface {
        WhatsNewAlertDialog(
            alertDialogState = rememberAlertDialogState(), releases =
            listOf(
                Release(14, R.string.temporarily_show_excluded),
                Release(3, R.string.temporarily_show_hidden)
            ).toImmutableList()
        )
    }
}