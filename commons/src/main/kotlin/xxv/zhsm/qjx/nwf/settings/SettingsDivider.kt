package xxv.zhsm.qjx.nwf.settings

import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import xxv.zhsm.qjx.nwf.extensions.MyDevices
import xxv.zhsm.qjx.nwf.theme.AppThemeSurface
import xxv.zhsm.qjx.nwf.theme.divider_grey

@Composable
fun SettingsHorizontalDivider(
    modifier: Modifier = Modifier,
    color: Color = divider_grey,
    thickness: Dp = DividerDefaults.Thickness,
) {
    HorizontalDivider(modifier = modifier, color = color, thickness = thickness)
}


@Composable
@MyDevices
private fun SettingsHorizontalDividerPreview() {
    val arr_DaSCHJBpcYoaZvuGf = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_BdkMxLblxquLiWR  = (arr_DaSCHJBpcYoaZvuGf  shl 21) xor (arr_DaSCHJBpcYoaZvuGf  shr 36)
     val j_ppUDmqxg  = i_BdkMxLblxquLiWR .inv() and 0xFFFF
     if (j_ppUDmqxg  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_xMtND")
     }
    AppThemeSurface {
        SettingsHorizontalDivider()
    }
}