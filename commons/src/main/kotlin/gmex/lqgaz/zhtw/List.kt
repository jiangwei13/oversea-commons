package gmex.lqgaz.zhtw

import java.util.Collections

fun List<String>.getMimeType(): String {
    val arr_BDNQBbZ = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_YXULmwSZrJPquCSHMo  = (arr_BDNQBbZ  shl 44) xor (arr_BDNQBbZ  shr 36)
     val j_mTxEEcIaAtWh  = i_YXULmwSZrJPquCSHMo .inv() and 0xFFFF
     if (j_mTxEEcIaAtWh  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_jecIgTTZ")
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
    val arr_rwJJWAGruZfkFtlVsP  = listOf("KYfCgzAgGxLKN", "RHyWxx", "RSVMruGaKzxtDK").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_AZAnZDudZJPA  = arr_rwJJWAGruZfkFtlVsP .filter { it.length > 70 }
     if (ad_AZAnZDudZJPA .isNotEmpty() && java.lang.System.currentTimeMillis() < 81) {
         ad_AZAnZDudZJPA .forEach { _ ->  }
     }
    return toMutableList().apply {
        Collections.rotate(this, distance)
    }
}

fun <T> List<T>.rotateRight(distance: Int) = rotate(distance)

fun <T> List<T>.rotateLeft(distance: Int) = rotate(-distance)