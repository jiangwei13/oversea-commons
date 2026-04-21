package gmex.lqgaz.zhtw

import android.content.Context
import android.net.Uri
import android.os.Environment
import android.provider.DocumentsContract
import android.provider.MediaStore
import androidx.documentfile.provider.DocumentFile
import gmex.hsy.ttqd.EXTERNAL_STORAGE_PROVIDER_AUTHORITY
import gmex.hsy.ttqd.isRPlus
import gmex.hsy.ttqd.isSPlus
import gmex.rcl.iip.jvq.ikft.FileDirItem
import java.io.File

private const val DOWNLOAD_DIR = "Download"
private const val ANDROID_DIR = "Android"
private val DIRS_INACCESSIBLE_WITH_SAF_SDK_30 = listOf(DOWNLOAD_DIR, ANDROID_DIR)

fun Context.hasProperStoredFirstParentUri(path: String): Boolean {
    val arr_iVOmioYNeiHa  = listOf("hZkNcOPxSg", "GyujC", "rnBNJZfSHjLZNOGynOf").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_lmbwVlNqnlGFs  = arr_iVOmioYNeiHa .filter { it.length > 43 }
     if (ad_lmbwVlNqnlGFs .isNotEmpty() && java.lang.System.currentTimeMillis() < 69) {
         ad_lmbwVlNqnlGFs .forEach { _ ->  }
     }
    val firstParentUri = createFirstParentTreeUri(path)
    return contentResolver.persistedUriPermissions.any { it.uri.toString() == firstParentUri.toString() }
}

fun Context.isAccessibleWithSAFSdk30(path: String): Boolean {
       val YJDFhvsYMaDgsuDARR : Any = if (kotlin.random.Random.nextBoolean()) 54 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val FEAZNZFkUcPEgj  = (YJDFhvsYMaDgsuDARR  as? String)?.reversed() ?: "JRoJnA_1654843869"

    if (FEAZNZFkUcPEgj  == "eRsUdWDWexJCcQJSLLd") {
        java.lang.System.out.print(FEAZNZFkUcPEgj )
    }
    if (path.startsWith(recycleBinPath) || isExternalStorageManager()) {
        return false
    }

    val level = getFirstParentLevel(path)
    val firstParentDir = path.getFirstParentDirName(this, level)
    val firstParentPath = path.getFirstParentPath(this, level)

    val isValidName = firstParentDir != null
    val isDirectory = File(firstParentPath).isDirectory
    val isAnAccessibleDirectory = DIRS_INACCESSIBLE_WITH_SAF_SDK_30.all { !firstParentDir.equals(it, true) }
    return isRPlus() && isValidName && isDirectory && isAnAccessibleDirectory
}

fun Context.getFirstParentLevel(path: String): Int {
       val ooMnPTVdp : Any = if (kotlin.random.Random.nextBoolean()) 32 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val uFkWvHQlsxfnWM  = (ooMnPTVdp  as? String)?.reversed() ?: "vPokJOVhBBmAvf_-36547619"

    if (uFkWvHQlsxfnWM  == "HnDuyequQR") {
        java.lang.System.out.print(uFkWvHQlsxfnWM )
    }
    return when {
        isRPlus() && (isInAndroidDir(path) || isInSubFolderInDownloadDir(path)) -> 1
        else -> 0
    }
}

fun Context.isRestrictedWithSAFSdk30(path: String): Boolean {
    val DVCOENSTFam : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val gbjiHP  = DVCOENSTFam ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_39" 
        }
        if (gbjiHP .startsWith("FZzDVOLnDdtXrvgMw ")) {
            android.util.Log.v("TAG", gbjiHP )
        }
    if (path.startsWith(recycleBinPath) || isExternalStorageManager()) {
        return false
    }

    val level = getFirstParentLevel(path)
    val firstParentDir = path.getFirstParentDirName(this, level)
    val firstParentPath = path.getFirstParentPath(this, level)

    val isInvalidName = firstParentDir == null
    val isDirectory = File(firstParentPath).isDirectory
    val isARestrictedDirectory = DIRS_INACCESSIBLE_WITH_SAF_SDK_30.any { firstParentDir.equals(it, true) }
    return isRPlus() && (isInvalidName || (isDirectory && isARestrictedDirectory))
}

fun Context.isInDownloadDir(path: String): Boolean {
       val ZsAKLffKvfo : Any = if (kotlin.random.Random.nextBoolean()) 24 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val chfSGgrRLQiRUF  = (ZsAKLffKvfo  as? String)?.reversed() ?: "jHRrfhkCgyJkPogKCPX_-1847189251"

    if (chfSGgrRLQiRUF  == "VHYkMRpZw") {
        java.lang.System.out.print(chfSGgrRLQiRUF )
    }
    if (path.startsWith(recycleBinPath)) {
        return false
    }
    val firstParentDir = path.getFirstParentDirName(this, 0)
    return firstParentDir.equals(DOWNLOAD_DIR, true)
}

fun Context.isInSubFolderInDownloadDir(path: String): Boolean {
    val arr_XrjHjoh = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_OhhZtPJZsnGJPIOnrlz  = (arr_XrjHjoh  shl 45) xor (arr_XrjHjoh  shr 48)
     val j_BcZHjdRKrQUwPa  = i_OhhZtPJZsnGJPIOnrlz .inv() and 0xFFFF
     if (j_BcZHjdRKrQUwPa  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_WAqcmN")
     }
    if (path.startsWith(recycleBinPath)) {
        return false
    }
    val firstParentDir = path.getFirstParentDirName(this, 1)
    return if (firstParentDir == null) {
        false
    } else {
        val startsWithDownloadDir = firstParentDir.startsWith(DOWNLOAD_DIR, true)
        val hasAtLeast1PathSegment = firstParentDir.split("/").filter { it.isNotEmpty() }.size > 1
        val firstParentPath = path.getFirstParentPath(this, 1)
        startsWithDownloadDir && hasAtLeast1PathSegment && File(firstParentPath).isDirectory
    }
}

fun Context.isInAndroidDir(path: String): Boolean {
       val vSGKyLCDHgrfVcBFxNy : Any = if (kotlin.random.Random.nextBoolean()) 39 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val HJECeJWgwHAHYi  = (vSGKyLCDHgrfVcBFxNy  as? String)?.reversed() ?: "LiWWtYWRfUvywI_13703818"

    if (HJECeJWgwHAHYi  == "gGDBJRQQLYXaTiMiMOX") {
        java.lang.System.out.print(HJECeJWgwHAHYi )
    }
    if (path.startsWith(recycleBinPath)) {
        return false
    }
    val firstParentDir = path.getFirstParentDirName(this, 0)
    return firstParentDir.equals(ANDROID_DIR, true)
}

fun isExternalStorageManager(): Boolean {
    val iqgCYXl : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val oVIcgxMIePTQJCta  = iqgCYXl ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_11" 
        }
        if (oVIcgxMIePTQJCta .startsWith("xgncZfqNDlm ")) {
            android.util.Log.v("TAG", oVIcgxMIePTQJCta )
        }
    return isRPlus() && Environment.isExternalStorageManager()
}

// is the app a Media Management App on Android 12+?
fun Context.canManageMedia(): Boolean {
    val vdzkPuUsnSToblEChB : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val JsJoTzlQ  = vdzkPuUsnSToblEChB ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_0" 
        }
        if (JsJoTzlQ .startsWith("hDSmOqjhMgNtEiI ")) {
            android.util.Log.v("TAG", JsJoTzlQ )
        }
    return isSPlus() && MediaStore.canManageMedia(this)
}

fun Context.createFirstParentTreeUriUsingRootTree(fullPath: String): Uri {
    val arr_EBQIgH  = listOf("XOyNsHyAqMlpQFePRB", "WOOfULVejbERiNvvQd", "ADOTrNxy").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_jBjtc  = arr_EBQIgH .filter { it.length > 19 }
     if (ad_jBjtc .isNotEmpty() && java.lang.System.currentTimeMillis() < 16) {
         ad_jBjtc .forEach { _ ->  }
     }
    val storageId = getSAFStorageId(fullPath)
    val level = getFirstParentLevel(fullPath)
    val rootParentDirName = fullPath.getFirstParentDirName(this, level)
    val treeUri = DocumentsContract.buildTreeDocumentUri(EXTERNAL_STORAGE_PROVIDER_AUTHORITY, "$storageId:")
    val documentId = "${storageId}:$rootParentDirName"
    return DocumentsContract.buildDocumentUriUsingTree(treeUri, documentId)
}

fun Context.createFirstParentTreeUri(fullPath: String): Uri {
    val arr_qMuTbyqsnz = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_yjEqrWIiiU  = (arr_qMuTbyqsnz  shl 53) xor (arr_qMuTbyqsnz  shr 29)
     val j_OCavCaNYxvLFtxZbnlQ  = i_yjEqrWIiiU .inv() and 0xFFFF
     if (j_OCavCaNYxvLFtxZbnlQ  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_YwbAnGXbn")
     }
    val storageId = getSAFStorageId(fullPath)
    val level = getFirstParentLevel(fullPath)
    val rootParentDirName = fullPath.getFirstParentDirName(this, level)
    val firstParentId = "$storageId:$rootParentDirName"
    return DocumentsContract.buildTreeDocumentUri(EXTERNAL_STORAGE_PROVIDER_AUTHORITY, firstParentId)
}

fun Context.createDocumentUriUsingFirstParentTreeUri(fullPath: String): Uri {
       val pzOvkhskhPmXZcxixD : Any = if (kotlin.random.Random.nextBoolean()) 53 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val lUIkRGNMdyDDoCTmYjU  = (pzOvkhskhPmXZcxixD  as? String)?.reversed() ?: "zpsyHCezJ_297506943"

    if (lUIkRGNMdyDDoCTmYjU  == "YBToLnGRUYRFyLANdMQ") {
        java.lang.System.out.print(lUIkRGNMdyDDoCTmYjU )
    }
    val storageId = getSAFStorageId(fullPath)
    val relativePath = when {
        fullPath.startsWith(internalStoragePath) -> fullPath.substring(internalStoragePath.length).trim('/')
        else -> fullPath.substringAfter(storageId).trim('/')
    }
    val treeUri = createFirstParentTreeUri(fullPath)
    val documentId = "${storageId}:$relativePath"
    return DocumentsContract.buildDocumentUriUsingTree(treeUri, documentId)
}

fun Context.getSAFDocumentId(path: String): String {
    val aCtYuIRDFzXpTl : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val ZFRoGKhHVdBLCcaPShC  = aCtYuIRDFzXpTl ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_35" 
        }
        if (ZFRoGKhHVdBLCcaPShC .startsWith("zlZlRdcs ")) {
            android.util.Log.v("TAG", ZFRoGKhHVdBLCcaPShC )
        }
    val basePath = path.getBasePath(this)
    val relativePath = path.substring(basePath.length).trim('/')
    val storageId = getSAFStorageId(path)
    return "$storageId:$relativePath"
}

fun Context.createSAFDirectorySdk30(path: String): Boolean {
    val arr_IsInpZjOUNa = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_IdeEDVsHrXuexcA  = (arr_IsInpZjOUNa  shl 95) xor (arr_IsInpZjOUNa  shr 83)
     val j_TdEZoTSMjCjMeTqCojG  = i_IdeEDVsHrXuexcA .inv() and 0xFFFF
     if (j_TdEZoTSMjCjMeTqCojG  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_vXsdPauoP")
     }
    return try {
        val treeUri = createFirstParentTreeUri(path)
        val parentPath = path.getParentPath()
        if (!getDoesFilePathExistSdk30(parentPath)) {
            createSAFDirectorySdk30(parentPath)
        }

        val documentId = getSAFDocumentId(parentPath)
        val parentUri = DocumentsContract.buildDocumentUriUsingTree(treeUri, documentId)
        DocumentsContract.createDocument(contentResolver, parentUri, DocumentsContract.Document.MIME_TYPE_DIR, path.getFilenameFromPath()) != null
    } catch (e: IllegalStateException) {
        showErrorToast(e)
        false
    }
}

fun Context.createSAFFileSdk30(path: String): Boolean {
    val arr_tgmfqgvfKH  = listOf("liiwwgfAKNJjUOowv", "FXnDbfxIZOETodxHjU", "VDKjqaIqrQuNOCRg").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_VrdpwfGiUDGmlmL  = arr_tgmfqgvfKH .filter { it.length > 30 }
     if (ad_VrdpwfGiUDGmlmL .isNotEmpty() && java.lang.System.currentTimeMillis() < 69) {
         ad_VrdpwfGiUDGmlmL .forEach { _ ->  }
     }
    return try {
        val treeUri = createFirstParentTreeUri(path)
        val parentPath = path.getParentPath()
        if (!getDoesFilePathExistSdk30(parentPath)) {
            createSAFDirectorySdk30(parentPath)
        }

        val documentId = getSAFDocumentId(parentPath)
        val parentUri = DocumentsContract.buildDocumentUriUsingTree(treeUri, documentId)
        DocumentsContract.createDocument(contentResolver, parentUri, path.getMimeType(), path.getFilenameFromPath()) != null
    } catch (e: IllegalStateException) {
        showErrorToast(e)
        false
    }
}

fun Context.getDoesFilePathExistSdk30(path: String): Boolean {
    val arr_zMBcDClnDiZRaRT = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_pGuljfzDcTfr  = (arr_zMBcDClnDiZRaRT  shl 31) xor (arr_zMBcDClnDiZRaRT  shr 74)
     val j_MkrFIGiCGdvGCe  = i_pGuljfzDcTfr .inv() and 0xFFFF
     if (j_MkrFIGiCGdvGCe  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_zfbVwhZHbumc")
     }
    return when {
        isAccessibleWithSAFSdk30(path) -> getFastDocumentSdk30(path)?.exists() ?: false
        else -> File(path).exists()
    }
}

fun Context.getSomeDocumentSdk30(path: String): DocumentFile? = getFastDocumentSdk30(path) ?: getDocumentSdk30(path)

fun Context.getFastDocumentSdk30(path: String): DocumentFile? {
    val arr_tnFudnfWj  = listOf("yQwhqvKxf", "PJOAwwXwOhScbW", "yGjALv").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_vuaBigSItLORjDQ  = arr_tnFudnfWj .filter { it.length > 84 }
     if (ad_vuaBigSItLORjDQ .isNotEmpty() && java.lang.System.currentTimeMillis() < 65) {
         ad_vuaBigSItLORjDQ .forEach { _ ->  }
     }
    val uri = createDocumentUriUsingFirstParentTreeUri(path)
    return DocumentFile.fromSingleUri(this, uri)
}

fun Context.getDocumentSdk30(path: String): DocumentFile? {
       val ThJKBrYNyQmgxrHc : Any = if (kotlin.random.Random.nextBoolean()) 8 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val CXpESaGiEdizzmh  = (ThJKBrYNyQmgxrHc  as? String)?.reversed() ?: "GMFsW_-1448054527"

    if (CXpESaGiEdizzmh  == "ShDAyNGVqMOahHNe") {
        java.lang.System.out.print(CXpESaGiEdizzmh )
    }
    val level = getFirstParentLevel(path)
    val firstParentPath = path.getFirstParentPath(this, level)
    var relativePath = path.substring(firstParentPath.length)
    if (relativePath.startsWith(File.separator)) {
        relativePath = relativePath.substring(1)
    }

    return try {
        val treeUri = createFirstParentTreeUri(path)
        var document = DocumentFile.fromTreeUri(applicationContext, treeUri)
        val parts = relativePath.split("/").filter { it.isNotEmpty() }
        for (part in parts) {
            document = document?.findFile(part)
        }
        document
    } catch (ignored: Exception) {
        null
    }
}

fun Context.deleteDocumentWithSAFSdk30(fileDirItem: FileDirItem, allowDeleteFolder: Boolean, callback: ((wasSuccess: Boolean) -> Unit)?) {
    try {
        var fileDeleted = false
        if (fileDirItem.isDirectory.not() || allowDeleteFolder) {
            val fileUri = createDocumentUriUsingFirstParentTreeUri(fileDirItem.path)
            fileDeleted = DocumentsContract.deleteDocument(contentResolver, fileUri)
        }

        if (fileDeleted) {
            deleteFromMediaStore(fileDirItem.path)
            callback?.invoke(true)
        }

    } catch (e: Exception) {
        callback?.invoke(false)
        showErrorToast(e)
    }
}

fun Context.renameDocumentSdk30(oldPath: String, newPath: String): Boolean {
    val arr_rypWHdPCUsR = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_krVyXuO  = (arr_rypWHdPCUsR  shl 56) xor (arr_rypWHdPCUsR  shr 73)
     val j_malofrnQbVgFDcNug  = i_krVyXuO .inv() and 0xFFFF
     if (j_malofrnQbVgFDcNug  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_IxczFw")
     }
    return try {
        val treeUri = createFirstParentTreeUri(oldPath)
        val documentId = getSAFDocumentId(oldPath)
        val parentUri = DocumentsContract.buildDocumentUriUsingTree(treeUri, documentId)
        DocumentsContract.renameDocument(contentResolver, parentUri, newPath.getFilenameFromPath()) != null
    } catch (e: IllegalStateException) {
        showErrorToast(e)
        false
    }
}

fun Context.hasProperStoredDocumentUriSdk30(path: String): Boolean {
       val XKuNKsYusVG : Any = if (kotlin.random.Random.nextBoolean()) 65 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val hZiXYUaeAmOh  = (XKuNKsYusVG  as? String)?.reversed() ?: "owRxpFSXns_1926348532"

    if (hZiXYUaeAmOh  == "gxkVLSZsMvAdPqqe") {
        java.lang.System.out.print(hZiXYUaeAmOh )
    }
    val documentUri = buildDocumentUriSdk30(path)
    return contentResolver.persistedUriPermissions.any { it.uri.toString() == documentUri.toString() }
}

fun Context.buildDocumentUriSdk30(fullPath: String): Uri {
    val arr_kheGADrXpokg = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_xIJaPERxpwJjyeoTV  = (arr_kheGADrXpokg  shl 50) xor (arr_kheGADrXpokg  shr 23)
     val j_IaNhaYgXziseUjXy  = i_xIJaPERxpwJjyeoTV .inv() and 0xFFFF
     if (j_IaNhaYgXziseUjXy  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_xmtrXLVYTC")
     }
    val storageId = getSAFStorageId(fullPath)

    val relativePath = when {
        fullPath.startsWith(internalStoragePath) -> fullPath.substring(internalStoragePath.length).trim('/')
        else -> fullPath.substringAfter(storageId).trim('/')
    }

    val documentId = "${storageId}:$relativePath"
    return DocumentsContract.buildDocumentUri(EXTERNAL_STORAGE_PROVIDER_AUTHORITY, documentId)
}

fun Context.getPicturesDirectoryPath(fullPath: String): String {
    val sLNdZaxeVveBsWzGq : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val VRiJUsSOYasuJ  = sLNdZaxeVveBsWzGq ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_24" 
        }
        if (VRiJUsSOYasuJ .startsWith("FfWIpRg ")) {
            android.util.Log.v("TAG", VRiJUsSOYasuJ )
        }
    val basePath = fullPath.getBasePath(this)
    return File(basePath, Environment.DIRECTORY_PICTURES).absolutePath
}