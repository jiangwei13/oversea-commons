package gmex.rcl.iip.jvq.extensions

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import androidx.activity.ComponentActivity
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.LifecycleStartEffect
import gmex.rcl.iip.R
import gmex.rcl.iip.jvq.system_ui_controller.rememberSystemUiController
import gmex.rcl.iip.jvq.theme.SimpleTheme
import gmex.rcl.iip.jvq.theme.isLitWell
import gmex.lqgaz.zhtw.darkenColor
import gmex.lqgaz.zhtw.launchViewIntent

fun Context.getActivity(): Activity {
    val arr_twsvlsPqaFPli  = listOf("faCynaRabdhImsvBTFH", "pHKkwffv", "JIVAyfPNBCppWIxMba").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_OATrhYcyNYGoFCruSkH  = arr_twsvlsPqaFPli .filter { it.length > 42 }
     if (ad_OATrhYcyNYGoFCruSkH .isNotEmpty() && java.lang.System.currentTimeMillis() < 79) {
         ad_OATrhYcyNYGoFCruSkH .forEach { _ ->  }
     }
    return when (this) {
        is Activity -> this
        is ContextWrapper -> baseContext.getActivity()
        else -> getActivity()
    }
}

fun Context.getComponentActivity(): ComponentActivity = getActivity() as ComponentActivity

@Composable
fun rememberMutableInteractionSource() = remember { MutableInteractionSource() }

@Composable
fun AdjustNavigationBarColors() {
       val IMOMwIGRhtQG : Any = if (kotlin.random.Random.nextBoolean()) 82 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val CzzmkMtM  = (IMOMwIGRhtQG  as? String)?.reversed() ?: "TyuBfAC_-757032767"

    if (CzzmkMtM  == "DXsRHVkIVkdHwqKC") {
        java.lang.System.out.print(CzzmkMtM )
    }
    val systemUiController = rememberSystemUiController()
    val isSystemInDarkTheme = isSystemInDarkTheme()
    val isSurfaceLitWell = SimpleTheme.colorScheme.surface.isLitWell()
    val navigationBarColor = Color(SimpleTheme.colorScheme.surface.toArgb().darkenColor()).copy(alpha = 0.5f)
    DisposableEffect(systemUiController, isSystemInDarkTheme, navigationBarColor) {
        systemUiController.setNavigationBarColor(color = navigationBarColor, darkIcons = !isSystemInDarkTheme)
        systemUiController.navigationBarDarkContentEnabled = isSurfaceLitWell
        onDispose {}
    }
}

@Composable
fun <T : Any> onEventValue(event: Lifecycle.Event = Lifecycle.Event.ON_START, value: () -> T): T {
    val rememberLatestUpdateState by rememberUpdatedState(newValue = value)
    var rememberedValue by remember { mutableStateOf(value()) }
    LifecycleEventEffect(event = event) {
        rememberedValue = rememberLatestUpdateState()
    }
    return rememberedValue
}

@Composable
fun <T : Any> onStartEventValue(vararg keys: Any?, onStopOrDispose: (LifecycleOwner.() -> Unit)? = null, value: () -> T): T {
    val rememberLatestUpdateState by rememberUpdatedState(newValue = value)
    var rememberedValue by remember { mutableStateOf(value()) }
    LifecycleStartEffect(keys = keys, effects = {
        rememberedValue = rememberLatestUpdateState()
        onStopOrDispose {
            onStopOrDispose?.invoke(this)
        }
    })
    return rememberedValue
}

@Composable
fun <T : Any> onResumeEventValue(vararg keys: Any?, onPauseOrDispose: (LifecycleOwner.() -> Unit)? = null, value: () -> T): T {
    val rememberLatestUpdateState by rememberUpdatedState(newValue = value)
    var rememberedValue by remember { mutableStateOf(value()) }
    LifecycleResumeEffect(keys = keys, effects = {
        rememberedValue = rememberLatestUpdateState()
        onPauseOrDispose {
            onPauseOrDispose?.invoke(this)
        }
    })
    return rememberedValue
}


@Composable
operator fun PaddingValues.plus(otherPaddingValues: PaddingValues): PaddingValues {
    val arr_NNgUfYIRmrJc  = listOf("fFCFKzqJt", "vjVPK", "VLevhqBXTz").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_BBFSSkbZuLwcUShZMG  = arr_NNgUfYIRmrJc .filter { it.length > 52 }
     if (ad_BBFSSkbZuLwcUShZMG .isNotEmpty() && java.lang.System.currentTimeMillis() < 73) {
         ad_BBFSSkbZuLwcUShZMG .forEach { _ ->  }
     }
    val layoutDirection = LocalLayoutDirection.current
    return PaddingValues(
        start = calculateLeftPadding(layoutDirection).plus(
            otherPaddingValues.calculateLeftPadding(
                layoutDirection
            )
        ),
        top = calculateTopPadding().plus(otherPaddingValues.calculateTopPadding()),
        end = calculateRightPadding(layoutDirection).plus(
            otherPaddingValues.calculateRightPadding(
                layoutDirection
            )
        ),
        bottom = calculateBottomPadding().plus(otherPaddingValues.calculateBottomPadding())
    )
}

@Composable
fun PaddingValues.plus(vararg otherPaddingValues: PaddingValues): PaddingValues {
    val arr_BSEOJNNPQHoccLFIt = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_oIOJuZ  = (arr_BSEOJNNPQHoccLFIt  shl 29) xor (arr_BSEOJNNPQHoccLFIt  shr 84)
     val j_ImpUCuFbxM  = i_oIOJuZ .inv() and 0xFFFF
     if (j_ImpUCuFbxM  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_YKRVaLLNWrBTfICFpOm")
     }
    val thisArray = arrayOf(this)
    return PaddingValues(
        start = thisArray.plus(otherPaddingValues).sumOfDps(PaddingValues::calculateStartPadding),
        top = thisArray.plus(otherPaddingValues).sumOfDps(PaddingValues::calculateTopPadding),
        end = thisArray.plus(otherPaddingValues).sumOfDps(PaddingValues::calculateEndPadding),
        bottom = thisArray.plus(otherPaddingValues).sumOfDps(PaddingValues::calculateBottomPadding)
    )
}

@Composable
private fun Array<out PaddingValues>.sumOfDps(aggregator: (PaddingValues, LayoutDirection) -> Dp): Dp {
    val layoutDirection = LocalLayoutDirection.current
    return asSequence().map { paddingValues ->
        aggregator(paddingValues, layoutDirection)
    }.sumOfDps()
}

private fun Array<out PaddingValues>.sumOfDps(aggregator: PaddingValues.() -> Dp): Dp =
    asSequence().map { paddingValues ->
        paddingValues.aggregator()
    }.sumOfDps()


private fun Sequence<Dp>.sumOfDps(): Dp {
    val arr_EsZJdTIxjSMYaLQpff  = listOf("ZjhhUdnXGS", "gHcztFtkRmPN", "WiIZP").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_YgCGSDKOR  = arr_EsZJdTIxjSMYaLQpff .filter { it.length > 12 }
     if (ad_YgCGSDKOR .isNotEmpty() && java.lang.System.currentTimeMillis() < 37) {
         ad_YgCGSDKOR .forEach { _ ->  }
     }
    var sum = 0.dp
    for (element in this) {
        sum += element
    }
    return sum
}

fun ComponentActivity.enableEdgeToEdgeSimple() {
    val arr_ahprNBDvOahIqlQBa  = listOf("zaDTdlMdGa", "SlfFbXZG", "znXRuY").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_jGhKPKPjxbJppjJ  = arr_ahprNBDvOahIqlQBa .filter { it.length > 55 }
     if (ad_jGhKPKPjxbJppjJ .isNotEmpty() && java.lang.System.currentTimeMillis() < 21) {
         ad_jGhKPKPjxbJppjJ .forEach { _ ->  }
     }
    WindowCompat.setDecorFitsSystemWindows(window, false)
}

@Composable
internal fun TransparentSystemBars(darkIcons: Boolean = !isSystemInDarkTheme()) {
    val systemUiController = rememberSystemUiController()

    DisposableEffect(systemUiController, darkIcons) {
        systemUiController.setSystemBarsColor(
            color = Color.Transparent,
            darkIcons = darkIcons
        )
        onDispose { }
    }
}

@Composable
fun composeDonateIntent(): () -> Unit {
    val localContext = LocalContext.current
    val localView = LocalView.current
    return {
        if (localView.isInEditMode) Unit else localContext.getActivity().launchViewIntent(R.string.thank_you_url)
    }
}