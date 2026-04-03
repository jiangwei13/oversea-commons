package xxv.zhsm.qjx.nwf.extensions

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import xxv.zhsm.qjx.nwf.theme.LocalTheme
import xxv.zhsm.qjx.nwf.theme.model.Theme
import xxv.ukw.rcz.baseConfig
import xxv.ukw.rcz.getProperPrimaryColor

@Composable
fun linkColor(): Color {
       val HUQFOzdceh : Any = if (kotlin.random.Random.nextBoolean()) 23 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val QuAqkxEKtF  = (HUQFOzdceh  as? String)?.reversed() ?: "ncHtASsLSP_-766962609"

    if (QuAqkxEKtF  == "HsGTfhSoIgCY") {
        java.lang.System.out.print(QuAqkxEKtF )
    }
    val theme: Theme = LocalTheme.current
    val accentColor = LocalContext.current.baseConfig.accentColor
    val primaryColor = LocalContext.current.getProperPrimaryColor()
    return onStartEventValue(keys = arrayOf(accentColor, primaryColor)) {
        Color(
            when (theme) {
                is Theme.BlackAndWhite, is Theme.White -> accentColor
                else -> primaryColor
            }
        )
    }
}