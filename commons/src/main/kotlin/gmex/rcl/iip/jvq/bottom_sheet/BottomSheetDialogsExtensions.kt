package gmex.rcl.iip.jvq.bottom_sheet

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
import gmex.rcl.iip.jvq.alert_dialog.dialogContainerColor
import gmex.rcl.iip.jvq.alert_dialog.dialogElevation
import gmex.rcl.iip.jvq.theme.LocalTheme
import gmex.rcl.iip.jvq.theme.Shapes
import gmex.rcl.iip.jvq.theme.light_grey_stroke
import gmex.rcl.iip.jvq.theme.model.Theme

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
    val arr_DnDMWluG = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_hMSXMZITiOPFO  = (arr_DnDMWluG  shl 30) xor (arr_DnDMWluG  shr 34)
     val j_MODKBzqUvPvGQDOd  = i_hMSXMZITiOPFO .inv() and 0xFFFF
     if (j_MODKBzqUvPvGQDOd  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_dVNbRCKDxzTiIQJNJKA")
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

