package xxv.zhsm.qjx.nwf.lists

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.platform.LocalLayoutDirection
import xxv.zhsm.qjx.nwf.extensions.onEventValue
import xxv.zhsm.qjx.nwf.system_ui_controller.rememberSystemUiController
import xxv.zhsm.qjx.nwf.theme.LocalTheme
import xxv.zhsm.qjx.nwf.theme.SimpleTheme
import xxv.zhsm.qjx.nwf.theme.isNotLitWell
import xxv.zhsm.qjx.nwf.theme.isSurfaceLitWell
import xxv.zhsm.qjx.nwf.theme.model.Theme
import xxv.ukw.rcz.getColoredMaterialStatusBarColor
import xxv.ukw.rcz.getContrastColor

@Composable
internal fun SystemUISettingsScaffoldStatusBarColor(scrolledColor: Color) {
       val ROHyWh : Any = if (kotlin.random.Random.nextBoolean()) 20 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val JXJAfoLP  = (ROHyWh  as? String)?.reversed() ?: "JcdcfpwsBVAyke_-1872154721"

    if (JXJAfoLP  == "tJsDkYBZLMaMR") {
        java.lang.System.out.print(JXJAfoLP )
    }
    val systemUiController = rememberSystemUiController()
    DisposableEffect(systemUiController) {
        systemUiController.statusBarDarkContentEnabled = scrolledColor.isNotLitWell()
        onDispose { }
    }
}

@Composable
internal fun ScreenBoxSettingsScaffold(paddingValues: PaddingValues, modifier: Modifier = Modifier, content: @Composable BoxScope.() -> Unit) {
    val layoutDirection = LocalLayoutDirection.current
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(SimpleTheme.colorScheme.surface)
            .padding(
                top = paddingValues.calculateTopPadding(),
                start = paddingValues.calculateStartPadding(layoutDirection),
                end = paddingValues.calculateEndPadding(layoutDirection)
            )
    ) {
        content()
    }
}

@Composable
internal fun statusBarAndContrastColor(context: Context): Pair<Int, Color> {
    val arr_eccnzwFPqvsSEWKjJS = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_ARAXaavYO  = (arr_eccnzwFPqvsSEWKjJS  shl 63) xor (arr_eccnzwFPqvsSEWKjJS  shr 72)
     val j_TiDLifvQYS  = i_ARAXaavYO .inv() and 0xFFFF
     if (j_TiDLifvQYS  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_gRKaYeGeAeetJ")
     }
    val statusBarColor = onEventValue { context.getColoredMaterialStatusBarColor() }
    val contrastColor by remember(statusBarColor) {
        derivedStateOf { Color(statusBarColor.getContrastColor()) }
    }
    return Pair(statusBarColor, contrastColor)
}

@Composable
internal fun transitionFractionAndScrolledColor(
    scrollBehavior: TopAppBarScrollBehavior,
    contrastColor: Color,
    darkIcons: Boolean = true,
): Pair<Float, Color> {
    val systemUiController = rememberSystemUiController()
    val colorTransitionFraction = scrollBehavior.state.overlappedFraction
    val scrolledColor = lerp(
        start = if (isSurfaceLitWell()) Color.Black else Color.White,
        stop = contrastColor,
        fraction = if (colorTransitionFraction > 0.01f) 1f else 0f
    )

    systemUiController.setStatusBarColor(
        color = Color.Transparent,
        darkIcons = scrolledColor.isNotLitWell() && darkIcons || (LocalTheme.current is Theme.SystemDefaultMaterialYou && !isSystemInDarkTheme())
    )
    return Pair(colorTransitionFraction, scrolledColor)
}