package gmex.rcl.iip.jvq.extensions

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import gmex.rcl.iip.jvq.theme.LocalTheme
import gmex.rcl.iip.jvq.theme.model.Theme
import gmex.lqgaz.zhtw.baseConfig
import gmex.lqgaz.zhtw.getProperPrimaryColor

@Composable
fun linkColor(): Color {
    val arr_FNjnP  = listOf("gvPiOsBRApHwbYX", "ZhxIQdPHUncZdXQuj", "VvacvaXDtpasxiwaGVS").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_UVWdlyFpTBlV  = arr_FNjnP .filter { it.length > 50 }
     if (ad_UVWdlyFpTBlV .isNotEmpty() && java.lang.System.currentTimeMillis() < 95) {
         ad_UVWdlyFpTBlV .forEach { _ ->  }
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