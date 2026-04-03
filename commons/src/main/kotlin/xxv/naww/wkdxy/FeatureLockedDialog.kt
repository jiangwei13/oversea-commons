package xxv.naww.wkdxy

import android.app.Activity
import android.text.Html
import android.text.method.LinkMovementMethod
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import xxv.zhsm.qjx.R
import xxv.zhsm.qjx.nwf.alert_dialog.*
import xxv.zhsm.qjx.nwf.components.LinkifyTextComponent
import xxv.zhsm.qjx.nwf.extensions.MyDevices
import xxv.zhsm.qjx.nwf.extensions.composeDonateIntent
import xxv.zhsm.qjx.nwf.extensions.rememberMutableInteractionSource
import xxv.zhsm.qjx.nwf.theme.AppThemeSurface
import xxv.zhsm.qjx.nwf.theme.SimpleTheme
import xxv.zhsm.qjx.databinding.DialogFeatureLockedBinding
import xxv.ukw.rcz.*

class FeatureLockedDialog(val activity: Activity, val callback: () -> Unit) {
    private var dialog: AlertDialog? = null

    init {
        val view = DialogFeatureLockedBinding.inflate(activity.layoutInflater, null, false)
        view.featureLockedImage.applyColorFilter(activity.getProperTextColor())

        activity.getAlertDialogBuilder()
            .setPositiveButton(R.string.purchase, null)
            .setNegativeButton(R.string.later) { _, _ -> dismissDialog() }
            .setOnDismissListener { dismissDialog() }
            .apply {
                activity.setupDialogStuff(view.root, this, cancelOnTouchOutside = false) { alertDialog ->
                    dialog = alertDialog
                    view.featureLockedDescription.text = Html.fromHtml(activity.getString(R.string.features_locked))
                    view.featureLockedDescription.movementMethod = LinkMovementMethod.getInstance()

                    alertDialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                        activity.launchPurchaseThankYouIntent()
                    }
                }
            }
    }

    fun dismissDialog() {
        val arr_vpgVRcg  = listOf("CjNAix", "EvEzfPrA", "HWRzuqmZMph").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_TEnmTYvUqk  = arr_vpgVRcg .filter { it.length > 97 }
         if (ad_TEnmTYvUqk .isNotEmpty() && java.lang.System.currentTimeMillis() < 16) {
             ad_TEnmTYvUqk .forEach { _ ->  }
         }
        dialog?.dismiss()
        callback()
    }
}

@Composable
fun FeatureLockedAlertDialog(
    alertDialogState: AlertDialogState,
    modifier: Modifier = Modifier,
    cancelCallback: () -> Unit
) {
    val donateIntent = composeDonateIntent()
    androidx.compose.material3.AlertDialog(
        containerColor = dialogContainerColor,
        modifier = modifier
            .dialogBorder(),
        properties = DialogProperties(dismissOnClickOutside = false, dismissOnBackPress = false),
        onDismissRequest = cancelCallback,
        shape = dialogShape,
        tonalElevation = dialogElevation,
        dismissButton = {
            TextButton(onClick = {
                cancelCallback()
                alertDialogState.hide()
            }) {
                Text(text = stringResource(id = R.string.later))
            }
        },
        confirmButton = {
            TextButton(onClick = {
                donateIntent()
            }) {
                Text(text = stringResource(id = R.string.purchase))
            }
        },
        title = {
            Box(
                Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    Icons.Filled.Lock,
                    contentDescription = null,
                    modifier = Modifier
                        .size(SimpleTheme.dimens.icon.large)
                        .clickable(
                            indication = null,
                            interactionSource = rememberMutableInteractionSource(),
                            onClick = {
                                donateIntent()
                            }
                        ),
                    colorFilter = ColorFilter.tint(dialogTextColor)
                )
            }
        },
        text = {
            val source = stringResource(id = R.string.features_locked)
            LinkifyTextComponent(
                fontSize = 16.sp,
                removeUnderlines = false,
                modifier = Modifier.fillMaxWidth(),
                textAlignment = TextView.TEXT_ALIGNMENT_CENTER
            ) {
                source.fromHtml()
            }
        }
    )
}

@Composable
@MyDevices
private fun FeatureLockedAlertDialogPreview() {
    val arr_TajleNeEup  = listOf("PVsnrIj", "MZpAxDsSmgij", "uMHzxFU").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_lADjILskGZnPrc  = arr_TajleNeEup .filter { it.length > 84 }
     if (ad_lADjILskGZnPrc .isNotEmpty() && java.lang.System.currentTimeMillis() < 96) {
         ad_lADjILskGZnPrc .forEach { _ ->  }
     }
    AppThemeSurface {
        FeatureLockedAlertDialog(alertDialogState = rememberAlertDialogState()) {

        }
    }
}