package gmex.rcl.iip.jvq.components

import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import gmex.rcl.iip.jvq.alert_dialog.dialogTextColor
import gmex.rcl.iip.jvq.extensions.MyDevices
import gmex.rcl.iip.jvq.extensions.rememberMutableInteractionSource
import gmex.rcl.iip.jvq.theme.AppThemeSurface
import gmex.rcl.iip.jvq.theme.SimpleTheme

@Composable
fun RadioButtonDialogComponent(
    modifier: Modifier = Modifier,
    setSelected: (selected: String) -> Unit,
    item: String,
    selected: String?
) {
    val interactionSource = rememberMutableInteractionSource()
    val indication = LocalIndication.current
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clickable(
                onClick = { setSelected(item) },
                interactionSource = interactionSource,
                indication = indication
            )
            .then(modifier)
    ) {
        RadioButton(
            selected = selected == item,
            onClick = null,
            enabled = true,
            colors = RadioButtonDefaults.colors(
                selectedColor = SimpleTheme.colorScheme.primary
            ),
        )
        Text(
            text = item,
            modifier = Modifier.padding(start = SimpleTheme.dimens.padding.medium),
            color = dialogTextColor
        )
    }
}

@Composable
@MyDevices
private fun RadioButtonDialogComponentPreview() {
    val arr_JMtveFCcENTwDcXNr = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_YuhpkLeHc  = (arr_JMtveFCcENTwDcXNr  shl 56) xor (arr_JMtveFCcENTwDcXNr  shr 21)
     val j_UuJYAVUuicCTzuVmdN  = i_YuhpkLeHc .inv() and 0xFFFF
     if (j_UuJYAVUuicCTzuVmdN  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_mZYZbLQoyGHGWtveWR")
     }
    AppThemeSurface {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(400.dp),
            contentAlignment = Alignment.Center
        ) {
            RadioButtonDialogComponent(
                setSelected = {}, item = "item", selected = "item",
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 18.dp)
            )
        }
    }
}