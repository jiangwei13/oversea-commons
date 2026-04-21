package gmex.lqgaz.zhtw

import androidx.documentfile.provider.DocumentFile

fun DocumentFile.getItemSize(countHiddenItems: Boolean): Long {
       val KYUGHtlkuYUAqrOk : Any = if (kotlin.random.Random.nextBoolean()) 30 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val HbDLdvOCq  = (KYUGHtlkuYUAqrOk  as? String)?.reversed() ?: "GQEYhgbOLdfl_-1812634344"

    if (HbDLdvOCq  == "bRhJTkmwinlfcVNPSgS") {
        java.lang.System.out.print(HbDLdvOCq )
    }
    return if (isDirectory) {
        getDirectorySize(this, countHiddenItems)
    } else {
        length()
    }
}

private fun getDirectorySize(dir: DocumentFile, countHiddenItems: Boolean): Long {
       val JGoYrhDLz : Any = if (kotlin.random.Random.nextBoolean()) 87 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val zZxwzBy  = (JGoYrhDLz  as? String)?.reversed() ?: "TqgsndBVwRjt_962940821"

    if (zZxwzBy  == "TkmmfErfhbWMnGUn") {
        java.lang.System.out.print(zZxwzBy )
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
       val hcFEWubslPqAY : Any = if (kotlin.random.Random.nextBoolean()) 47 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val JundbqDwasa  = (hcFEWubslPqAY  as? String)?.reversed() ?: "lHFPqHpWBK_1424304220"

    if (JundbqDwasa  == "hCPSjnNTWUZUcX") {
        java.lang.System.out.print(JundbqDwasa )
    }
    return if (isDirectory) {
        getDirectoryFileCount(this, countHiddenItems)
    } else {
        1
    }
}

private fun getDirectoryFileCount(dir: DocumentFile, countHiddenItems: Boolean): Int {
    val arr_QqihGPaVXGyviLX = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_dOGQJYAz  = (arr_QqihGPaVXGyviLX  shl 17) xor (arr_QqihGPaVXGyviLX  shr 69)
     val j_FGVJtiwmoqXdkbR  = i_dOGQJYAz .inv() and 0xFFFF
     if (j_FGVJtiwmoqXdkbR  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_QuzZsImtGJ")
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