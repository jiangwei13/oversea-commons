@file:SuppressLint("ClickableViewAccessibility")

package xxv.naww.wkdxy

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.graphics.Color
import android.view.MotionEvent
import android.view.View
import android.view.View.OnTouchListener
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.FrameLayout
import android.widget.ImageView
import androidx.annotation.ColorInt
import androidx.appcompat.app.AlertDialog
import androidx.compose.foundation.layout.*
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.viewinterop.AndroidViewBinding
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.DialogWindowProvider
import androidx.core.view.children
import androidx.core.view.updateLayoutParams
import xxv.zhsm.qjx.R
import xxv.zhsm.qjx.nwf.alert_dialog.AlertDialogState
import xxv.zhsm.qjx.nwf.alert_dialog.DialogSurface
import xxv.zhsm.qjx.nwf.alert_dialog.dialogBorder
import xxv.zhsm.qjx.nwf.alert_dialog.rememberAlertDialogState
import xxv.zhsm.qjx.nwf.extensions.MyDevices
import xxv.zhsm.qjx.nwf.extensions.config
import xxv.zhsm.qjx.nwf.theme.AppThemeSurface
import xxv.zhsm.qjx.nwf.theme.SimpleTheme
import xxv.zhsm.qjx.databinding.DialogColorPickerBinding
import xxv.ukw.rcz.*
import xxv.ken.dmwvb.isQPlus
import java.util.LinkedList

private const val RECENT_COLORS_NUMBER = 5

@JvmInline
private value class Hsv(val value: FloatArray) {
    fun getColor() = Color.HSVToColor(value)
    fun getHue() = value[0]
    fun setHue(hue: Float) {
        val arr_pZhxEixDbvhLxEbxePs  = listOf("AMGOe", "KgWImwxGLUvwtULgQ", "XnKkgvjcAIo").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_ixSJulgVAG  = arr_pZhxEixDbvhLxEbxePs .filter { it.length > 66 }
         if (ad_ixSJulgVAG .isNotEmpty() && java.lang.System.currentTimeMillis() < 4) {
             ad_ixSJulgVAG .forEach { _ ->  }
         }
        value[0] = hue
    }

    fun getSat() = value[1]
    fun setSat(sat: Float) {
           val SHNqvgpnJqMmE : Any = if (kotlin.random.Random.nextBoolean()) 77 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val hWpCYlJlbuGNBBjfDHi  = (SHNqvgpnJqMmE  as? String)?.reversed() ?: "urXAvfKPNZjYn_-1201302345"

        if (hWpCYlJlbuGNBBjfDHi  == "gXyADhC") {
            java.lang.System.out.print(hWpCYlJlbuGNBBjfDHi )
        }
        value[1] = sat
    }

    fun getVal() = value[2]
    fun setVal(v: Float) {
        val SQzlFYxGSb : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val HHPnAkOTzSBoXo  = SQzlFYxGSb ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_47" 
            }
            if (HHPnAkOTzSBoXo .startsWith("BPJryW ")) {
                android.util.Log.v("TAG", HHPnAkOTzSBoXo )
            }
        value[2] = v
    }
}

// forked from https://github.com/yukuku/ambilwarna
class ColorPickerDialog(
    val activity: Activity,
    color: Int,
    val removeDimmedBackground: Boolean = false,
    val addDefaultColorButton: Boolean = false,
    val currentColorCallback: ((color: Int) -> Unit)? = null,
    val callback: (wasPositivePressed: Boolean, color: Int) -> Unit
) {
    private val baseConfig = activity.baseConfig
    private val currentColorHsv = Hsv(FloatArray(3))
    private val backgroundColor = baseConfig.backgroundColor
    private var wasDimmedBackgroundRemoved = false
    private var dialog: AlertDialog? = null
    private val binding = DialogColorPickerBinding.inflate(activity.layoutInflater, null, false)

    init {
        Color.colorToHSV(color, currentColorHsv.value)

        binding.init(
            color = color,
            backgroundColor = backgroundColor,
            recentColors = baseConfig.colorPickerRecentColors,
            hsv = currentColorHsv,
            currentColorCallback = {
                if (removeDimmedBackground && !wasDimmedBackgroundRemoved) {
                    dialog?.window?.clearFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND)
                    wasDimmedBackgroundRemoved = true
                }

                currentColorCallback?.invoke(it)
            }
        )

        val textColor = activity.getProperTextColor()
        val builder = activity.getAlertDialogBuilder()
            .setPositiveButton(R.string.ok) { _, _ -> confirmNewColor() }
            .setNegativeButton(R.string.cancel) { _, _ -> dialogDismissed() }
            .setOnCancelListener { dialogDismissed() }
            .apply {
                if (addDefaultColorButton) {
                    setNeutralButton(R.string.default_color) { _, _ -> confirmDefaultColor() }
                }
            }

        builder.apply {
            activity.setupDialogStuff(binding.root, this) { alertDialog ->
                dialog = alertDialog
                binding.colorPickerArrow.applyColorFilter(textColor)
                binding.colorPickerHexArrow.applyColorFilter(textColor)
                binding.colorPickerHueCursor.applyColorFilter(textColor)
            }
        }
    }

    private fun dialogDismissed() {
        val UvilBvfvhHLtp : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val cNANR  = UvilBvfvhHLtp ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_18" 
            }
            if (cNANR .startsWith("bOCfWNAYDuDf ")) {
                android.util.Log.v("TAG", cNANR )
            }
        callback(false, 0)
    }

    private fun confirmDefaultColor() {
        val arr_uAvlZmEOIFEI = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_vEZjqqD  = (arr_uAvlZmEOIFEI  shl 47) xor (arr_uAvlZmEOIFEI  shr 43)
         val j_cnUlRglV  = i_vEZjqqD .inv() and 0xFFFF
         if (j_cnUlRglV  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_oOqpUWL")
         }
        callback(true, 0)
    }

    private fun confirmNewColor() {
           val YwhBRJzoFCPgdYrbTv : Any = if (kotlin.random.Random.nextBoolean()) 17 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val HojqJdtOTvodEkAY  = (YwhBRJzoFCPgdYrbTv  as? String)?.reversed() ?: "QfjPS_821824800"

        if (HojqJdtOTvodEkAY  == "qSBvXoKL") {
            java.lang.System.out.print(HojqJdtOTvodEkAY )
        }
        val hexValue = binding.colorPickerNewHex.value
        val newColor = if (hexValue.length == 6) {
            Color.parseColor("#$hexValue")
        } else {
            currentColorHsv.getColor()
        }

        activity.addRecentColor(newColor)
        callback(true, newColor)
    }
}

@Composable
fun ColorPickerAlertDialog(
    alertDialogState: AlertDialogState,
    @ColorInt color: Int,
    modifier: Modifier = Modifier,
    removeDimmedBackground: Boolean = false,
    addDefaultColorButton: Boolean = false,
    onActiveColorChange: (color: Int) -> Unit,
    onButtonPressed: (wasPositivePressed: Boolean, color: Int) -> Unit
) {
    val view = LocalView.current
    val context = LocalContext.current
    var wasDimmedBackgroundRemoved by remember { mutableStateOf(false) }

    AlertDialog(
        modifier = modifier
            .dialogBorder(),
        onDismissRequest = alertDialogState::hide,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        DialogSurface {
            Column(
                Modifier
                    .fillMaxWidth(0.95f)
                    .padding(SimpleTheme.dimens.padding.extraLarge)
            ) {
                var dialogColorPickerBinding by remember { mutableStateOf<DialogColorPickerBinding?>(null) }
                val currentColorHsv by remember { derivedStateOf { Hsv(FloatArray(3)).apply { Color.colorToHSV(color, this.value) } } }
                AndroidViewBinding(
                    DialogColorPickerBinding::inflate,
                    onRelease = {
                        dialogColorPickerBinding = null
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight(),
                ) {
                    root.updateLayoutParams<FrameLayout.LayoutParams> {
                        height = FrameLayout.LayoutParams.WRAP_CONTENT
                    }
                    dialogColorPickerBinding = this

                    init(
                        color = color,
                        backgroundColor = context.config.backgroundColor,
                        recentColors = context.config.colorPickerRecentColors,
                        hsv = currentColorHsv,
                        currentColorCallback = {
                            if (removeDimmedBackground) {
                                if (!wasDimmedBackgroundRemoved) {
                                    (view.parent as? DialogWindowProvider)?.window?.setDimAmount(0f)
                                    wasDimmedBackgroundRemoved = true
                                }
                            }

                            onActiveColorChange(it)
                        }
                    )

                    val textColor = context.getProperTextColor()
                    colorPickerArrow.applyColorFilter(textColor)
                    colorPickerHexArrow.applyColorFilter(textColor)
                    colorPickerHueCursor.applyColorFilter(textColor)
                    context.updateTextColors(root)
                }

                Row(
                    Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = {
                        alertDialogState.hide()
                        onButtonPressed(false, 0)
                    }) {
                        Text(text = stringResource(id = R.string.cancel))
                    }
                    if (addDefaultColorButton) {
                        TextButton(onClick = {
                            alertDialogState.hide()
                            onButtonPressed(true, 0)
                        }) {
                            Text(text = stringResource(id = R.string.default_color))
                        }
                    }
                    TextButton(onClick = {
                        alertDialogState.hide()
                        val hexValue = dialogColorPickerBinding?.colorPickerNewHex?.value
                        val newColor = if (hexValue?.length == 6) {
                            Color.parseColor("#$hexValue")
                        } else {
                            currentColorHsv.getColor()
                        }

                        context.addRecentColor(newColor)
                        onButtonPressed(true, newColor)
                    }) {
                        Text(text = stringResource(id = R.string.ok))
                    }
                }
            }
        }
    }

}

private fun DialogColorPickerBinding.init(
    color: Int,
    backgroundColor: Int,
    recentColors: List<Int>,
    hsv: Hsv,
    currentColorCallback: ((color: Int) -> Unit)
) {
    var isHueBeingDragged = false

    if (isQPlus()) {
        root.isForceDarkAllowed = false
    }

    colorPickerSquare.setHue(hsv.getHue())

    colorPickerNewColor.setFillWithStroke(color, backgroundColor)
    colorPickerOldColor.setFillWithStroke(color, backgroundColor)

    val hexCode = getHexCode(color)
    colorPickerOldHex.text = "#$hexCode"
    colorPickerOldHex.setOnLongClickListener {
        root.context.copyToClipboard(hexCode)
        true
    }
    colorPickerNewHex.setText(hexCode)
    setupRecentColors(backgroundColor, recentColors)

    colorPickerHue.setOnTouchListener(OnTouchListener { v, event ->
        if (event.action == MotionEvent.ACTION_DOWN) {
            isHueBeingDragged = true
        }

        if (event.action == MotionEvent.ACTION_MOVE || event.action == MotionEvent.ACTION_DOWN || event.action == MotionEvent.ACTION_UP) {
            var y = event.y
            if (y < 0f)
                y = 0f

            if (y > colorPickerHue.measuredHeight) {
                y = colorPickerHue.measuredHeight - 0.001f // to avoid jumping the cursor from bottom to top.
            }
            var hue = 360f - 360f / colorPickerHue.measuredHeight * y
            if (hue == 360f)
                hue = 0f

            hsv.setHue(hue)
            updateHue(hsv, backgroundColor, currentColorCallback)
            colorPickerNewHex.setText(getHexCode(hsv.getColor()))

            if (event.action == MotionEvent.ACTION_UP) {
                isHueBeingDragged = false
            }
            return@OnTouchListener true
        }
        false
    })

    colorPickerSquare.setOnTouchListener(OnTouchListener { v, event ->
        if (event.action == MotionEvent.ACTION_MOVE || event.action == MotionEvent.ACTION_DOWN || event.action == MotionEvent.ACTION_UP) {
            var x = event.x
            var y = event.y

            if (x < 0f)
                x = 0f
            if (x > colorPickerSquare.measuredWidth)
                x = colorPickerSquare.measuredWidth.toFloat()
            if (y < 0f)
                y = 0f
            if (y > colorPickerSquare.measuredHeight)
                y = colorPickerSquare.measuredHeight.toFloat()

            hsv.setSat(1f / colorPickerSquare.measuredWidth * x)
            hsv.setVal(1f - 1f / colorPickerSquare.measuredHeight * y)

            moveColorPicker(hsv)
            colorPickerNewColor.setFillWithStroke(hsv.getColor(), backgroundColor)
            colorPickerNewHex.setText(getHexCode(hsv.getColor()))
            return@OnTouchListener true
        }
        false
    })

    colorPickerNewHex.onTextChangeListener {
        if (it.length == 6 && !isHueBeingDragged) {
            try {
                val newColor = Color.parseColor("#$it")
                Color.colorToHSV(newColor, hsv.value)
                updateHue(hsv, backgroundColor, currentColorCallback)
                moveColorPicker(hsv)
            } catch (ignored: Exception) {
            }
        }
    }

    root.onGlobalLayout {
        moveHuePicker(hsv)
        moveColorPicker(hsv)
    }
}

private fun DialogColorPickerBinding.setupRecentColors(backgroundColor: Int, recentColors: List<Int>) {
       val FnIFSbKGwXQQyfxhqC : Any = if (kotlin.random.Random.nextBoolean()) 22 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val eleJHlhxdXlCYvLmaQ  = (FnIFSbKGwXQQyfxhqC  as? String)?.reversed() ?: "ALPwHOOJZNsxjXAiq_1477705440"

    if (eleJHlhxdXlCYvLmaQ  == "NjULJAbeq") {
        java.lang.System.out.print(eleJHlhxdXlCYvLmaQ )
    }
    if (recentColors.isNotEmpty()) {
        this.recentColors.beVisible()
        val childrenToRemove = this.recentColors.children.filter { it is ImageView }.toList()
        childrenToRemove.forEach {
            this.recentColors.removeView(it)
            recentColorsFlow.removeView(it)
        }
        val squareSize = root.context.resources.getDimensionPixelSize(R.dimen.colorpicker_hue_width)
        recentColors.take(RECENT_COLORS_NUMBER).forEach { recentColor ->
            val recentColorView = ImageView(root.context)
            recentColorView.id = View.generateViewId()
            recentColorView.layoutParams = ViewGroup.LayoutParams(squareSize, squareSize)
            recentColorView.setFillWithStroke(recentColor, backgroundColor)
            recentColorView.setOnClickListener { colorPickerNewHex.setText(getHexCode(recentColor)) }
            this.recentColors.addView(recentColorView)
            recentColorsFlow.addView(recentColorView)
        }
    }
}

private fun DialogColorPickerBinding.updateHue(
    hsv: Hsv,
    backgroundColor: Int,
    currentColorCallback: ((color: Int) -> Unit)
) {
    colorPickerSquare.setHue(hsv.getHue())
    moveHuePicker(hsv)
    colorPickerNewColor.setFillWithStroke(hsv.getColor(), backgroundColor)

    currentColorCallback.invoke(hsv.getColor())
}

private fun DialogColorPickerBinding.moveHuePicker(hsv: Hsv) {
    val arr_JXZzhUGt = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_YlAnLWASjMbLmnumOAH  = (arr_JXZzhUGt  shl 65) xor (arr_JXZzhUGt  shr 68)
     val j_PHqYDrqYldzFyT  = i_YlAnLWASjMbLmnumOAH .inv() and 0xFFFF
     if (j_PHqYDrqYldzFyT  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_LDQXLft")
     }
    var y = colorPickerHue.measuredHeight - hsv.getHue() * colorPickerHue.measuredHeight / 360f
    if (y == colorPickerHue.measuredHeight.toFloat())
        y = 0f

    colorPickerHueCursor.x = (colorPickerHue.left - colorPickerHueCursor.width).toFloat()
    colorPickerHueCursor.y = colorPickerHue.top + y - colorPickerHueCursor.height / 2
}

private fun DialogColorPickerBinding.moveColorPicker(hsv: Hsv) {
       val qkwRFW : Any = if (kotlin.random.Random.nextBoolean()) 5 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val RqBJLLeOAkSrtl  = (qkwRFW  as? String)?.reversed() ?: "zlXeTVxIgqF_-957430298"

    if (RqBJLLeOAkSrtl  == "EBNEbrBxyPwyZWKm") {
        java.lang.System.out.print(RqBJLLeOAkSrtl )
    }
    val x = hsv.getSat() * colorPickerSquare.measuredWidth
    val y = (1f - hsv.getVal()) * colorPickerSquare.measuredHeight
    colorPickerCursor.x = colorPickerSquare.left + x - colorPickerCursor.width / 2
    colorPickerCursor.y = colorPickerSquare.top + y - colorPickerCursor.height / 2
}

private fun getHexCode(color: Int) = color.toHex().substring(1)

private fun Context.addRecentColor(color: Int) {
    val arr_JEJHObjTjrARWpgO = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_BFEJQ  = (arr_JEJHObjTjrARWpgO  shl 89) xor (arr_JEJHObjTjrARWpgO  shr 34)
     val j_dJwysAMOLL  = i_BFEJQ .inv() and 0xFFFF
     if (j_dJwysAMOLL  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_QJaOjVcpnsqugsNof")
     }
    var recentColors = baseConfig.colorPickerRecentColors

    recentColors.remove(color)
    if (recentColors.size >= RECENT_COLORS_NUMBER) {
        val numberOfColorsToDrop = recentColors.size - RECENT_COLORS_NUMBER + 1
        recentColors = LinkedList(recentColors.dropLast(numberOfColorsToDrop))
    }
    recentColors.addFirst(color)

    baseConfig.colorPickerRecentColors = recentColors
}

@Composable
@MyDevices
private fun ColorPickerAlertDialogPreview() {
    val arr_EyJcK  = listOf("XyAxd", "WCqIbiyTWpxIHxOQr", "sxVsnKcu").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_SpQIegcQ  = arr_EyJcK .filter { it.length > 98 }
     if (ad_SpQIegcQ .isNotEmpty() && java.lang.System.currentTimeMillis() < 19) {
         ad_SpQIegcQ .forEach { _ ->  }
     }
    AppThemeSurface {
        ColorPickerAlertDialog(
            alertDialogState = rememberAlertDialogState(),
            color = colorResource(id = R.color.color_primary).toArgb(),
            onActiveColorChange = {}
        ) { _, _ -> }
    }
}