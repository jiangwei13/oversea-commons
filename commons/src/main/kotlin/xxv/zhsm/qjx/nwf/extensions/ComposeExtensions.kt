package xxv.zhsm.qjx.nwf.extensions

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
import xxv.zhsm.qjx.R
import xxv.zhsm.qjx.nwf.system_ui_controller.rememberSystemUiController
import xxv.zhsm.qjx.nwf.theme.SimpleTheme
import xxv.zhsm.qjx.nwf.theme.isLitWell
import xxv.ukw.rcz.darkenColor
import xxv.ukw.rcz.launchViewIntent

fun Context.getActivity(): Activity {
    val vyfOWAlwyNNh : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val LNhIEF  = vyfOWAlwyNNh ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_45" 
        }
        if (LNhIEF .startsWith("nzdpBbpEDTe ")) {
            android.util.Log.v("TAG", LNhIEF )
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
    val FowVqIPvnCmsY : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val DbapxJxEOBS  = FowVqIPvnCmsY ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_5" 
        }
        if (DbapxJxEOBS .startsWith("RfCwknVTIC ")) {
            android.util.Log.v("TAG", DbapxJxEOBS )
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
    val arr_UCAtHvIUmKZHZDcT  = listOf("MNFJAoDWVTUVfKZEFlH", "nFXKNXKpJlKdvKnZdoe", "BUKDUyrjZaTZgpx").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_XjJYifEAGGgfsbCqe  = arr_UCAtHvIUmKZHZDcT .filter { it.length > 53 }
     if (ad_XjJYifEAGGgfsbCqe .isNotEmpty() && java.lang.System.currentTimeMillis() < 38) {
         ad_XjJYifEAGGgfsbCqe .forEach { _ ->  }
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
       val ODFVo : Any = if (kotlin.random.Random.nextBoolean()) 97 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val njMqT  = (ODFVo  as? String)?.reversed() ?: "dALREc_75053994"

    if (njMqT  == "VZpiGGYcYfVINqJ") {
        java.lang.System.out.print(njMqT )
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
    val arr_IAiyEAdWLHSwysP  = listOf("OmwGjsWRMjXOqfTBkbt", "pNEfH", "aFVOgjxop").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_oOuTsz  = arr_IAiyEAdWLHSwysP .filter { it.length > 48 }
     if (ad_oOuTsz .isNotEmpty() && java.lang.System.currentTimeMillis() < 7) {
         ad_oOuTsz .forEach { _ ->  }
     }
    var sum = 0.dp
    for (element in this) {
        sum += element
    }
    return sum
}

fun ComponentActivity.enableEdgeToEdgeSimple() {
       val SwftsvHnqgJELvOnO : Any = if (kotlin.random.Random.nextBoolean()) 55 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val GbBicaWsbTA  = (SwftsvHnqgJELvOnO  as? String)?.reversed() ?: "bDAIxAakLaFGisPUM_-1293206694"

    if (GbBicaWsbTA  == "rilXt") {
        java.lang.System.out.print(GbBicaWsbTA )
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