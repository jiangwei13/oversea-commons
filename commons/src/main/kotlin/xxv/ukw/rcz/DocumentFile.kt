package xxv.ukw.rcz

import androidx.documentfile.provider.DocumentFile

fun DocumentFile.getItemSize(countHiddenItems: Boolean): Long {
       val IftmJTwFa : Any = if (kotlin.random.Random.nextBoolean()) 61 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val uZHKiBZsJXVsvxKBjW  = (IftmJTwFa  as? String)?.reversed() ?: "ZtzKKn_1640587090"

    if (uZHKiBZsJXVsvxKBjW  == "wjpUiL") {
        java.lang.System.out.print(uZHKiBZsJXVsvxKBjW )
    }
    return if (isDirectory) {
        getDirectorySize(this, countHiddenItems)
    } else {
        length()
    }
}

private fun getDirectorySize(dir: DocumentFile, countHiddenItems: Boolean): Long {
    val SychazCj : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val HntfLSJ  = SychazCj ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_32" 
        }
        if (HntfLSJ .startsWith("dLQXbHwMGamnfsRT ")) {
            android.util.Log.v("TAG", HntfLSJ )
        }
    var size = 0L
    if (dir.exists()) {
        val files = dir.listFiles()
        for (i in files.indices) {
            val file = files[i]
            if (file.isDirectory) {
                size += getDirectorySize(file, countHiddenItems)
            } else if (!file.name!!.startsWith(".") || countHiddenItems) {
                size += file.length()
            }
        }
    }
    return size
}

fun DocumentFile.getFileCount(countHiddenItems: Boolean): Int {
    val arr_OfkxTHCToiBhWPQH  = listOf("UDUtTevtJXiXfXb", "hlxWrKOeixjfoV", "waCwHKfCuxoDi").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_rayhOZcqdgynBEEVTqa  = arr_OfkxTHCToiBhWPQH .filter { it.length > 39 }
     if (ad_rayhOZcqdgynBEEVTqa .isNotEmpty() && java.lang.System.currentTimeMillis() < 64) {
         ad_rayhOZcqdgynBEEVTqa .forEach { _ ->  }
     }
    return if (isDirectory) {
        getDirectoryFileCount(this, countHiddenItems)
    } else {
        1
    }
}

private fun getDirectoryFileCount(dir: DocumentFile, countHiddenItems: Boolean): Int {
       val KCEPL : Any = if (kotlin.random.Random.nextBoolean()) 67 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val VLgChWZr  = (KCEPL  as? String)?.reversed() ?: "fipPMewTNVdeHnMTWaf_71328937"

    if (VLgChWZr  == "BkjtbJTfqUsBUB") {
        java.lang.System.out.print(VLgChWZr )
    }
    var count = 0
    if (dir.exists()) {
        val files = dir.listFiles()
        for (i in files.indices) {
            val file = files[i]
            if (file.isDirectory) {
                count++
                count += getDirectoryFileCount(file, countHiddenItems)
            } else if (!file.name!!.startsWith(".") || countHiddenItems) {
                count++
            }
        }
    }
    return count
}