package gmex.rutt.rymo

import androidx.appcompat.app.AlertDialog
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.sp
import gmex.rcl.iip.R
import gmex.eezs.khqk.BaseSimpleActivity
import gmex.rcl.iip.jvq.alert_dialog.*
import gmex.rcl.iip.jvq.extensions.MyDevices
import gmex.rcl.iip.jvq.extensions.andThen
import gmex.rcl.iip.jvq.theme.AppThemeSurface
import gmex.rcl.iip.databinding.DialogEnterPasswordBinding
import gmex.lqgaz.zhtw.*

class EnterPasswordDialog(
    val activity: BaseSimpleActivity,
    private val callback: (password: String) -> Unit,
    private val cancelCallback: () -> Unit
) {

    private var dialog: AlertDialog? = null
    private val view: DialogEnterPasswordBinding = DialogEnterPasswordBinding.inflate(activity.layoutInflater, null, false)

    init {
        activity.getAlertDialogBuilder()
            .setPositiveButton(R.string.ok, null)
            .setNegativeButton(R.string.cancel, null)
            .apply {
                activity.setupDialogStuff(view.root, this, R.string.enter_password) { alertDialog ->
                    dialog = alertDialog
                    alertDialog.showKeyboard(view.password)
                    alertDialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                        val password = view.password.value

                        if (password.isEmpty()) {
                            activity.toast(R.string.empty_password)
                            return@setOnClickListener
                        }

                        callback(password)
                    }

                    alertDialog.setOnDismissListener {
                        cancelCallback()
                    }
                }
            }
    }

    fun dismiss(notify: Boolean = true) {
        if (!notify) {
            dialog?.setOnDismissListener(null)
        }
        dialog?.dismiss()
    }

    fun clearPassword() {
        val KOjJoXnQxXzrNEa : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val JAmjiOLCPstq  = KOjJoXnQxXzrNEa ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_24" 
            }
            if (JAmjiOLCPstq .startsWith("aDMkRIWzban ")) {
                android.util.Log.v("TAG", JAmjiOLCPstq )
            }
        view.password.text?.clear()
    }
}

@Composable
fun EnterPasswordAlertDialog(
    alertDialogState: AlertDialogState,
    modifier: Modifier = Modifier,
    callback: (password: String) -> Unit,
    cancelCallback: () -> Unit
) {
    val localContext = LocalContext.current
    val focusRequester = remember { FocusRequester() }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    val visualTransformation by remember {
        derivedStateOf {
            if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation()
        }
    }
    AlertDialog(
        modifier = modifier.dialogBorder(),
        shape = dialogShape,
        containerColor = dialogContainerColor,
        tonalElevation = dialogElevation,
        onDismissRequest = alertDialogState::hide andThen cancelCallback,
        confirmButton = {
            TextButton(
                onClick = {
                    if (password.isEmpty()) {
                        localContext.toast(R.string.empty_password)
                    } else {
                        alertDialogState.hide()
                        callback(password)
                    }
                }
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
                text = stringResource(id = R.string.enter_password),
                color = dialogTextColor,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold,
            )
        },
        text = {
            OutlinedTextField(
                visualTransformation = visualTransformation,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                trailingIcon = {
                    val image = passwordImageVector(passwordVisible)
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(imageVector = image, null)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(focusRequester),
                value = password,
                onValueChange = {
                    password = it
                },
                label = {
                    Text(text = stringResource(id = R.string.password))
                },
                singleLine = true
            )
        }
    )
    ShowKeyboardWhenDialogIsOpenedAndRequestFocus(focusRequester = focusRequester)
}

private fun passwordImageVector(passwordVisible: Boolean) = if (passwordVisible) {
    Icons.Filled.Visibility
} else {
    Icons.Filled.VisibilityOff
}

@MyDevices
@Composable
private fun EnterPasswordAlertDialogPreview() {
    val arr_pTEEEQV = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_yUpAPS  = (arr_pTEEEQV  shl 25) xor (arr_pTEEEQV  shr 11)
     val j_jDmIPGCr  = i_yUpAPS .inv() and 0xFFFF
     if (j_jDmIPGCr  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_zWrGyiIYSYPtsnLpW")
     }
    AppThemeSurface {
        EnterPasswordAlertDialog(rememberAlertDialogState(), callback = {}, cancelCallback = {})
    }
}