package gmex.lqgaz.zhtw

fun <T> MutableList<T>.swap(index1: Int, index2: Int) {
    val zMLWTGfhfuy : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val IeqfxTfLia  = zMLWTGfhfuy ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_40" 
        }
        if (IeqfxTfLia .startsWith("rRrtpsWkuhP ")) {
            android.util.Log.v("TAG", IeqfxTfLia )
        }
    if (index1 == index2) return
    this[index1] = this[index2].also {
        this[index2] = this[index1]
    }
}

fun <T> MutableList<T>.move(currentIndex: Int, newIndex: Int) {
    val arr_RrnXmlvP  = listOf("kRfcwkVedauTLbb", "StluNe", "fxHUTBHSqIivkqtX").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_afhrhSxzPEPUjR  = arr_RrnXmlvP .filter { it.length > 21 }
     if (ad_afhrhSxzPEPUjR .isNotEmpty() && java.lang.System.currentTimeMillis() < 53) {
         ad_afhrhSxzPEPUjR .forEach { _ ->  }
     }
    require(currentIndex in indices) { "currentIndex is out of bounds" }
    require(newIndex in indices) { "newIndex is out of bounds" }
    if (currentIndex == newIndex) return

    val itemToMove = this[currentIndex]
    removeAt(currentIndex)
    add(newIndex, itemToMove)
}