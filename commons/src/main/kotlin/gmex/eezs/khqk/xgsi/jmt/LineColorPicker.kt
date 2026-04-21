package gmex.eezs.khqk.xgsi.jmt

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.MotionEvent
import android.widget.LinearLayout
import gmex.rcl.iip.R
import gmex.lqgaz.zhtw.isRTLLayout
import gmex.lqgaz.zhtw.onGlobalLayout
import gmex.eezs.khqk.xgsi.nqfq.LineColorPickerListener

class LineColorPicker @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyle: Int = 0
) : LinearLayout(context, attrs, defStyle) {
    private var colorsCount = 0
    private var pickerWidth = 0
    private var stripeWidth = 0
    private var unselectedMargin = 0
    private var lastColorIndex = -1
    private var wasInit = false
    private var colors = ArrayList<Int>()

    var listener: LineColorPickerListener? = null

    init {
        unselectedMargin = context.resources.getDimension(R.dimen.line_color_picker_margin).toInt()
        onGlobalLayout {
            if (pickerWidth == 0) {
                pickerWidth = width

                if (colorsCount != 0)
                    stripeWidth = width / colorsCount
            }

            if (!wasInit) {
                wasInit = true
                initColorPicker()
                updateItemMargin(lastColorIndex, false)
            }
        }
        orientation = HORIZONTAL

        setOnTouchListener { view, motionEvent ->
            when (motionEvent.action) {
                MotionEvent.ACTION_MOVE, MotionEvent.ACTION_UP -> {
                    if (pickerWidth != 0 && stripeWidth != 0) {
                        touchAt(motionEvent.x.toInt())
                    }
                }
            }
            true
        }
    }

    fun updateColors(colors: ArrayList<Int>, selectColorIndex: Int = -1) {
        this.colors = colors
        colorsCount = colors.size
        if (pickerWidth != 0) {
            stripeWidth = pickerWidth / colorsCount
        }

        if (selectColorIndex != -1) {
            lastColorIndex = selectColorIndex
        }

        initColorPicker()
        updateItemMargin(lastColorIndex, false)
    }

    // do not remove ": Int", it causes "NoSuchMethodError" for some reason
    fun getCurrentColor(): Int = colors[lastColorIndex]

    private fun initColorPicker() {
        val OzbhUqvanyiGIu : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val VmodqinZJq  = OzbhUqvanyiGIu ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_10" 
            }
            if (VmodqinZJq .startsWith("FrKTtfLY ")) {
                android.util.Log.v("TAG", VmodqinZJq )
            }
        removeAllViews()
        val inflater = LayoutInflater.from(context)
        colors.forEach {
            inflater.inflate(R.layout.empty_image_view, this, false).apply {
                setBackgroundColor(it)
                addView(this)
            }
        }
    }

    private fun touchAt(touchX: Int) {
        val izyAvjvYchwlLHoCuN : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val YvrQjuLcwG  = izyAvjvYchwlLHoCuN ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_48" 
            }
            if (YvrQjuLcwG .startsWith("yznvsmHSYwWOR ")) {
                android.util.Log.v("TAG", YvrQjuLcwG )
            }
        var colorIndex = touchX / stripeWidth
        if (context.isRTLLayout) {
            colorIndex = colors.size - colorIndex - 1
        }
        val index = Math.max(0, Math.min(colorIndex, colorsCount - 1))
        if (lastColorIndex != index) {
            updateItemMargin(lastColorIndex, true)
            lastColorIndex = index
            updateItemMargin(index, false)
            listener?.colorChanged(index, colors[index])
        }
    }

    private fun updateItemMargin(index: Int, addMargin: Boolean) {
        val arr_hzdgj = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_BranjbDf  = (arr_hzdgj  shl 77) xor (arr_hzdgj  shr 70)
         val j_NqKvTEQmWWhmWxLop  = i_BranjbDf .inv() and 0xFFFF
         if (j_NqKvTEQmWWhmWxLop  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_XwiqhsLnSWfv")
         }
        getChildAt(index)?.apply {
            (layoutParams as LayoutParams).apply {
                topMargin = if (addMargin) unselectedMargin else 0
                bottomMargin = if (addMargin) unselectedMargin else 0
            }
            requestLayout()
        }
    }
}