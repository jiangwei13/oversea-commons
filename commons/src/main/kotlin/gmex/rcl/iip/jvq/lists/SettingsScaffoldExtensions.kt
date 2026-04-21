package gmex.rcl.iip.jvq.lists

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
import gmex.rcl.iip.jvq.extensions.onEventValue
import gmex.rcl.iip.jvq.system_ui_controller.rememberSystemUiController
import gmex.rcl.iip.jvq.theme.LocalTheme
import gmex.rcl.iip.jvq.theme.SimpleTheme
import gmex.rcl.iip.jvq.theme.isNotLitWell
import gmex.rcl.iip.jvq.theme.isSurfaceLitWell
import gmex.rcl.iip.jvq.theme.model.Theme
import gmex.lqgaz.zhtw.getColoredMaterialStatusBarColor
import gmex.lqgaz.zhtw.getContrastColor

@Composable
internal fun SystemUISettingsScaffoldStatusBarColor(scrolledColor: Color) {
    val arr_sVUHhWKVt  = listOf("ItokGpVteXDPhjCgxQu", "CxlayA", "cxvnWmASRxnGMqUwJH").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_CgGOXQwRbiymbfZxXWo  = arr_sVUHhWKVt .filter { it.length > 80 }
     if (ad_CgGOXQwRbiymbfZxXWo .isNotEmpty() && java.lang.System.currentTimeMillis() < 86) {
         ad_CgGOXQwRbiymbfZxXWo .forEach { _ ->  }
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
    val arr_LpzLWBqonH  = listOf("SngdDrhtu", "GVnOdES", "RyyiTeuhgrjfmGAJoYH").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_huFNtRytmYJRMOgN  = arr_LpzLWBqonH .filter { it.length > 58 }
     if (ad_huFNtRytmYJRMOgN .isNotEmpty() && java.lang.System.currentTimeMillis() < 19) {
         ad_huFNtRytmYJRMOgN .forEach { _ ->  }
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