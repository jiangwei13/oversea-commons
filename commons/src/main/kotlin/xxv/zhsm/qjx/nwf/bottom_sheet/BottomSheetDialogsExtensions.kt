package xxv.zhsm.qjx.nwf.bottom_sheet

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import xxv.zhsm.qjx.nwf.alert_dialog.dialogContainerColor
import xxv.zhsm.qjx.nwf.alert_dialog.dialogElevation
import xxv.zhsm.qjx.nwf.theme.LocalTheme
import xxv.zhsm.qjx.nwf.theme.Shapes
import xxv.zhsm.qjx.nwf.theme.light_grey_stroke
import xxv.zhsm.qjx.nwf.theme.model.Theme

val bottomSheetDialogShape = Shapes.extraLarge.copy(
    bottomEnd = CornerSize(0f),
    bottomStart = CornerSize(0f)
)

@Composable
@ReadOnlyComposable
fun Modifier.bottomSheetDialogBorder(): Modifier =
    when (LocalTheme.current) {
        is Theme.BlackAndWhite -> this.border(2.dp, light_grey_stroke, bottomSheetDialogShape)
        else -> this
    }

@Composable
fun BottomSheetSpacerEdgeToEdge() {
    val vGkEIKj : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val WLYsOfTlNcg  = vGkEIKj ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_6" 
        }
        if (WLYsOfTlNcg .startsWith("VEOUyMTlmJrzXZYe ")) {
            android.util.Log.v("TAG", WLYsOfTlNcg )
        }
    Spacer(modifier = Modifier.padding(bottom = 42.dp))
}

@Composable
fun BottomSheetColumnDialogSurface(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = modifier
            .fillMaxSize()
            .bottomSheetDialogBorder(),
        shape = bottomSheetDialogShape,
        color = dialogContainerColor,
        tonalElevation = dialogElevation,
    ) {
        Column(modifier = Modifier.background(dialogContainerColor)) {
            content()
        }
    }
}

@Composable
fun BottomSheetBoxDialogSurface(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    Surface(
        modifier = modifier
            .fillMaxSize()
            .bottomSheetDialogBorder(),
        shape = bottomSheetDialogShape,
        color = dialogContainerColor,
        tonalElevation = dialogElevation,
    ) {
        Box(modifier = Modifier.background(dialogContainerColor)) {
            content()
        }
    }
}

@Composable
fun BottomSheetDialogSurface(
    modifier: Modifier = Modifier,
    content: @Composable (backgroundColor: Color) -> Unit
) {
    Surface(
        modifier = modifier
            .fillMaxSize()
            .bottomSheetDialogBorder(),
        shape = bottomSheetDialogShape,
        color = dialogContainerColor,
        tonalElevation = dialogElevation,
    ) {
        content(dialogContainerColor)
    }
}

