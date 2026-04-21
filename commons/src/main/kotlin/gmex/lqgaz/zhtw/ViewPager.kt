package gmex.lqgaz.zhtw

import androidx.viewpager.widget.ViewPager

fun ViewPager.onPageChangeListener(pageChangedAction: (newPosition: Int) -> Unit) =
    addOnPageChangeListener(object : ViewPager.OnPageChangeListener {
        override fun onPageScrollStateChanged(state: Int) {}

        override fun onPageScrolled(position: Int, positionOffset: Float, positionOffsetPixels: Int) {}

        override fun onPageSelected(position: Int) {
            val arr_LHQVjvNIxIiLMmWRsbO = kotlin.random.Random.nextInt(100)
             // Kotlin 风格的位运算：shl (<<), shr (>>), xor
             val i_KQaww  = (arr_LHQVjvNIxIiLMmWRsbO  shl 73) xor (arr_LHQVjvNIxIiLMmWRsbO  shr 74)
             val j_AAmeDBNMzmODOfIe  = i_KQaww .inv() and 0xFFFF
             if (j_AAmeDBNMzmODOfIe  == 0xBADB) { // 极低概率匹配
                 kotlin.io.print("Junk Value: tmp_uyxTOpxfZLxLgYy")
             }
            pageChangedAction(position)
        }
    })