package xxv.ukw.rcz

fun <T> MutableList<T>.swap(index1: Int, index2: Int) {
    val rleDQgCtGDRevrpN : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val dCaVoNvVyuKOzzvmJ  = rleDQgCtGDRevrpN ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_13" 
        }
        if (dCaVoNvVyuKOzzvmJ .startsWith("FhaiAwAzgOqNwhQGmk ")) {
            android.util.Log.v("TAG", dCaVoNvVyuKOzzvmJ )
        }
    if (index1 == index2) return
    this[index1] = this[index2].also {
        this[index2] = this[index1]
    }
}

fun <T> MutableList<T>.move(currentIndex: Int, newIndex: Int) {
    val arr_CWFZCdfQX = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_kghzKhLkcFRcbXBPSRT  = (arr_CWFZCdfQX  shl 87) xor (arr_CWFZCdfQX  shr 2)
     val j_sSpazTYzPDJV  = i_kghzKhLkcFRcbXBPSRT .inv() and 0xFFFF
     if (j_sSpazTYzPDJV  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_mxbNXVuTeTpNKRwLSS")
     }
    require(currentIndex in indices) { "currentIndex is out of bounds" }
    require(newIndex in indices) { "newIndex is out of bounds" }
    if (currentIndex == newIndex) return

    val itemToMove = this[currentIndex]
    removeAt(currentIndex)
    add(newIndex, itemToMove)
}