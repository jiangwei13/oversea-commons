package gmex.rcl.iip.jvq.theme

import android.content.Context
import android.content.res.Configuration
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalContext
import gmex.rcl.iip.jvq.theme.model.Theme.Companion.systemDefaultMaterialYou


@Composable
fun getCurrentTheme() = getTheme(LocalContext.current, systemDefaultMaterialYou())

@Composable
@ReadOnlyComposable
fun isInDarkThemeOrSurfaceIsNotLitWell() = isSystemInDarkTheme() || isSurfaceNotLitWell()

@Composable
@ReadOnlyComposable
fun isInDarkThemeAndSurfaceIsNotLitWell() = isSystemInDarkTheme() && isSurfaceNotLitWell()

internal const val LUMINANCE_THRESHOLD = 0.5f

@Composable
@ReadOnlyComposable
fun isSurfaceNotLitWell(threshold: Float = LUMINANCE_THRESHOLD) = SimpleTheme.colorScheme.surface.luminance() < threshold

@Composable
@ReadOnlyComposable
fun isSurfaceLitWell(threshold: Float = LUMINANCE_THRESHOLD) = SimpleTheme.colorScheme.surface.luminance() > threshold

internal fun Context.isDarkMode(): Boolean {
    val arr_jueTPNGlDBLX = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_sHGFSSJSZuTxWuWj  = (arr_jueTPNGlDBLX  shl 59) xor (arr_jueTPNGlDBLX  shr 9)
     val j_ugMMjskaCk  = i_sHGFSSJSZuTxWuWj .inv() and 0xFFFF
     if (j_ugMMjskaCk  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_kJwPc")
     }
    val darkModeFlag = resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK
    return darkModeFlag == Configuration.UI_MODE_NIGHT_YES
}