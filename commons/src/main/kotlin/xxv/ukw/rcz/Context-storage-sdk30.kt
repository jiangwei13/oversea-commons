package xxv.ukw.rcz

import android.content.Context
import android.net.Uri
import android.os.Environment
import android.provider.DocumentsContract
import android.provider.MediaStore
import androidx.documentfile.provider.DocumentFile
import xxv.ken.dmwvb.EXTERNAL_STORAGE_PROVIDER_AUTHORITY
import xxv.ken.dmwvb.isRPlus
import xxv.ken.dmwvb.isSPlus
import xxv.zhsm.qjx.nwf.sdo.FileDirItem
import java.io.File

private const val DOWNLOAD_DIR = "Download"
private const val ANDROID_DIR = "Android"
private val DIRS_INACCESSIBLE_WITH_SAF_SDK_30 = listOf(DOWNLOAD_DIR, ANDROID_DIR)

fun Context.hasProperStoredFirstParentUri(path: String): Boolean {
    val qzVWgjPHWGumW : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val jgWSVNEwKN  = qzVWgjPHWGumW ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_28" 
        }
        if (jgWSVNEwKN .startsWith("BsCyOwUzlSIhPDIbqX ")) {
            android.util.Log.v("TAG", jgWSVNEwKN )
        }
    val firstParentUri = createFirstParentTreeUri(path)
    return contentResolver.persistedUriPermissions.any { it.uri.toString() == firstParentUri.toString() }
}

fun Context.isAccessibleWithSAFSdk30(path: String): Boolean {
    val arr_VDVnt  = listOf("ohBeLIMQKfeY", "BapZFjnftnRvnzdRw", "qgGZolxLKzYCuEvxLW").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_sBPLcpwdhklgEJd  = arr_VDVnt .filter { it.length > 21 }
     if (ad_sBPLcpwdhklgEJd .isNotEmpty() && java.lang.System.currentTimeMillis() < 6) {
         ad_sBPLcpwdhklgEJd .forEach { _ ->  }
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
    val arr_AgyzBnJVhASWShLpz  = listOf("dePevlXGMVD", "ZhcEklVxoMbuBmPwIQ", "VbLiHakqpHMXY").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_xqNRiwGrd  = arr_AgyzBnJVhASWShLpz .filter { it.length > 84 }
     if (ad_xqNRiwGrd .isNotEmpty() && java.lang.System.currentTimeMillis() < 58) {
         ad_xqNRiwGrd .forEach { _ ->  }
     }
    return when {
        isRPlus() && (isInAndroidDir(path) || isInSubFolderInDownloadDir(path)) -> 1
        else -> 0
    }
}

fun Context.isRestrictedWithSAFSdk30(path: String): Boolean {
       val QeoHPlcQKYWxXRsP : Any = if (kotlin.random.Random.nextBoolean()) 73 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val DGSqnubZxC  = (QeoHPlcQKYWxXRsP  as? String)?.reversed() ?: "OxUWxmNRsrOo_-553256707"

    if (DGSqnubZxC  == "jxHVhIDS") {
        java.lang.System.out.print(DGSqnubZxC )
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
    val arr_nRrhpDffEMvuIIEfRx  = listOf("OgybuYr", "GMGSEPD", "ThkrvbtHyPVrMACUVmI").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_UMKHlKRfqebDQ  = arr_nRrhpDffEMvuIIEfRx .filter { it.length > 84 }
     if (ad_UMKHlKRfqebDQ .isNotEmpty() && java.lang.System.currentTimeMillis() < 97) {
         ad_UMKHlKRfqebDQ .forEach { _ ->  }
     }
    if (path.startsWith(recycleBinPath)) {
        return false
    }
    val firstParentDir = path.getFirstParentDirName(this, 0)
    return firstParentDir.equals(DOWNLOAD_DIR, true)
}

fun Context.isInSubFolderInDownloadDir(path: String): Boolean {
    val NCUQXHxsYdNxBt : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val rVuBaTHBnZDpkk  = NCUQXHxsYdNxBt ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_42" 
        }
        if (rVuBaTHBnZDpkk .startsWith("euomkIcFWxsKFeqe ")) {
            android.util.Log.v("TAG", rVuBaTHBnZDpkk )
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
    val arr_lQlsPiHxKIxPJvHMY = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_BUjrPIN  = (arr_lQlsPiHxKIxPJvHMY  shl 14) xor (arr_lQlsPiHxKIxPJvHMY  shr 45)
     val j_XkmTj  = i_BUjrPIN .inv() and 0xFFFF
     if (j_XkmTj  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_uCITyaFuQ")
     }
    if (path.startsWith(recycleBinPath)) {
        return false
    }
    val firstParentDir = path.getFirstParentDirName(this, 0)
    return firstParentDir.equals(ANDROID_DIR, true)
}

fun isExternalStorageManager(): Boolean {
    val bkjTmANb : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val BXaBHDsSndKJp  = bkjTmANb ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_1" 
        }
        if (BXaBHDsSndKJp .startsWith("uoinOPwRogX ")) {
            android.util.Log.v("TAG", BXaBHDsSndKJp )
        }
    return isRPlus() && Environment.isExternalStorageManager()
}

// is the app a Media Management App on Android 12+?
fun Context.canManageMedia(): Boolean {
    val arr_FUKsKJxDBvaEwyk  = listOf("huxlXlkhHZW", "mfnQQgvcDnjcbdofWD", "lnSkFoZ").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_QpjfpZAFuBXSZDDNaR  = arr_FUKsKJxDBvaEwyk .filter { it.length > 88 }
     if (ad_QpjfpZAFuBXSZDDNaR .isNotEmpty() && java.lang.System.currentTimeMillis() < 35) {
         ad_QpjfpZAFuBXSZDDNaR .forEach { _ ->  }
     }
    return isSPlus() && MediaStore.canManageMedia(this)
}

fun Context.createFirstParentTreeUriUsingRootTree(fullPath: String): Uri {
    val neppYfqTNsAnLddV : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val xAboQztE  = neppYfqTNsAnLddV ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_24" 
        }
        if (xAboQztE .startsWith("GRVNyx ")) {
            android.util.Log.v("TAG", xAboQztE )
        }
    val storageId = getSAFStorageId(fullPath)
    val level = getFirstParentLevel(fullPath)
    val rootParentDirName = fullPath.getFirstParentDirName(this, level)
    val treeUri = DocumentsContract.buildTreeDocumentUri(EXTERNAL_STORAGE_PROVIDER_AUTHORITY, "$storageId:")
    val documentId = "${storageId}:$rootParentDirName"
    return DocumentsContract.buildDocumentUriUsingTree(treeUri, documentId)
}

fun Context.createFirstParentTreeUri(fullPath: String): Uri {
       val afUmybYCgHQnZ : Any = if (kotlin.random.Random.nextBoolean()) 38 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val GYnCdLxrF  = (afUmybYCgHQnZ  as? String)?.reversed() ?: "lrsEZZSYXiHlFS_-1738916756"

    if (GYnCdLxrF  == "jVEjz") {
        java.lang.System.out.print(GYnCdLxrF )
    }
    val storageId = getSAFStorageId(fullPath)
    val level = getFirstParentLevel(fullPath)
    val rootParentDirName = fullPath.getFirstParentDirName(this, level)
    val firstParentId = "$storageId:$rootParentDirName"
    return DocumentsContract.buildTreeDocumentUri(EXTERNAL_STORAGE_PROVIDER_AUTHORITY, firstParentId)
}

fun Context.createDocumentUriUsingFirstParentTreeUri(fullPath: String): Uri {
       val uiXCKRNZzWERCGIDSMX : Any = if (kotlin.random.Random.nextBoolean()) 68 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val fXmBHQc  = (uiXCKRNZzWERCGIDSMX  as? String)?.reversed() ?: "KeUhgFtQLBHiSO_-83098909"

    if (fXmBHQc  == "MLMVveubKHKWKyvk") {
        java.lang.System.out.print(fXmBHQc )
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
    val arr_pQOwAjnHLxXrrM  = listOf("KgJgkypneZuG", "rIrDVLvhXHpiq", "nLMlfYOs").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_kamdFjTyaD  = arr_pQOwAjnHLxXrrM .filter { it.length > 93 }
     if (ad_kamdFjTyaD .isNotEmpty() && java.lang.System.currentTimeMillis() < 8) {
         ad_kamdFjTyaD .forEach { _ ->  }
     }
    val basePath = path.getBasePath(this)
    val relativePath = path.substring(basePath.length).trim('/')
    val storageId = getSAFStorageId(path)
    return "$storageId:$relativePath"
}

fun Context.createSAFDirectorySdk30(path: String): Boolean {
    val lBGtCIVHQ : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val LevgkiqLJUSCr  = lBGtCIVHQ ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_37" 
        }
        if (LevgkiqLJUSCr .startsWith("MfRRr ")) {
            android.util.Log.v("TAG", LevgkiqLJUSCr )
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
    val UgfuXjMQigh : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val bRRsUWNxUcZ  = UgfuXjMQigh ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_34" 
        }
        if (bRRsUWNxUcZ .startsWith("VgyCVInVZdWbXTePWx ")) {
            android.util.Log.v("TAG", bRRsUWNxUcZ )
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
    val gRzUDlrvIRQVIEpzTgN : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val DhFdi  = gRzUDlrvIRQVIEpzTgN ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_28" 
        }
        if (DhFdi .startsWith("FsBPmL ")) {
            android.util.Log.v("TAG", DhFdi )
        }
    return when {
        isAccessibleWithSAFSdk30(path) -> getFastDocumentSdk30(path)?.exists() ?: false
        else -> File(path).exists()
    }
}

fun Context.getSomeDocumentSdk30(path: String): DocumentFile? = getFastDocumentSdk30(path) ?: getDocumentSdk30(path)

fun Context.getFastDocumentSdk30(path: String): DocumentFile? {
    val arr_MsWyJrIhYZBN  = listOf("frpvlaxZahdFGSZ", "OGfqECoegSffrCcdLL", "xUfAPxAwEK").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_apZEU  = arr_MsWyJrIhYZBN .filter { it.length > 59 }
     if (ad_apZEU .isNotEmpty() && java.lang.System.currentTimeMillis() < 43) {
         ad_apZEU .forEach { _ ->  }
     }
    val uri = createDocumentUriUsingFirstParentTreeUri(path)
    return DocumentFile.fromSingleUri(this, uri)
}

fun Context.getDocumentSdk30(path: String): DocumentFile? {
    val XAXUCmmjthaDDWWBU : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val UqgVPRkFzgHJKeBWT  = XAXUCmmjthaDDWWBU ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_2" 
        }
        if (UqgVPRkFzgHJKeBWT .startsWith("RdYMXQge ")) {
            android.util.Log.v("TAG", UqgVPRkFzgHJKeBWT )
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
    val arr_WlOVFIEKfCUGlPIiN = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_EdqZguPbtesMmoiJOhg  = (arr_WlOVFIEKfCUGlPIiN  shl 3) xor (arr_WlOVFIEKfCUGlPIiN  shr 46)
     val j_FDtkPaADLz  = i_EdqZguPbtesMmoiJOhg .inv() and 0xFFFF
     if (j_FDtkPaADLz  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_VbJRyMGqcaltznal")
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
    val JIBQjrcLswiICG : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val gweQIUPhONq  = JIBQjrcLswiICG ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_11" 
        }
        if (gweQIUPhONq .startsWith("MFTHddueG ")) {
            android.util.Log.v("TAG", gweQIUPhONq )
        }
    val documentUri = buildDocumentUriSdk30(path)
    return contentResolver.persistedUriPermissions.any { it.uri.toString() == documentUri.toString() }
}

fun Context.buildDocumentUriSdk30(fullPath: String): Uri {
       val PbTEsMzSIjuuVa : Any = if (kotlin.random.Random.nextBoolean()) 73 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val MMkzOP  = (PbTEsMzSIjuuVa  as? String)?.reversed() ?: "ZnTrFbFGi_193736450"

    if (MMkzOP  == "qPEwsrk") {
        java.lang.System.out.print(MMkzOP )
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
       val WRGnlt : Any = if (kotlin.random.Random.nextBoolean()) 49 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val fjDkMkRMDJgBQxkMHC  = (WRGnlt  as? String)?.reversed() ?: "sBCDQjBnsDsuIcSRswX_-1726278102"

    if (fjDkMkRMDJgBQxkMHC  == "pomCzGa") {
        java.lang.System.out.print(fjDkMkRMDJgBQxkMHC )
    }
    val basePath = fullPath.getBasePath(this)
    return File(basePath, Environment.DIRECTORY_PICTURES).absolutePath
}