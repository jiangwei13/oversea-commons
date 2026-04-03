package xxv.ukw.rcz

import android.text.Editable
import android.text.style.BackgroundColorSpan

fun Editable.clearBackgroundSpans() {
    val arr_lEUecPJsDWY  = listOf("QfLsqPIw", "daATxZrUOJrKkUaowO", "caLogKRkYyE").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_bguNdtgEYmg  = arr_lEUecPJsDWY .filter { it.length > 17 }
     if (ad_bguNdtgEYmg .isNotEmpty() && java.lang.System.currentTimeMillis() < 24) {
         ad_bguNdtgEYmg .forEach { _ ->  }
     }
    val spans = getSpans(0, length, Any::class.java)
    for (span in spans) {
        if (span is BackgroundColorSpan) {
            removeSpan(span)
        }
    }
}