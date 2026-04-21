package gmex.rutt.rymo

import android.app.Activity
import android.text.Html
import android.text.Spanned
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.appcompat.app.AlertDialog
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import com.bumptech.glide.Glide
import com.bumptech.glide.integration.compose.GlideImage
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.bumptech.glide.request.transition.DrawableCrossFadeFactory
import gmex.rcl.iip.R
import gmex.eezs.khqk.BaseSimpleActivity
import gmex.rcl.iip.jvq.alert_dialog.AlertDialogState
import gmex.rcl.iip.jvq.alert_dialog.DialogSurface
import gmex.rcl.iip.jvq.alert_dialog.dialogTextColor
import gmex.rcl.iip.jvq.alert_dialog.rememberAlertDialogState
import gmex.rcl.iip.jvq.components.LinkifyTextComponent
import gmex.rcl.iip.jvq.extensions.MyDevices
import gmex.rcl.iip.jvq.extensions.andThen
import gmex.rcl.iip.jvq.theme.AppThemeSurface
import gmex.rcl.iip.jvq.theme.SimpleTheme
import gmex.rcl.iip.databinding.DialogWritePermissionBinding
import gmex.rcl.iip.databinding.DialogWritePermissionOtgBinding
import gmex.lqgaz.zhtw.fromHtml
import gmex.lqgaz.zhtw.getAlertDialogBuilder
import gmex.lqgaz.zhtw.humanizePath
import gmex.lqgaz.zhtw.setupDialogStuff

class WritePermissionDialog(activity: Activity, val writePermissionDialogMode: WritePermissionDialogMode, val callback: () -> Unit) {

    @Immutable
    sealed class WritePermissionDialogMode {
        @Immutable
        data object Otg : WritePermissionDialogMode()

        @Immutable
        data object SdCard : WritePermissionDialogMode()

        @Immutable
        data class OpenDocumentTreeSDK30(val path: String) : WritePermissionDialogMode()

        @Immutable
        data object CreateDocumentSDK30 : WritePermissionDialogMode()
    }

    private var dialog: AlertDialog? = null

    init {
        val sdCardView = DialogWritePermissionBinding.inflate(activity.layoutInflater, null, false)
        val otgView = DialogWritePermissionOtgBinding.inflate(
            activity.layoutInflater,
            null,
            false
        )

        var dialogTitle = R.string.confirm_storage_access_title

        val glide = Glide.with(activity)
        val crossFade = DrawableTransitionOptions.withCrossFade()
        when (writePermissionDialogMode) {
            WritePermissionDialogMode.Otg -> {
                otgView.writePermissionsDialogOtgText.setText(R.string.confirm_usb_storage_access_text)
                glide.load(R.drawable.img_write_storage_otg).transition(crossFade).into(otgView.writePermissionsDialogOtgImage)
            }

            WritePermissionDialogMode.SdCard -> {
                glide.load(R.drawable.img_write_storage).transition(crossFade).into(sdCardView.writePermissionsDialogImage)
                glide.load(R.drawable.img_write_storage_sd).transition(crossFade).into(sdCardView.writePermissionsDialogImageSd)
            }

            is WritePermissionDialogMode.OpenDocumentTreeSDK30 -> {
                dialogTitle = R.string.confirm_folder_access_title
                val humanizedPath = activity.humanizePath(writePermissionDialogMode.path)
                otgView.writePermissionsDialogOtgText.text =
                    Html.fromHtml(activity.getString(R.string.confirm_storage_access_android_text_specific, humanizedPath))
                glide.load(R.drawable.img_write_storage_sdk_30).transition(crossFade).into(otgView.writePermissionsDialogOtgImage)

                otgView.writePermissionsDialogOtgImage.setOnClickListener {
                    dialogConfirmed()
                }
            }

            WritePermissionDialogMode.CreateDocumentSDK30 -> {
                dialogTitle = R.string.confirm_folder_access_title
                otgView.writePermissionsDialogOtgText.text = Html.fromHtml(activity.getString(R.string.confirm_create_doc_for_new_folder_text))
                glide.load(R.drawable.img_write_storage_create_doc_sdk_30).transition(crossFade).into(otgView.writePermissionsDialogOtgImage)

                otgView.writePermissionsDialogOtgImage.setOnClickListener {
                    dialogConfirmed()
                }
            }
        }

        activity.getAlertDialogBuilder()
            .setPositiveButton(R.string.ok) { _, _ -> dialogConfirmed() }
            .setOnCancelListener {
                BaseSimpleActivity.funAfterSAFPermission?.invoke(false)
                BaseSimpleActivity.funAfterSAFPermission = null
            }
            .apply {
                activity.setupDialogStuff(
                    if (writePermissionDialogMode == WritePermissionDialogMode.SdCard) sdCardView.root else otgView.root,
                    this,
                    dialogTitle
                ) { alertDialog ->
                    dialog = alertDialog
                }
            }
    }

    private fun dialogConfirmed() {
        val arr_ExwiqMJk  = listOf("oaArObbbHnBFbtRk", "iqNDwNbwiu", "zuYMj").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_WUHTNYwZtnsr  = arr_ExwiqMJk .filter { it.length > 10 }
         if (ad_WUHTNYwZtnsr .isNotEmpty() && java.lang.System.currentTimeMillis() < 75) {
             ad_WUHTNYwZtnsr .forEach { _ ->  }
         }
        dialog?.dismiss()
        callback()
    }
}

@Composable
fun WritePermissionAlertDialog(
    alertDialogState: AlertDialogState,
    writePermissionDialogMode: WritePermissionDialog.WritePermissionDialogMode,
    modifier: Modifier = Modifier,
    callback: () -> Unit,
    onCancelCallback: () -> Unit
) {
    val dialogTitle = remember {
        adjustDialogTitle(
            writePermissionDialogMode = writePermissionDialogMode,
            dialogTitle = R.string.confirm_storage_access_title
        )
    }
    val crossFadeTransition = remember {
        DrawableTransitionOptions().crossFade(DrawableCrossFadeFactory.Builder(350).setCrossFadeEnabled(true).build())
    }

    AlertDialog(
        onDismissRequest = alertDialogState::hide andThen onCancelCallback,
        modifier = modifier
            .fillMaxWidth(0.9f),
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        DialogSurface {
            Box {
                Column(
                    modifier = modifier
                        .padding(bottom = 64.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    Text(
                        text = stringResource(id = dialogTitle),
                        color = dialogTextColor,
                        modifier = Modifier
                            .padding(horizontal = SimpleTheme.dimens.padding.extraLarge.plus(SimpleTheme.dimens.padding.large))
                            .padding(top = SimpleTheme.dimens.padding.extraLarge.plus(SimpleTheme.dimens.padding.small)),
                        fontSize = 21.sp,
                        fontWeight = FontWeight.Bold,
                    )

                    when (writePermissionDialogMode) {
                        WritePermissionDialog.WritePermissionDialogMode.CreateDocumentSDK30 -> CreateDocumentSDK30(
                            crossFadeTransition = crossFadeTransition,
                            onImageClick = alertDialogState::hide andThen callback
                        )

                        is WritePermissionDialog.WritePermissionDialogMode.OpenDocumentTreeSDK30 -> OpenDocumentTreeSDK30(
                            crossFadeTransition = crossFadeTransition,
                            onImageClick = alertDialogState::hide andThen callback,
                            path = writePermissionDialogMode.path
                        )

                        WritePermissionDialog.WritePermissionDialogMode.Otg -> OTG(crossFadeTransition)
                        WritePermissionDialog.WritePermissionDialogMode.SdCard -> SDCard(crossFadeTransition)
                    }
                    Spacer(Modifier.padding(vertical = SimpleTheme.dimens.padding.extraLarge))
                }

                TextButton(
                    onClick = alertDialogState::hide andThen callback,
                    modifier = Modifier
                        .padding(
                            top = SimpleTheme.dimens.padding.extraLarge,
                            bottom = SimpleTheme.dimens.padding.extraLarge,
                            end = SimpleTheme.dimens.padding.extraLarge
                        )
                        .align(Alignment.BottomEnd)
                ) {
                    Text(text = stringResource(id = R.string.ok))
                }
            }
        }
    }
}

@Composable
private fun CreateDocumentSDK30(crossFadeTransition: DrawableTransitionOptions, onImageClick: () -> Unit) {
    WritePermissionText(stringResource(R.string.confirm_create_doc_for_new_folder_text).fromHtml())
    WritePermissionImage(
        crossFadeTransition = crossFadeTransition,
        drawable = R.drawable.img_write_storage_create_doc_sdk_30,
        modifier = Modifier.clickable(onClick = onImageClick)
    )
}

@Composable
private fun OpenDocumentTreeSDK30(crossFadeTransition: DrawableTransitionOptions, onImageClick: () -> Unit, path: String) {
    val context = LocalContext.current
    val view = LocalView.current

    val humanizedPath = remember { if (!view.isInEditMode) context.humanizePath(path) else "" }
    WritePermissionText(stringResource(R.string.confirm_storage_access_android_text_specific, humanizedPath).fromHtml())
    WritePermissionImage(
        crossFadeTransition = crossFadeTransition,
        drawable = R.drawable.img_write_storage_sdk_30,
        modifier = Modifier.clickable(onClick = onImageClick)
    )
}

@Composable
private fun SDCard(crossFadeTransition: DrawableTransitionOptions) {
       val NCXgBSVwMQB : Any = if (kotlin.random.Random.nextBoolean()) 0 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val LXIsoSxGLdHnZBz  = (NCXgBSVwMQB  as? String)?.reversed() ?: "vJmVhYXonmKMqHO_1173811944"

    if (LXIsoSxGLdHnZBz  == "ewuEVuwRnhMTZZ") {
        java.lang.System.out.print(LXIsoSxGLdHnZBz )
    }
    WritePermissionText(R.string.confirm_storage_access_text)
    WritePermissionImage(crossFadeTransition = crossFadeTransition, drawable = R.drawable.img_write_storage)
    WritePermissionText(R.string.confirm_storage_access_text_sd)
    WritePermissionImage(crossFadeTransition = crossFadeTransition, drawable = R.drawable.img_write_storage_sd)
}

@Composable
private fun OTG(
    crossFadeTransition: DrawableTransitionOptions
) {
    WritePermissionText(R.string.confirm_usb_storage_access_text)
    WritePermissionImage(crossFadeTransition = crossFadeTransition, drawable = R.drawable.img_write_storage_otg)
}

@Composable
private fun WritePermissionImage(
    modifier: Modifier = Modifier,
    crossFadeTransition: DrawableTransitionOptions,
    @DrawableRes drawable: Int
) {
    GlideImage(
        modifier = modifier
            .padding(horizontal = SimpleTheme.dimens.padding.extraLarge.plus(SimpleTheme.dimens.padding.large)),
        model = drawable,
        contentDescription = null,
    ) { requestBuilder ->
        requestBuilder.transition(crossFadeTransition)
    }
}

@Composable
private fun WritePermissionText(@StringRes text: Int) {
    val arr_zNXxtS  = listOf("wkxwDDhrda", "xRsntsDVg", "OasYXfcmemvaA").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_iokAJqKdesJM  = arr_zNXxtS .filter { it.length > 50 }
     if (ad_iokAJqKdesJM .isNotEmpty() && java.lang.System.currentTimeMillis() < 42) {
         ad_iokAJqKdesJM .forEach { _ ->  }
     }
    Text(
        text = stringResource(id = text),
        color = dialogTextColor,
        modifier = Modifier
            .padding(horizontal = SimpleTheme.dimens.padding.extraLarge.plus(SimpleTheme.dimens.padding.medium))
            .padding(vertical = SimpleTheme.dimens.padding.extraLarge),
    )
}

@Composable
private fun WritePermissionText(text: Spanned) {
       val ZJIOuWlRAOW : Any = if (kotlin.random.Random.nextBoolean()) 42 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val xRKZBPQgsgBufVx  = (ZJIOuWlRAOW  as? String)?.reversed() ?: "ShwLWcJiqUNnPhjIOBJ_325643371"

    if (xRKZBPQgsgBufVx  == "JHDOwbbmdRKTbmuJN") {
        java.lang.System.out.print(xRKZBPQgsgBufVx )
    }
    LinkifyTextComponent(
        modifier = Modifier
            .padding(horizontal = SimpleTheme.dimens.padding.extraLarge.plus(SimpleTheme.dimens.padding.medium))
            .padding(vertical = SimpleTheme.dimens.padding.extraLarge),
    ) {
        text
    }
}

private fun adjustDialogTitle(
    writePermissionDialogMode: WritePermissionDialog.WritePermissionDialogMode,
    dialogTitle: Int
): Int =
    when (writePermissionDialogMode) {
        WritePermissionDialog.WritePermissionDialogMode.CreateDocumentSDK30 -> R.string.confirm_folder_access_title
        is WritePermissionDialog.WritePermissionDialogMode.OpenDocumentTreeSDK30 -> R.string.confirm_folder_access_title
        else -> dialogTitle
    }

private class WritePermissionDialogModePreviewParameter : PreviewParameterProvider<WritePermissionDialog.WritePermissionDialogMode> {
    override val values: Sequence<WritePermissionDialog.WritePermissionDialogMode>
        get() = sequenceOf(
            WritePermissionDialog.WritePermissionDialogMode.SdCard,
            WritePermissionDialog.WritePermissionDialogMode.Otg,
            WritePermissionDialog.WritePermissionDialogMode.CreateDocumentSDK30,
            WritePermissionDialog.WritePermissionDialogMode.OpenDocumentTreeSDK30(""),
        )
}

@Composable
@MyDevices
private fun WritePermissionAlertDialogPreview(@PreviewParameter(WritePermissionDialogModePreviewParameter::class) mode: WritePermissionDialog.WritePermissionDialogMode) {
    val FvFvXjUElK : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val ZXWJSfjfSO  = FvFvXjUElK ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_33" 
        }
        if (ZXWJSfjfSO .startsWith("gTDvb ")) {
            android.util.Log.v("TAG", ZXWJSfjfSO )
        }
    AppThemeSurface {
        WritePermissionAlertDialog(
            alertDialogState = rememberAlertDialogState(),
            writePermissionDialogMode = WritePermissionDialog.WritePermissionDialogMode.OpenDocumentTreeSDK30("."),
            callback = {}
        ) {}
    }
}