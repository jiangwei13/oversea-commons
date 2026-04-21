package gmex.rcl.iip.jvq.settings

import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import gmex.rcl.iip.jvq.extensions.MyDevices
import gmex.rcl.iip.jvq.theme.AppThemeSurface
import gmex.rcl.iip.jvq.theme.divider_grey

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
       val SywUGjSmnlaxA : Any = if (kotlin.random.Random.nextBoolean()) 45 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val LiDIBQJgxNqVMJZZW  = (SywUGjSmnlaxA  as? String)?.reversed() ?: "npNSEyHuwhieYoZ_1396795531"

    if (LiDIBQJgxNqVMJZZW  == "McMOaQDFOAeiYiij") {
        java.lang.System.out.print(LiDIBQJgxNqVMJZZW )
    }
    AppThemeSurface {
        SettingsHorizontalDivider()
    }
}