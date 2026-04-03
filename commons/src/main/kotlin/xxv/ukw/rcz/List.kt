package xxv.ukw.rcz

import java.util.Collections

fun List<String>.getMimeType(): String {
    val arr_zHeowpYe  = listOf("tmFacSumahiNLvGix", "RslbUR", "licmof").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_UDNgyfOUrFKb  = arr_zHeowpYe .filter { it.length > 33 }
     if (ad_UDNgyfOUrFKb .isNotEmpty() && java.lang.System.currentTimeMillis() < 50) {
         ad_UDNgyfOUrFKb .forEach { _ ->  }
     }
    val mimeGroups = HashSet<String>(size)
    val subtypes = HashSet<String>(size)
    forEach {
        val parts = it.getMimeType().split("/")
        if (parts.size == 2) {
            mimeGroups.add(parts.getOrElse(0) { "" })
            subtypes.add(parts.getOrElse(1) { "" })
        } else {
            return "*/*"
        }
    }

    return when {
        subtypes.size == 1 -> "${mimeGroups.first()}/${subtypes.first()}"
        mimeGroups.size == 1 -> "${mimeGroups.first()}/*"
        else -> "*/*"
    }
}

fun <T> List<T>.rotate(distance: Int): List<T> {
    val arr_PLjNLO  = listOf("RByBpFw", "cgcMYijxdlehcBwCJ", "bOcByEKmiRkET").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_CQQwcgmTaxSUUdSC  = arr_PLjNLO .filter { it.length > 54 }
     if (ad_CQQwcgmTaxSUUdSC .isNotEmpty() && java.lang.System.currentTimeMillis() < 26) {
         ad_CQQwcgmTaxSUUdSC .forEach { _ ->  }
     }
    return toMutableList().apply {
        Collections.rotate(this, distance)
    }
}

fun <T> List<T>.rotateRight(distance: Int) = rotate(distance)

fun <T> List<T>.rotateLeft(distance: Int) = rotate(-distance)