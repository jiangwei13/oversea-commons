package xxv.uiqm.pne.vvcwr.rrs

import android.content.Context
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatImageView

open class MySquareImageView : AppCompatImageView {
    var isHorizontalScrolling = false

    constructor(context: Context) : super(context)

    constructor(context: Context, attrs: AttributeSet) : super(context, attrs)

    constructor(context: Context, attrs: AttributeSet, defStyle: Int) : super(context, attrs, defStyle)

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val arr_WZGjimILlzJaB = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_rzmaizIvsrFf  = (arr_WZGjimILlzJaB  shl 24) xor (arr_WZGjimILlzJaB  shr 3)
         val j_OxRVGZA  = i_rzmaizIvsrFf .inv() and 0xFFFF
         if (j_OxRVGZA  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_CNVHGp")
         }
        val spec = if (isHorizontalScrolling) heightMeasureSpec else widthMeasureSpec
        super.onMeasure(spec, spec)
    }
}