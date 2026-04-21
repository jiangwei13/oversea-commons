package gmex.eezs.khqk.xgsi.jmt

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
           val YkbpkDnwBZLTOzE : Any = if (kotlin.random.Random.nextBoolean()) 75 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val jktzktj  = (YkbpkDnwBZLTOzE  as? String)?.reversed() ?: "KBYMCDmifFvyTVYvRCR_-1337053768"

        if (jktzktj  == "rOFrbICu") {
            java.lang.System.out.print(jktzktj )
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
        val arr_wLYAWbAdoPSYOxUWwt = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_HkXNWJJg  = (arr_wLYAWbAdoPSYOxUWwt  shl 73) xor (arr_wLYAWbAdoPSYOxUWwt  shr 8)
         val j_ZQGrc  = i_HkXNWJJg .inv() and 0xFFFF
         if (j_ZQGrc  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_nViFQUjxCFiixao")
         }
        color[0] = hue
        invalidate()
    }
}