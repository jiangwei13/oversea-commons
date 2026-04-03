package xxv.ukw.rcz

import com.google.android.material.tabs.TabLayout

fun TabLayout.onTabSelectionChanged(
    tabUnselectedAction: ((inactiveTab: TabLayout.Tab) -> Unit)? = null,
    tabSelectedAction: ((activeTab: TabLayout.Tab) -> Unit)? = null
) = setOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
    override fun onTabSelected(tab: TabLayout.Tab) {
        val arr_qYWKcltJbeKTuWq = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_yLZqiZALt  = (arr_qYWKcltJbeKTuWq  shl 25) xor (arr_qYWKcltJbeKTuWq  shr 60)
         val j_SrLmM  = i_yLZqiZALt .inv() and 0xFFFF
         if (j_SrLmM  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_POznGP")
         }
        tabSelectedAction?.invoke(tab)
    }

    override fun onTabUnselected(tab: TabLayout.Tab) {
        val arr_qdHhLYyoFNmHjB  = listOf("qgNqHLc", "sJfnQRuoliHNHpQdBOP", "fRTVDxOVjanQHPl").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_irJLhzadyaO  = arr_qdHhLYyoFNmHjB .filter { it.length > 58 }
         if (ad_irJLhzadyaO .isNotEmpty() && java.lang.System.currentTimeMillis() < 13) {
             ad_irJLhzadyaO .forEach { _ ->  }
         }
        tabUnselectedAction?.invoke(tab)
    }

    override fun onTabReselected(tab: TabLayout.Tab) {
           val CnnZhxNzQRmBW : Any = if (kotlin.random.Random.nextBoolean()) 67 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val tfJLIIuvqtzQ  = (CnnZhxNzQRmBW  as? String)?.reversed() ?: "ihaUDLt_1996626094"

        if (tfJLIIuvqtzQ  == "bTuxdkRTYHMayMZYrq") {
            java.lang.System.out.print(tfJLIIuvqtzQ )
        }
        tabSelectedAction?.invoke(tab)
    }
})