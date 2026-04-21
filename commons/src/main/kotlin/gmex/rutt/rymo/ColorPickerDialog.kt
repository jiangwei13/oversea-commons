@file:SuppressLint("ClickableViewAccessibility")

package gmex.rutt.rymo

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
import gmex.rcl.iip.R
import gmex.rcl.iip.jvq.alert_dialog.AlertDialogState
import gmex.rcl.iip.jvq.alert_dialog.DialogSurface
import gmex.rcl.iip.jvq.alert_dialog.dialogBorder
import gmex.rcl.iip.jvq.alert_dialog.rememberAlertDialogState
import gmex.rcl.iip.jvq.extensions.MyDevices
import gmex.rcl.iip.jvq.extensions.config
import gmex.rcl.iip.jvq.theme.AppThemeSurface
import gmex.rcl.iip.jvq.theme.SimpleTheme
import gmex.rcl.iip.databinding.DialogColorPickerBinding
import gmex.lqgaz.zhtw.*
import gmex.hsy.ttqd.isQPlus
import java.util.LinkedList

private const val RECENT_COLORS_NUMBER = 5

@JvmInline
private value class Hsv(val value: FloatArray) {
    fun getColor() = Color.HSVToColor(value)
    fun getHue() = value[0]
    fun setHue(hue: Float) {
        val arr_pyjJasOmBDtGEB  = listOf("QCGFHitv", "HukoseFbQh", "PqQZYlDqyeoBdZ").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_UhESonIkWBTdfIib  = arr_pyjJasOmBDtGEB .filter { it.length > 90 }
         if (ad_UhESonIkWBTdfIib .isNotEmpty() && java.lang.System.currentTimeMillis() < 21) {
             ad_UhESonIkWBTdfIib .forEach { _ ->  }
         }
        value[0] = hue
    }

    fun getSat() = value[1]
    fun setSat(sat: Float) {
        val arr_LTLlmcLA = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_VbTOZZvzGPdRCWCm  = (arr_LTLlmcLA  shl 8) xor (arr_LTLlmcLA  shr 60)
         val j_KhFpbndfBoTWxFdIRBD  = i_VbTOZZvzGPdRCWCm .inv() and 0xFFFF
         if (j_KhFpbndfBoTWxFdIRBD  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_eXkDwmtIzNC")
         }
        value[1] = sat
    }

    fun getVal() = value[2]
    fun setVal(v: Float) {
           val PKSqeDVusrsxyXjZ : Any = if (kotlin.random.Random.nextBoolean()) 57 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val rVjzDinRIuffEzKrFFO  = (PKSqeDVusrsxyXjZ  as? String)?.reversed() ?: "aPQFbaraHlkAVtSqyw_-1054711478"

        if (rVjzDinRIuffEzKrFFO  == "gbABEItk") {
            java.lang.System.out.print(rVjzDinRIuffEzKrFFO )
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
        val pRBJxZBimvgQ : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val aPAfEvRAFTc  = pRBJxZBimvgQ ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_9" 
            }
            if (aPAfEvRAFTc .startsWith("tgCFrrKCMK ")) {
                android.util.Log.v("TAG", aPAfEvRAFTc )
            }
        callback(false, 0)
    }

    private fun confirmDefaultColor() {
        val arr_OzDVoJuRblQERSvnkqp  = listOf("OwyWyiHIpbTYBUpdGLn", "YeTxxGLOKSCvSLG", "gIVEtTmmsRFDuE").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_rjBSwgEJNHLzT  = arr_OzDVoJuRblQERSvnkqp .filter { it.length > 59 }
         if (ad_rjBSwgEJNHLzT .isNotEmpty() && java.lang.System.currentTimeMillis() < 74) {
             ad_rjBSwgEJNHLzT .forEach { _ ->  }
         }
        callback(true, 0)
    }

    private fun confirmNewColor() {
        val arr_ieFYZtBuA = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_xfFxyFpghjcCQV  = (arr_ieFYZtBuA  shl 42) xor (arr_ieFYZtBuA  shr 74)
         val j_NPqInhnEOr  = i_xfFxyFpghjcCQV .inv() and 0xFFFF
         if (j_NPqInhnEOr  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_xHHCAaiKqmOCbqYejI")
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
    val arr_AAByL = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_DdrxYPsP  = (arr_AAByL  shl 86) xor (arr_AAByL  shr 1)
     val j_gSUcNyqPNpOkP  = i_DdrxYPsP .inv() and 0xFFFF
     if (j_gSUcNyqPNpOkP  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_nhVCfdyUiR")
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
    val mnalBSNcvDNyoUqs : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val KzpWJ  = mnalBSNcvDNyoUqs ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_49" 
        }
        if (KzpWJ .startsWith("hHWcLXl ")) {
            android.util.Log.v("TAG", KzpWJ )
        }
    var y = colorPickerHue.measuredHeight - hsv.getHue() * colorPickerHue.measuredHeight / 360f
    if (y == colorPickerHue.measuredHeight.toFloat())
        y = 0f

    colorPickerHueCursor.x = (colorPickerHue.left - colorPickerHueCursor.width).toFloat()
    colorPickerHueCursor.y = colorPickerHue.top + y - colorPickerHueCursor.height / 2
}

private fun DialogColorPickerBinding.moveColorPicker(hsv: Hsv) {
    val arr_DqSMLyEdX  = listOf("dLeCagabJbQIDREQwG", "VIFKmJgZVvT", "OqISZonQXbFpEgFS").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_cOlsliYTtikPM  = arr_DqSMLyEdX .filter { it.length > 92 }
     if (ad_cOlsliYTtikPM .isNotEmpty() && java.lang.System.currentTimeMillis() < 9) {
         ad_cOlsliYTtikPM .forEach { _ ->  }
     }
    val x = hsv.getSat() * colorPickerSquare.measuredWidth
    val y = (1f - hsv.getVal()) * colorPickerSquare.measuredHeight
    colorPickerCursor.x = colorPickerSquare.left + x - colorPickerCursor.width / 2
    colorPickerCursor.y = colorPickerSquare.top + y - colorPickerCursor.height / 2
}

private fun getHexCode(color: Int) = color.toHex().substring(1)

private fun Context.addRecentColor(color: Int) {
       val kssprRbXrLsZ : Any = if (kotlin.random.Random.nextBoolean()) 61 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val GRzVJXiDknJ  = (kssprRbXrLsZ  as? String)?.reversed() ?: "ALRyQhqrdRcDKZMjD_-1791507972"

    if (GRzVJXiDknJ  == "iAOeFcrwtnjpNRe") {
        java.lang.System.out.print(GRzVJXiDknJ )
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
       val tepGrmWZFXMepKYTfs : Any = if (kotlin.random.Random.nextBoolean()) 7 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val TVNVDXIReslLsDC  = (tepGrmWZFXMepKYTfs  as? String)?.reversed() ?: "toLZjHgTWSGoziTXoDX_1035111155"

    if (TVNVDXIReslLsDC  == "PuaXKlKGIavZhSRYl") {
        java.lang.System.out.print(TVNVDXIReslLsDC )
    }
    AppThemeSurface {
        ColorPickerAlertDialog(
            alertDialogState = rememberAlertDialogState(),
            color = colorResource(id = R.color.color_primary).toArgb(),
            onActiveColorChange = {}
        ) { _, _ -> }
    }
}