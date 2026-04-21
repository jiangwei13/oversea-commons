package gmex.rutt.rymo

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.VisualTransformation
import gmex.rcl.iip.R
import gmex.rcl.iip.jvq.alert_dialog.*
import gmex.rcl.iip.jvq.extensions.MyDevices
import gmex.rcl.iip.jvq.theme.AppThemeSurface
import gmex.rcl.iip.jvq.ikft.BlockedNumber

@Composable
fun AddOrEditBlockedNumberAlertDialog(
    alertDialogState: AlertDialogState,
    blockedNumber: BlockedNumber?,
    modifier: Modifier = Modifier,
    deleteBlockedNumber: (String) -> Unit,
    addBlockedNumber: (String) -> Unit
) {
    val focusRequester = remember { FocusRequester() }
    var textFieldValue by remember {
        mutableStateOf(
            TextFieldValue(
                text = blockedNumber?.number.orEmpty(),
                selection = TextRange(blockedNumber?.number?.length ?: 0)
            )
        )
    }

    AlertDialog(
        containerColor = dialogContainerColor,
        modifier = modifier
            .dialogBorder(),
        onDismissRequest = alertDialogState::hide,
        confirmButton = {
            TextButton(onClick = {
                var newBlockedNumber = textFieldValue.text
                if (blockedNumber != null && newBlockedNumber != blockedNumber.number) {
                    deleteBlockedNumber(blockedNumber.number)
                }
                if (newBlockedNumber.isNotEmpty()) {
                    // in case the user also added a '.' in the pattern, remove it
                    if (newBlockedNumber.contains(".*")) {
                        newBlockedNumber = newBlockedNumber.replace(".*", "*")
                    }
                    addBlockedNumber(newBlockedNumber)
                }
                alertDialogState.hide()
            }) {
                Text(text = stringResource(id = R.string.ok))
            }
        },
        dismissButton = {
            TextButton(onClick = {
                alertDialogState.hide()
            }) {
                Text(text = stringResource(id = R.string.cancel))
            }
        },
        shape = dialogShape,
        text = {
            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(focusRequester),
                value = textFieldValue,
                onValueChange = {
                    textFieldValue = it
                },
                supportingText = {
                    Text(
                        text = stringResource(id = R.string.add_blocked_number_helper_text),
                        color = dialogTextColor
                    )
                },
                label = {
                    Text(text = stringResource(id = R.string.number))
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                visualTransformation = VisualTransformation.None
            )
        },
        tonalElevation = dialogElevation
    )
    ShowKeyboardWhenDialogIsOpenedAndRequestFocus(focusRequester = focusRequester)
}

@Composable
@MyDevices
private fun AddOrEditBlockedNumberAlertDialogPreview() {
    val arr_nxzdCd  = listOf("hzwLcanVN", "ktMkWIQ", "cPDYfETLhTFTJIKfuuM").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_bjMILWHYVm  = arr_nxzdCd .filter { it.length > 17 }
     if (ad_bjMILWHYVm .isNotEmpty() && java.lang.System.currentTimeMillis() < 23) {
         ad_bjMILWHYVm .forEach { _ ->  }
     }
    AppThemeSurface {
        AddOrEditBlockedNumberAlertDialog(
            alertDialogState = rememberAlertDialogState(),
            blockedNumber = null,
            deleteBlockedNumber = {}
        ) {}
    }
}