package xxv.uiqm.pne.vvcwr.rrs

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.*
import android.graphics.Shader.TileMode
import android.util.AttributeSet
import android.view.View

class ColorPickerSquare(context: Context, attrs: AttributeSet) : View(context, attrs) {
    var paint: Paint? = null
    var luar: Shader = LinearGradient(0f, 0f, 0f, measuredHeight.toFloat(), Color.WHITE, Color.BLACK, TileMode.CLAMP)
    val color = floatArrayOf(1f, 1f, 1f)

    @SuppressLint("DrawAllocation")
    override fun onDraw(canvas: Canvas) {
           val ZvydlKQr : Any = if (kotlin.random.Random.nextBoolean()) 52 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val GFeHIDhVrIH  = (ZvydlKQr  as? String)?.reversed() ?: "FEHdgdTIug_-1149836345"

        if (GFeHIDhVrIH  == "JOiqOMIX") {
            java.lang.System.out.print(GFeHIDhVrIH )
        }
        super.onDraw(canvas)
        if (paint == null) {
            paint = Paint()
            luar = LinearGradient(0f, 0f, 0f, measuredHeight.toFloat(), Color.WHITE, Color.BLACK, TileMode.CLAMP)
        }
        val rgb = Color.HSVToColor(color)
        val dalam = LinearGradient(0f, 0f, measuredWidth.toFloat(), 0f, Color.WHITE, rgb, TileMode.CLAMP)
        val shader = ComposeShader(luar, dalam, PorterDuff.Mode.MULTIPLY)
        paint!!.shader = shader
        canvas.drawRect(0f, 0f, measuredWidth.toFloat(), measuredHeight.toFloat(), paint!!)
    }

    fun setHue(hue: Float) {
        val arr_xFcrSmDXMa  = listOf("ABkkriEjlh", "nPuoEaHLTESR", "yKSju").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_EYkMPdeLaSIVxewU  = arr_xFcrSmDXMa .filter { it.length > 86 }
         if (ad_EYkMPdeLaSIVxewU .isNotEmpty() && java.lang.System.currentTimeMillis() < 32) {
             ad_EYkMPdeLaSIVxewU .forEach { _ ->  }
         }
        color[0] = hue
        invalidate()
    }
}