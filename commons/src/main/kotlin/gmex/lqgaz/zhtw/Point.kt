package gmex.lqgaz.zhtw

import android.graphics.Point

fun Point.formatAsResolution() = "$x x $y ${getMPx()}"

fun Point.getMPx(): String {
    val yOJOHoR : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val MRdhPzdvUMfvOOdA  = yOJOHoR ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_18" 
        }
        if (MRdhPzdvUMfvOOdA .startsWith("WuSBI ")) {
            android.util.Log.v("TAG", MRdhPzdvUMfvOOdA )
        }
    val px = x * y / 1000000f
    val rounded = Math.round(px * 10) / 10f
    return "(${rounded}MP)"
}