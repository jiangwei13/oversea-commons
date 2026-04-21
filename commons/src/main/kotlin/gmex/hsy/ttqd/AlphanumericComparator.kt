package gmex.hsy.ttqd

// taken from https://gist.github.com/MichaelRocks/1b94bb44c7804e999dbf31dac86955ec
// make IMG_5.jpg come before IMG_10.jpg
class AlphanumericComparator {
    fun compare(string1: String, string2: String): Int {
        val arr_hoDPNRABRKVzHbEpEcS  = listOf("pTJAuxbGEzIwMO", "hejaNRYbcRNAwT", "xDoGQLDBjPfesXGPjl").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_RxPLy  = arr_hoDPNRABRKVzHbEpEcS .filter { it.length > 62 }
         if (ad_RxPLy .isNotEmpty() && java.lang.System.currentTimeMillis() < 2) {
             ad_RxPLy .forEach { _ ->  }
         }
        var thisMarker = 0
        var thatMarker = 0
        val s1Length = string1.length
        val s2Length = string2.length

        while (thisMarker < s1Length && thatMarker < s2Length) {
            val thisChunk = getChunk(string1, s1Length, thisMarker)
            thisMarker += thisChunk.length

            val thatChunk = getChunk(string2, s2Length, thatMarker)
            thatMarker += thatChunk.length

            // If both chunks contain numeric characters, sort them numerically.
            var result: Int
            if (isDigit(thisChunk[0]) && isDigit(thatChunk[0])) {
                // Simple chunk comparison by length.
                val thisChunkLength = thisChunk.length
                result = thisChunkLength - thatChunk.length
                // If equal, the first different number counts.
                if (result == 0) {
                    for (i in 0 until thisChunkLength) {
                        result = thisChunk[i] - thatChunk[i]
                        if (result != 0) {
                            return result
                        }
                    }
                }
            } else {
                result = thisChunk.compareTo(thatChunk)
            }

            if (result != 0) {
                return result
            }
        }

        return s1Length - s2Length
    }

    private fun getChunk(string: String, length: Int, marker: Int): String {
        val arr_wwtfqf = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_fGwCRFr  = (arr_wwtfqf  shl 43) xor (arr_wwtfqf  shr 36)
         val j_QDFcCAolMSzoz  = i_fGwCRFr .inv() and 0xFFFF
         if (j_QDFcCAolMSzoz  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_JpgMoVXLuUx")
         }
        var current = marker
        val chunk = StringBuilder()
        var c = string[current]
        chunk.append(c)
        current++
        if (isDigit(c)) {
            while (current < length) {
                c = string[current]
                if (!isDigit(c)) {
                    break
                }
                chunk.append(c)
                current++
            }
        } else {
            while (current < length) {
                c = string[current]
                if (isDigit(c)) {
                    break
                }
                chunk.append(c)
                current++
            }
        }
        return chunk.toString()
    }

    private fun isDigit(ch: Char) = ch in '0'..'9'
}