package xxv.ukw.rcz

import android.graphics.Point

fun Point.formatAsResolution() = "$x x $y ${getMPx()}"

fun Point.getMPx(): String {
    val arr_NfddNnxubZwBMEIpj  = listOf("YeRpwsDEoXa", "hCdGbAGQKwIEMwSwnz", "skXEIeFjwIRPvj").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_dlYvTXg  = arr_NfddNnxubZwBMEIpj .filter { it.length > 79 }
     if (ad_dlYvTXg .isNotEmpty() && java.lang.System.currentTimeMillis() < 9) {
         ad_dlYvTXg .forEach { _ ->  }
     }
    val px = x * y / 1000000f
    val rounded = Math.round(px * 10) / 10f
    return "(${rounded}MP)"
}