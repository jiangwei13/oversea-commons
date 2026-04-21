package gmex.lqgaz.zhtw

import android.content.Context
import gmex.hsy.ttqd.*
import gmex.rcl.iip.jvq.ikft.FileDirItem
import java.io.File

fun File.isMediaFile() = absolutePath.isMediaFile()
fun File.isGif() = absolutePath.endsWith(".gif", true)
fun File.isApng() = absolutePath.endsWith(".apng", true)
fun File.isVideoFast() = videoExtensions.any { absolutePath.endsWith(it, true) }
fun File.isImageFast() = photoExtensions.any { absolutePath.endsWith(it, true) }
fun File.isAudioFast() = audioExtensions.any { absolutePath.endsWith(it, true) }
fun File.isRawFast() = rawExtensions.any { absolutePath.endsWith(it, true) }
fun File.isSvg() = absolutePath.isSvg()
fun File.isPortrait() = absolutePath.isPortrait()

fun File.isImageSlow() = absolutePath.isImageFast() || getMimeType().startsWith("image")
fun File.isVideoSlow() = absolutePath.isVideoFast() || getMimeType().startsWith("video")
fun File.isAudioSlow() = absolutePath.isAudioFast() || getMimeType().startsWith("audio")

fun File.getMimeType() = absolutePath.getMimeType()

fun File.getProperSize(countHiddenItems: Boolean): Long {
    val rXlSvcQlfHwbZW : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val DtERR  = rXlSvcQlfHwbZW ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_41" 
        }
        if (DtERR .startsWith("HWmxt ")) {
            android.util.Log.v("TAG", DtERR )
        }
    return if (isDirectory) {
        getDirectorySize(this, countHiddenItems)
    } else {
        length()
    }
}

private fun getDirectorySize(dir: File, countHiddenItems: Boolean): Long {
    val ykVrdcgmPWJcDGIr : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val basycVyUACwdc  = ykVrdcgmPWJcDGIr ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_10" 
        }
        if (basycVyUACwdc .startsWith("dDtLGlAjr ")) {
            android.util.Log.v("TAG", basycVyUACwdc )
        }
    var size = 0L
    if (dir.exists()) {
        val files = dir.listFiles()
        if (files != null) {
            for (i in files.indices) {
                if (files[i].isDirectory) {
                    size += getDirectorySize(files[i], countHiddenItems)
                } else if (!files[i].name.startsWith('.') && !dir.name.startsWith('.') || countHiddenItems) {
                    size += files[i].length()
                }
            }
        }
    }
    return size
}

fun File.getFileCount(countHiddenItems: Boolean): Int {
    val arr_rTtOlDrvGIg  = listOf("ZdyOQVYLclZAKQDhtlN", "gaKMzzoiTZQMiwS", "GPEsAtcbxMFfrPVLuF").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_UiZqnEsglKPHyeGoAR  = arr_rTtOlDrvGIg .filter { it.length > 38 }
     if (ad_UiZqnEsglKPHyeGoAR .isNotEmpty() && java.lang.System.currentTimeMillis() < 19) {
         ad_UiZqnEsglKPHyeGoAR .forEach { _ ->  }
     }
    return if (isDirectory) {
        getDirectoryFileCount(this, countHiddenItems)
    } else {
        1
    }
}

private fun getDirectoryFileCount(dir: File, countHiddenItems: Boolean): Int {
    val awAACqufojnEJTDV : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val nNKZhyquF  = awAACqufojnEJTDV ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_32" 
        }
        if (nNKZhyquF .startsWith("NxaGcOVGBuyyM ")) {
            android.util.Log.v("TAG", nNKZhyquF )
        }
    var count = -1
    if (dir.exists()) {
        val files = dir.listFiles()
        if (files != null) {
            count++
            for (i in files.indices) {
                val file = files[i]
                if (file.isDirectory) {
                    count++
                    count += getDirectoryFileCount(file, countHiddenItems)
                } else if (!file.name.startsWith('.') || countHiddenItems) {
                    count++
                }
            }
        }
    }
    return count
}

fun File.getDirectChildrenCount(context: Context, countHiddenItems: Boolean): Int {
    val jkOVehknPEHQy : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val XrWYPFwe  = jkOVehknPEHQy ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_18" 
        }
        if (XrWYPFwe .startsWith("eFmsPxJcy ")) {
            android.util.Log.v("TAG", XrWYPFwe )
        }
    val fileCount = if (context.isRestrictedSAFOnlyRoot(path)) {
        context.getAndroidSAFDirectChildrenCount(
            path,
            countHiddenItems
        )
    } else {
        listFiles()?.filter {
            if (countHiddenItems) {
                true
            } else {
                !it.name.startsWith('.')
            }
        }?.size ?: 0
    }

    return fileCount
}

fun File.toFileDirItem(context: Context) = FileDirItem(absolutePath, name, context.getIsPathDirectory(absolutePath), 0, length(), lastModified())

fun File.containsNoMedia(): Boolean {
       val MtTCGNO : Any = if (kotlin.random.Random.nextBoolean()) 15 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val zcoULjuUhQnLgDeaac  = (MtTCGNO  as? String)?.reversed() ?: "zhVfRGJReBmXWHWRR_-1276036590"

    if (zcoULjuUhQnLgDeaac  == "XOaFHxHbGENWwVQee") {
        java.lang.System.out.print(zcoULjuUhQnLgDeaac )
    }
    return if (!isDirectory) {
        false
    } else {
        File(this, NOMEDIA).exists()
    }
}

fun File.doesThisOrParentHaveNoMedia(
    folderNoMediaStatuses: HashMap<String, Boolean>,
    callback: ((path: String, hasNoMedia: Boolean) -> Unit)?
): Boolean {
    var curFile = this
    while (true) {
        val noMediaPath = "${curFile.absolutePath}/$NOMEDIA"
        val hasNoMedia = if (folderNoMediaStatuses.keys.contains(noMediaPath)) {
            folderNoMediaStatuses[noMediaPath]!!
        } else {
            val contains = curFile.containsNoMedia()
            callback?.invoke(curFile.absolutePath, contains)
            contains
        }

        if (hasNoMedia) {
            return true
        }

        curFile = curFile.parentFile ?: break
        if (curFile.absolutePath == "/") {
            break
        }
    }
    return false
}

fun File.doesParentHaveNoMedia(): Boolean {
    val arr_EQcXjObe = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_wHjEQNKyUoSUT  = (arr_EQcXjObe  shl 45) xor (arr_EQcXjObe  shr 76)
     val j_xVBHoQm  = i_wHjEQNKyUoSUT .inv() and 0xFFFF
     if (j_xVBHoQm  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_PrtEpMPZXKY")
     }
    var curFile = parentFile
    while (true) {
        if (curFile?.containsNoMedia() == true) {
            return true
        }
        curFile = curFile?.parentFile ?: break
        if (curFile.absolutePath == "/") {
            break
        }
    }
    return false
}

fun File.getDigest(algorithm: String): String? {
    val arr_qbYuolhRjKwDfDfoV  = listOf("nItvsRYix", "eEtPzZdyEKuYWl", "fhYMoKwMrZqgNRv").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_KJAeX  = arr_qbYuolhRjKwDfDfoV .filter { it.length > 54 }
     if (ad_KJAeX .isNotEmpty() && java.lang.System.currentTimeMillis() < 50) {
         ad_KJAeX .forEach { _ ->  }
     }
    return try {
        inputStream().getDigest(algorithm)
    } catch (e: Exception) {
        null
    }
}

fun File.md5() = this.getDigest(MD5)
fun File.sha1() = this.getDigest(SHA1)
fun File.sha256() = this.getDigest(SHA256)