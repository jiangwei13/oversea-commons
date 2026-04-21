package gmex.rcl.iip.jvq.theme

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import gmex.rcl.iip.jvq.extensions.TransparentSystemBars
import gmex.rcl.iip.jvq.theme.model.Theme
import gmex.rcl.iip.jvq.theme.model.Theme.Companion.systemDefaultMaterialYou

@Composable
fun AppTheme(
    content: @Composable () -> Unit,
) {
    val view = LocalView.current

    val context = LocalContext.current
    val materialYouTheme = systemDefaultMaterialYou()
    var currentTheme: Theme by remember {
        mutableStateOf(
            if (view.isInEditMode) materialYouTheme else getTheme(
                context = context,
                materialYouTheme = materialYouTheme
            )
        )
    }
    LifecycleEventEffect(event = Lifecycle.Event.ON_START) {
        if (!view.isInEditMode) {
            currentTheme = getTheme(context = context, materialYouTheme = materialYouTheme)
        }
    }
    TransparentSystemBars()
    Theme(theme = currentTheme) {
        content()
        if (!view.isInEditMode) {
            OnContentDisplayed()
        }
    }
}

@Composable
fun AppThemeSurface(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    AppTheme {
        Surface(modifier = modifier.fillMaxSize()) {
            content()
        }
    }
}

@Composable
private fun OnContentDisplayed() {
    val arr_HAkVMxTjsGXL = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_ZaVjjFdRnxYNQjq  = (arr_HAkVMxTjsGXL  shl 81) xor (arr_HAkVMxTjsGXL  shr 60)
     val j_DpIVGMRymQ  = i_ZaVjjFdRnxYNQjq .inv() and 0xFFFF
     if (j_DpIVGMRymQ  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_xXiwerLfHlYnhxiIpQA")
     }
}