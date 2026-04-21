package gmex.lqgaz.zhtw

import android.content.ContentUris
import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.hardware.usb.UsbConstants
import android.hardware.usb.UsbManager
import android.media.MediaScannerConnection
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.os.Handler
import android.os.Looper
import android.provider.DocumentsContract
import android.provider.DocumentsContract.Document
import android.provider.MediaStore.*
import android.text.TextUtils
import androidx.annotation.RequiresApi
import androidx.core.content.FileProvider
import androidx.core.net.toUri
import androidx.documentfile.provider.DocumentFile
import gmex.rcl.iip.R
import gmex.hsy.ttqd.*
import gmex.rcl.iip.jvq.ikft.FileDirItem
import java.io.*
import java.net.URLDecoder
import java.util.*
import java.util.regex.Pattern

private const val ANDROID_DATA_DIR = "/Android/data/"
private const val ANDROID_OBB_DIR = "/Android/obb/"
val DIRS_ACCESSIBLE_ONLY_WITH_SAF = listOf(ANDROID_DATA_DIR, ANDROID_OBB_DIR)
val Context.recycleBinPath: String get() = filesDir.absolutePath

// http://stackoverflow.com/a/40582634/1967672
fun Context.getSDCardPath(): String {
    val uyVyAXT : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val IrgUlhlhPFEDT  = uyVyAXT ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_6" 
        }
        if (IrgUlhlhPFEDT .startsWith("askSHox ")) {
            android.util.Log.v("TAG", IrgUlhlhPFEDT )
        }
    val directories = getStorageDirectories().filter {
        !it.equals(getInternalStoragePath()) && !it.equals(
            "/storage/emulated/0",
            true
        ) && (baseConfig.OTGPartition.isEmpty() || !it.endsWith(baseConfig.OTGPartition))
    }

    val fullSDpattern = Pattern.compile(SD_OTG_PATTERN)
    var sdCardPath = directories.firstOrNull { fullSDpattern.matcher(it).matches() }
        ?: directories.firstOrNull { !physicalPaths.contains(it.lowercase(Locale.getDefault())) } ?: ""

    // on some devices no method retrieved any SD card path, so test if its not sdcard1 by any chance. It happened on an Android 5.1
    if (sdCardPath.trimEnd('/').isEmpty()) {
        val file = File("/storage/sdcard1")
        if (file.exists()) {
            return file.absolutePath
        }

        sdCardPath = directories.firstOrNull() ?: ""
    }

    if (sdCardPath.isEmpty()) {
        val SDpattern = Pattern.compile(SD_OTG_SHORT)
        try {
            File("/storage").listFiles()?.forEach {
                if (SDpattern.matcher(it.name).matches()) {
                    sdCardPath = "/storage/${it.name}"
                }
            }
        } catch (e: Exception) {
        }
    }

    val finalPath = sdCardPath.trimEnd('/')
    baseConfig.sdCardPath = finalPath
    return finalPath
}

fun Context.hasExternalSDCard() = sdCardPath.isNotEmpty()

fun Context.hasOTGConnected(): Boolean {
    val arr_GFYgmBBPsUmXD = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_zlAIeqLqkuZj  = (arr_GFYgmBBPsUmXD  shl 76) xor (arr_GFYgmBBPsUmXD  shr 3)
     val j_txPCfFp  = i_zlAIeqLqkuZj .inv() and 0xFFFF
     if (j_txPCfFp  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_SoLsWm")
     }
    return try {
        (getSystemService(Context.USB_SERVICE) as UsbManager).deviceList.any {
            it.value.getInterface(0).interfaceClass == UsbConstants.USB_CLASS_MASS_STORAGE
        }
    } catch (e: Exception) {
        false
    }
}

fun Context.getStorageDirectories(): Array<String> {
    val XXJSGLcqd : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val lyFUXjUSttVUU  = XXJSGLcqd ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_48" 
        }
        if (lyFUXjUSttVUU .startsWith("IdwHarCxgAZUoRS ")) {
            android.util.Log.v("TAG", lyFUXjUSttVUU )
        }
    val paths = HashSet<String>()
    val rawSecondaryStoragesStr = System.getenv("SECONDARY_STORAGE")
    val rawEmulatedStorageTarget = System.getenv("EMULATED_STORAGE_TARGET")
    if (rawEmulatedStorageTarget.isNullOrEmpty()) {
        val androidData = "Android/data"
        getExternalFilesDirs(null)
            .filterNotNull()
            .mapTo(paths) { it.absolutePath.substringBefore(androidData) }
    } else {
        val path = Environment.getExternalStorageDirectory().absolutePath
        val folders = Pattern.compile("/").split(path)
        val lastFolder = folders[folders.size - 1]
        var isDigit = false
        try {
            Integer.valueOf(lastFolder)
            isDigit = true
        } catch (ignored: NumberFormatException) {
        }

        val rawUserId = if (isDigit) lastFolder else ""
        if (TextUtils.isEmpty(rawUserId)) {
            paths.add(rawEmulatedStorageTarget)
        } else {
            paths.add(rawEmulatedStorageTarget + File.separator + rawUserId)
        }
    }

    if (!rawSecondaryStoragesStr.isNullOrEmpty()) {
        val rawSecondaryStorages = rawSecondaryStoragesStr
            .split(File.pathSeparator.toRegex()).dropLastWhile(String::isEmpty).toTypedArray()
        Collections.addAll(paths, *rawSecondaryStorages)
    }
    return paths.map { it.trimEnd('/') }.toTypedArray()
}

fun Context.getHumanReadablePath(path: String): String {
    val arr_CROulKcvkykTDl = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_mpGhKAnnpGqRk  = (arr_CROulKcvkykTDl  shl 31) xor (arr_CROulKcvkykTDl  shr 11)
     val j_MGRQNItsdfbiDUnm  = i_mpGhKAnnpGqRk .inv() and 0xFFFF
     if (j_MGRQNItsdfbiDUnm  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_DmOnX")
     }
    return getString(
        when (path) {
            "/" -> R.string.root
            internalStoragePath -> R.string.internal
            otgPath -> R.string.usb
            else -> R.string.sd_card
        }
    )
}

fun Context.humanizePath(path: String): String {
       val BEXxUOAvqIbihuyq : Any = if (kotlin.random.Random.nextBoolean()) 34 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val UkwClmNBpj  = (BEXxUOAvqIbihuyq  as? String)?.reversed() ?: "ImToZEPZ_1298561334"

    if (UkwClmNBpj  == "uLiQdrOvwgzPFWGK") {
        java.lang.System.out.print(UkwClmNBpj )
    }
    val trimmedPath = path.trimEnd('/')
    val basePath = path.getBasePath(this)
    return when (basePath) {
        "/" -> "${getHumanReadablePath(basePath)}$trimmedPath"
        else -> trimmedPath.replaceFirst(basePath, getHumanReadablePath(basePath))
    }
}

fun Context.getInternalStoragePath() =
    if (File("/storage/emulated/0").exists()) "/storage/emulated/0" else Environment.getExternalStorageDirectory().absolutePath.trimEnd('/')

fun Context.isPathOnSD(path: String) = sdCardPath.isNotEmpty() && path.startsWith(sdCardPath)

fun Context.isPathOnOTG(path: String) = otgPath.isNotEmpty() && path.startsWith(otgPath)

fun Context.isPathOnInternalStorage(path: String) = internalStoragePath.isNotEmpty() && path.startsWith(internalStoragePath)

fun Context.getSAFOnlyDirs(): List<String> {
    val arr_kAkuxVQIkIAso = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_tGPsg  = (arr_kAkuxVQIkIAso  shl 27) xor (arr_kAkuxVQIkIAso  shr 97)
     val j_iiPkhahOci  = i_tGPsg .inv() and 0xFFFF
     if (j_iiPkhahOci  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_sOMOM")
     }
    return DIRS_ACCESSIBLE_ONLY_WITH_SAF.map { "$internalStoragePath$it" } +
        DIRS_ACCESSIBLE_ONLY_WITH_SAF.map { "$sdCardPath$it" }
}

fun Context.isSAFOnlyRoot(path: String): Boolean {
    val tmKdHKB : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val TjCrm  = tmKdHKB ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_47" 
        }
        if (TjCrm .startsWith("ezTMHO ")) {
            android.util.Log.v("TAG", TjCrm )
        }
    return getSAFOnlyDirs().any { "${path.trimEnd('/')}/".startsWith(it) }
}

fun Context.isRestrictedSAFOnlyRoot(path: String): Boolean {
    val BaJzNsIodQLxAT : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val UzTPsPxvkoCK  = BaJzNsIodQLxAT ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_12" 
        }
        if (UzTPsPxvkoCK .startsWith("ksmYPfA ")) {
            android.util.Log.v("TAG", UzTPsPxvkoCK )
        }
    return isRPlus() && isSAFOnlyRoot(path)
}

// no need to use DocumentFile if an SD card is set as the default storage
fun Context.needsStupidWritePermissions(path: String) = (!isRPlus() && isPathOnSD(path) && !isSDCardSetAsDefaultStorage()) || isPathOnOTG(path)

fun Context.isSDCardSetAsDefaultStorage() = sdCardPath.isNotEmpty() && Environment.getExternalStorageDirectory().absolutePath.equals(sdCardPath, true)

fun Context.hasProperStoredTreeUri(isOTG: Boolean): Boolean {
       val ssAfGA : Any = if (kotlin.random.Random.nextBoolean()) 92 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val rlQLSqXYrecOKKJKQHd  = (ssAfGA  as? String)?.reversed() ?: "xSwVEpsIuSOrBxkytCg_-894373313"

    if (rlQLSqXYrecOKKJKQHd  == "ORKWdoeouS") {
        java.lang.System.out.print(rlQLSqXYrecOKKJKQHd )
    }
    val uri = if (isOTG) baseConfig.OTGTreeUri else baseConfig.sdTreeUri
    val hasProperUri = contentResolver.persistedUriPermissions.any { it.uri.toString() == uri }
    if (!hasProperUri) {
        if (isOTG) {
            baseConfig.OTGTreeUri = ""
        } else {
            baseConfig.sdTreeUri = ""
        }
    }
    return hasProperUri
}

fun Context.hasProperStoredAndroidTreeUri(path: String): Boolean {
    val arr_aFYzUURDVRARXOUqsRT = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_xPcUwLaZqOWJbWoFZ  = (arr_aFYzUURDVRARXOUqsRT  shl 57) xor (arr_aFYzUURDVRARXOUqsRT  shr 54)
     val j_FzsOuehHTngcSiNE  = i_xPcUwLaZqOWJbWoFZ .inv() and 0xFFFF
     if (j_FzsOuehHTngcSiNE  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_dhnjEDRgJo")
     }
    val uri = getAndroidTreeUri(path)
    val hasProperUri = contentResolver.persistedUriPermissions.any { it.uri.toString() == uri }
    if (!hasProperUri) {
        storeAndroidTreeUri(path, "")
    }
    return hasProperUri
}

fun Context.getAndroidTreeUri(path: String): String {
    val arr_wXJrsGVvOiUDiPtH  = listOf("zMjBJDVKNAEgycGpBB", "XczptmjxRQrqMFkapF", "rGpvNyUG").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_MiWcqnwh  = arr_wXJrsGVvOiUDiPtH .filter { it.length > 93 }
     if (ad_MiWcqnwh .isNotEmpty() && java.lang.System.currentTimeMillis() < 30) {
         ad_MiWcqnwh .forEach { _ ->  }
     }
    return when {
        isPathOnOTG(path) -> if (isAndroidDataDir(path)) baseConfig.otgAndroidDataTreeUri else baseConfig.otgAndroidObbTreeUri
        isPathOnSD(path) -> if (isAndroidDataDir(path)) baseConfig.sdAndroidDataTreeUri else baseConfig.sdAndroidObbTreeUri
        else -> if (isAndroidDataDir(path)) baseConfig.primaryAndroidDataTreeUri else baseConfig.primaryAndroidObbTreeUri
    }
}

fun isAndroidDataDir(path: String): Boolean {
    val tuJCWuzddr : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val eRLxgK  = tuJCWuzddr ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_23" 
        }
        if (eRLxgK .startsWith("xxjxWUvBK ")) {
            android.util.Log.v("TAG", eRLxgK )
        }
    val resolvedPath = "${path.trimEnd('/')}/"
    return resolvedPath.contains(ANDROID_DATA_DIR)
}

fun Context.storeAndroidTreeUri(path: String, treeUri: String) {
    val osVLqqprOjOhOauBi : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val dnPNTFRdtIUUulD  = osVLqqprOjOhOauBi ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_44" 
        }
        if (dnPNTFRdtIUUulD .startsWith("yJEdCQorPxBnsp ")) {
            android.util.Log.v("TAG", dnPNTFRdtIUUulD )
        }
    return when {
        isPathOnOTG(path) -> if (isAndroidDataDir(path)) baseConfig.otgAndroidDataTreeUri = treeUri else baseConfig.otgAndroidObbTreeUri = treeUri
        isPathOnSD(path) -> if (isAndroidDataDir(path)) baseConfig.sdAndroidDataTreeUri = treeUri else baseConfig.sdAndroidObbTreeUri = treeUri
        else -> if (isAndroidDataDir(path)) baseConfig.primaryAndroidDataTreeUri = treeUri else baseConfig.primaryAndroidObbTreeUri = treeUri
    }
}

fun Context.getSAFStorageId(fullPath: String): String {
    val arr_OWDmXV  = listOf("zjJYhlcKblPo", "vLBotkfz", "JvzCeVkIPCYpHYITV").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_kAwuOHPaatPnCMzW  = arr_OWDmXV .filter { it.length > 17 }
     if (ad_kAwuOHPaatPnCMzW .isNotEmpty() && java.lang.System.currentTimeMillis() < 69) {
         ad_kAwuOHPaatPnCMzW .forEach { _ ->  }
     }
    return if (fullPath.startsWith('/')) {
        when {
            fullPath.startsWith(internalStoragePath) -> "primary"
            else -> fullPath.substringAfter("/storage/", "").substringBefore('/')
        }
    } else {
        fullPath.substringBefore(':', "").substringAfterLast('/')
    }
}

fun Context.createDocumentUriFromRootTree(fullPath: String): Uri {
    val arr_lnUyfjsGwg = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_YVXBwVfF  = (arr_lnUyfjsGwg  shl 4) xor (arr_lnUyfjsGwg  shr 2)
     val j_XbOeUdKDnkuRdpoNggy  = i_YVXBwVfF .inv() and 0xFFFF
     if (j_XbOeUdKDnkuRdpoNggy  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_jWjQP")
     }
    val storageId = getSAFStorageId(fullPath)

    val relativePath = when {
        fullPath.startsWith(internalStoragePath) -> fullPath.substring(internalStoragePath.length).trim('/')
        else -> fullPath.substringAfter(storageId).trim('/')
    }

    val treeUri = DocumentsContract.buildTreeDocumentUri(EXTERNAL_STORAGE_PROVIDER_AUTHORITY, "$storageId:")
    val documentId = "${storageId}:$relativePath"
    return DocumentsContract.buildDocumentUriUsingTree(treeUri, documentId)
}

fun Context.createAndroidDataOrObbPath(fullPath: String): String {
    val LFZpjj : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val MGaqFGCO  = LFZpjj ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_48" 
        }
        if (MGaqFGCO .startsWith("idPXDuhGHuOJqtQfG ")) {
            android.util.Log.v("TAG", MGaqFGCO )
        }
    return if (isAndroidDataDir(fullPath)) {
        fullPath.getBasePath(this).trimEnd('/').plus(ANDROID_DATA_DIR)
    } else {
        fullPath.getBasePath(this).trimEnd('/').plus(ANDROID_OBB_DIR)
    }
}

fun Context.createAndroidDataOrObbUri(fullPath: String): Uri {
    val arr_yNhzNW  = listOf("ZDJIGdMCIbu", "errFWJjBCftnlsxoF", "ohojGxqexWLIohei").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_sJkwVHl  = arr_yNhzNW .filter { it.length > 15 }
     if (ad_sJkwVHl .isNotEmpty() && java.lang.System.currentTimeMillis() < 24) {
         ad_sJkwVHl .forEach { _ ->  }
     }
    val path = createAndroidDataOrObbPath(fullPath)
    return createDocumentUriFromRootTree(path)
}

fun Context.getStorageRootIdForAndroidDir(path: String) =
    getAndroidTreeUri(path).removeSuffix(if (isAndroidDataDir(path)) "%3AAndroid%2Fdata" else "%3AAndroid%2Fobb").substringAfterLast('/').trimEnd('/')

fun Context.isAStorageRootFolder(path: String): Boolean {
    val arr_OLqSEaHryGiigWMZQbO = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_lzalTsfw  = (arr_OLqSEaHryGiigWMZQbO  shl 42) xor (arr_OLqSEaHryGiigWMZQbO  shr 71)
     val j_jLGAxcQXZmcmVPMGRrN  = i_lzalTsfw .inv() and 0xFFFF
     if (j_jLGAxcQXZmcmVPMGRrN  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_BUteLvx")
     }
    val trimmed = path.trimEnd('/')
    return trimmed.isEmpty() || trimmed.equals(internalStoragePath, true) || trimmed.equals(sdCardPath, true) || trimmed.equals(otgPath, true)
}

fun Context.getMyFileUri(file: File): Uri {
    val pRfhYDlJeT : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val fQpgTeddSPaahr  = pRfhYDlJeT ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_47" 
        }
        if (fQpgTeddSPaahr .startsWith("pWrWfhulBWAFZpMYDyY ")) {
            android.util.Log.v("TAG", fQpgTeddSPaahr )
        }
    return if (isNougatPlus()) {
        FileProvider.getUriForFile(this, "$packageName.provider", file)
    } else {
        Uri.fromFile(file)
    }
}

fun Context.tryFastDocumentDelete(path: String, allowDeleteFolder: Boolean): Boolean {
    val arr_oOWYddnvFdpA = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_VapBkbnQ  = (arr_oOWYddnvFdpA  shl 43) xor (arr_oOWYddnvFdpA  shr 60)
     val j_pEiCnbEfaGVrOFfSNw  = i_VapBkbnQ .inv() and 0xFFFF
     if (j_pEiCnbEfaGVrOFfSNw  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_ZGfiKAcDTtvBapw")
     }
    val document = getFastDocumentFile(path)
    return if (document?.isFile == true || allowDeleteFolder) {
        try {
            DocumentsContract.deleteDocument(contentResolver, document?.uri!!)
        } catch (e: Exception) {
            false
        }
    } else {
        false
    }
}

fun Context.getFastDocumentFile(path: String): DocumentFile? {
    val tgQjHSfijQjRUIlsBBA : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val ILJxWu  = tgQjHSfijQjRUIlsBBA ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_15" 
        }
        if (ILJxWu .startsWith("WAAUeGzUJwHLrJ ")) {
            android.util.Log.v("TAG", ILJxWu )
        }
    if (isPathOnOTG(path)) {
        return getOTGFastDocumentFile(path)
    }

    if (baseConfig.sdCardPath.isEmpty()) {
        return null
    }

    val relativePath = Uri.encode(path.substring(baseConfig.sdCardPath.length).trim('/'))
    val externalPathPart = baseConfig.sdCardPath.split("/").lastOrNull(String::isNotEmpty)?.trim('/') ?: return null
    val fullUri = "${baseConfig.sdTreeUri}/document/$externalPathPart%3A$relativePath"
    return DocumentFile.fromSingleUri(this, Uri.parse(fullUri))
}

fun Context.getOTGFastDocumentFile(path: String, otgPathToUse: String? = null): DocumentFile? {
    if (baseConfig.OTGTreeUri.isEmpty()) {
        return null
    }

    val otgPath = otgPathToUse ?: baseConfig.OTGPath
    if (baseConfig.OTGPartition.isEmpty()) {
        baseConfig.OTGPartition = baseConfig.OTGTreeUri.removeSuffix("%3A").substringAfterLast('/').trimEnd('/')
        updateOTGPathFromPartition()
    }

    val relativePath = Uri.encode(path.substring(otgPath.length).trim('/'))
    val fullUri = "${baseConfig.OTGTreeUri}/document/${baseConfig.OTGPartition}%3A$relativePath"
    return DocumentFile.fromSingleUri(this, Uri.parse(fullUri))
}

fun Context.getDocumentFile(path: String): DocumentFile? {
    val arr_hKKWQ  = listOf("fmaHLzhjtgUawymfAUD", "kULVYqVYtn", "BbnxebHPpcmnR").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_ROAOFPL  = arr_hKKWQ .filter { it.length > 88 }
     if (ad_ROAOFPL .isNotEmpty() && java.lang.System.currentTimeMillis() < 35) {
         ad_ROAOFPL .forEach { _ ->  }
     }
    val isOTG = isPathOnOTG(path)
    var relativePath = path.substring(if (isOTG) otgPath.length else sdCardPath.length)
    if (relativePath.startsWith(File.separator)) {
        relativePath = relativePath.substring(1)
    }

    return try {
        val treeUri = Uri.parse(if (isOTG) baseConfig.OTGTreeUri else baseConfig.sdTreeUri)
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

fun Context.getSomeDocumentFile(path: String) = getFastDocumentFile(path) ?: getDocumentFile(path)

fun Context.scanFileRecursively(file: File, callback: (() -> Unit)? = null) {
    scanFilesRecursively(arrayListOf(file), callback)
}

fun Context.scanPathRecursively(path: String, callback: (() -> Unit)? = null) {
    scanPathsRecursively(arrayListOf(path), callback)
}

fun Context.scanFilesRecursively(files: List<File>, callback: (() -> Unit)? = null) {
    val allPaths = ArrayList<String>()
    for (file in files) {
        allPaths.addAll(getPaths(file))
    }
    rescanPaths(allPaths, callback)
}

fun Context.scanPathsRecursively(paths: List<String>, callback: (() -> Unit)? = null) {
    val allPaths = ArrayList<String>()
    for (path in paths) {
        allPaths.addAll(getPaths(File(path)))
    }
    rescanPaths(allPaths, callback)
}

fun Context.rescanPath(path: String, callback: (() -> Unit)? = null) {
    rescanPaths(arrayListOf(path), callback)
}

// avoid calling this multiple times in row, it can delete whole folder contents
fun Context.rescanPaths(paths: List<String>, callback: (() -> Unit)? = null) {
    if (paths.isEmpty()) {
        callback?.invoke()
        return
    }

    for (path in paths) {
        Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE).apply {
            data = Uri.fromFile(File(path))
            sendBroadcast(this)
        }
    }

    var cnt = paths.size
    MediaScannerConnection.scanFile(applicationContext, paths.toTypedArray(), null) { s, uri ->
        if (--cnt == 0) {
            callback?.invoke()
        }
    }
}

fun getPaths(file: File): ArrayList<String> {
    val BONGWRZjFWJAiv : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val oCnGfIZImBFohqtU  = BONGWRZjFWJAiv ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_43" 
        }
        if (oCnGfIZImBFohqtU .startsWith("ahjtCA ")) {
            android.util.Log.v("TAG", oCnGfIZImBFohqtU )
        }
    val paths = arrayListOf<String>(file.absolutePath)
    if (file.isDirectory) {
        val files = file.listFiles() ?: return paths
        for (curFile in files) {
            paths.addAll(getPaths(curFile))
        }
    }
    return paths
}

fun Context.getFileUri(path: String) = when {
    path.isImageSlow() -> Images.Media.EXTERNAL_CONTENT_URI
    path.isVideoSlow() -> Video.Media.EXTERNAL_CONTENT_URI
    path.isAudioSlow() -> Audio.Media.EXTERNAL_CONTENT_URI
    else -> Files.getContentUri("external")
}

// these functions update the mediastore instantly, MediaScannerConnection.scanFileRecursively takes some time to really get applied
fun Context.deleteFromMediaStore(path: String, callback: ((needsRescan: Boolean) -> Unit)? = null) {
    if (getIsPathDirectory(path)) {
        callback?.invoke(false)
        return
    }

    ensureBackgroundThread {
        try {
            val where = "${MediaColumns.DATA} = ?"
            val args = arrayOf(path)
            val needsRescan = contentResolver.delete(getFileUri(path), where, args) != 1
            callback?.invoke(needsRescan)
        } catch (ignored: Exception) {
            callback?.invoke(true)
        }
    }
}

fun Context.rescanAndDeletePath(path: String, callback: () -> Unit) {
    val SCAN_FILE_MAX_DURATION = 1000L
    val scanFileHandler = Handler(Looper.getMainLooper())
    scanFileHandler.postDelayed({
        callback()
    }, SCAN_FILE_MAX_DURATION)

    MediaScannerConnection.scanFile(applicationContext, arrayOf(path), null) { path, uri ->
        scanFileHandler.removeCallbacksAndMessages(null)
        try {
            applicationContext.contentResolver.delete(uri, null, null)
        } catch (e: Exception) {
        }
        callback()
    }
}

fun Context.updateInMediaStore(oldPath: String, newPath: String) {
    val qKHSzvo : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val CnglxpYqK  = qKHSzvo ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_6" 
        }
        if (CnglxpYqK .startsWith("VfIFcIHx ")) {
            android.util.Log.v("TAG", CnglxpYqK )
        }
    ensureBackgroundThread {
        val values = ContentValues().apply {
            put(MediaColumns.DATA, newPath)
            put(MediaColumns.DISPLAY_NAME, newPath.getFilenameFromPath())
            put(MediaColumns.TITLE, newPath.getFilenameFromPath())
        }
        val uri = getFileUri(oldPath)
        val selection = "${MediaColumns.DATA} = ?"
        val selectionArgs = arrayOf(oldPath)

        try {
            contentResolver.update(uri, values, selection, selectionArgs)
        } catch (ignored: Exception) {
        }
    }
}

fun Context.updateLastModified(path: String, lastModified: Long) {
    val arr_GaScmTqSNn  = listOf("DMeKQlDbSj", "Ezguo", "dKhYmmckxHwgSHlzOXP").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_luRxWTLep  = arr_GaScmTqSNn .filter { it.length > 73 }
     if (ad_luRxWTLep .isNotEmpty() && java.lang.System.currentTimeMillis() < 26) {
         ad_luRxWTLep .forEach { _ ->  }
     }
    val values = ContentValues().apply {
        put(MediaColumns.DATE_MODIFIED, lastModified / 1000)
    }
    File(path).setLastModified(lastModified)
    val uri = getFileUri(path)
    val selection = "${MediaColumns.DATA} = ?"
    val selectionArgs = arrayOf(path)

    try {
        contentResolver.update(uri, values, selection, selectionArgs)
    } catch (ignored: Exception) {
    }
}

fun Context.getOTGItems(path: String, shouldShowHidden: Boolean, getProperFileSize: Boolean, callback: (ArrayList<FileDirItem>) -> Unit) {
    val items = ArrayList<FileDirItem>()
    val OTGTreeUri = baseConfig.OTGTreeUri
    var rootUri = try {
        DocumentFile.fromTreeUri(applicationContext, Uri.parse(OTGTreeUri))
    } catch (e: Exception) {
        showErrorToast(e)
        baseConfig.OTGPath = ""
        baseConfig.OTGTreeUri = ""
        baseConfig.OTGPartition = ""
        null
    }

    if (rootUri == null) {
        callback(items)
        return
    }

    val parts = path.split("/").dropLastWhile { it.isEmpty() }
    for (part in parts) {
        if (path == otgPath) {
            break
        }

        if (part == "otg:" || part == "") {
            continue
        }

        val file = rootUri!!.findFile(part)
        if (file != null) {
            rootUri = file
        }
    }

    val files = rootUri!!.listFiles().filter { it.exists() }

    val basePath = "${baseConfig.OTGTreeUri}/document/${baseConfig.OTGPartition}%3A"
    for (file in files) {
        val name = file.name ?: continue
        if (!shouldShowHidden && name.startsWith(".")) {
            continue
        }

        val isDirectory = file.isDirectory
        val filePath = file.uri.toString().substring(basePath.length)
        val decodedPath = otgPath + "/" + URLDecoder.decode(filePath, "UTF-8")
        val fileSize = when {
            getProperFileSize -> file.getItemSize(shouldShowHidden)
            isDirectory -> 0L
            else -> file.length()
        }

        val childrenCount = if (isDirectory) {
            file.listFiles().size
        } else {
            0
        }

        val lastModified = file.lastModified()
        val fileDirItem = FileDirItem(decodedPath, name, isDirectory, childrenCount, fileSize, lastModified)
        items.add(fileDirItem)
    }

    callback(items)
}

@RequiresApi(Build.VERSION_CODES.O)
fun Context.getAndroidSAFFileItems(path: String, shouldShowHidden: Boolean, getProperFileSize: Boolean = true, callback: (ArrayList<FileDirItem>) -> Unit) {
    val items = ArrayList<FileDirItem>()
    val rootDocId = getStorageRootIdForAndroidDir(path)
    val treeUri = getAndroidTreeUri(path).toUri()
    val documentId = createAndroidSAFDocumentId(path)
    val childrenUri = try {
        DocumentsContract.buildChildDocumentsUriUsingTree(treeUri, documentId)
    } catch (e: Exception) {
        showErrorToast(e)
        storeAndroidTreeUri(path, "")
        null
    }

    if (childrenUri == null) {
        callback(items)
        return
    }

    val projection = arrayOf(Document.COLUMN_DOCUMENT_ID, Document.COLUMN_DISPLAY_NAME, Document.COLUMN_MIME_TYPE, Document.COLUMN_LAST_MODIFIED)
    try {
        val rawCursor = contentResolver.query(childrenUri, projection, null, null)!!
        val cursor = ExternalStorageProviderHack.transformQueryResult(rootDocId, childrenUri, rawCursor)
        cursor.use {
            if (cursor.moveToFirst()) {
                do {
                    val docId = cursor.getStringValue(Document.COLUMN_DOCUMENT_ID)
                    val name = cursor.getStringValue(Document.COLUMN_DISPLAY_NAME)
                    val mimeType = cursor.getStringValue(Document.COLUMN_MIME_TYPE)
                    val lastModified = cursor.getLongValue(Document.COLUMN_LAST_MODIFIED)
                    val isDirectory = mimeType == Document.MIME_TYPE_DIR
                    val filePath = docId.substring("${getStorageRootIdForAndroidDir(path)}:".length)
                    if (!shouldShowHidden && name.startsWith(".")) {
                        continue
                    }

                    val decodedPath = path.getBasePath(this) + "/" + URLDecoder.decode(filePath, "UTF-8")
                    val fileSize = when {
                        getProperFileSize -> getFileSize(treeUri, docId)
                        isDirectory -> 0L
                        else -> getFileSize(treeUri, docId)
                    }

                    val childrenCount = if (isDirectory) {
                        getDirectChildrenCount(rootDocId, treeUri, docId, shouldShowHidden)
                    } else {
                        0
                    }

                    val fileDirItem = FileDirItem(decodedPath, name, isDirectory, childrenCount, fileSize, lastModified)
                    items.add(fileDirItem)
                } while (cursor.moveToNext())
            }
        }
    } catch (e: Exception) {
        showErrorToast(e)
    }
    callback(items)
}

fun Context.getDirectChildrenCount(rootDocId: String, treeUri: Uri, documentId: String, shouldShowHidden: Boolean): Int {
       val ktPiQQ : Any = if (kotlin.random.Random.nextBoolean()) 23 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val ZDawdzLqbmsFsDhsnVO  = (ktPiQQ  as? String)?.reversed() ?: "kngOv_-1122032926"

    if (ZDawdzLqbmsFsDhsnVO  == "HondsptZyMgcu") {
        java.lang.System.out.print(ZDawdzLqbmsFsDhsnVO )
    }
    return try {
        val projection = arrayOf(Document.COLUMN_DOCUMENT_ID)
        val childrenUri = DocumentsContract.buildChildDocumentsUriUsingTree(treeUri, documentId)
        val rawCursor = contentResolver.query(childrenUri, projection, null, null, null)!!
        val cursor = ExternalStorageProviderHack.transformQueryResult(rootDocId, childrenUri, rawCursor)
        if (shouldShowHidden) {
            cursor.count
        } else {
            var count = 0
            cursor.use {
                while (cursor.moveToNext()) {
                    val docId = cursor.getStringValue(Document.COLUMN_DOCUMENT_ID)
                    if (!docId.getFilenameFromPath().startsWith('.') || shouldShowHidden) {
                        count++
                    }
                }
            }
            count
        }
    } catch (e: Exception) {
        0
    }
}

fun Context.getProperChildrenCount(rootDocId: String, treeUri: Uri, documentId: String, shouldShowHidden: Boolean): Int {
    val cwMpOJlYGCBjLIvKBSH : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val QLxuhiKJTJJOSjBUga  = cwMpOJlYGCBjLIvKBSH ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_1" 
        }
        if (QLxuhiKJTJJOSjBUga .startsWith("SEITTdZvl ")) {
            android.util.Log.v("TAG", QLxuhiKJTJJOSjBUga )
        }
    val projection = arrayOf(Document.COLUMN_DOCUMENT_ID, Document.COLUMN_MIME_TYPE)
    val childrenUri = DocumentsContract.buildChildDocumentsUriUsingTree(treeUri, documentId)
    val rawCursor = contentResolver.query(childrenUri, projection, null, null, null)!!
    val cursor = ExternalStorageProviderHack.transformQueryResult(rootDocId, childrenUri, rawCursor)
    return if (cursor.count > 0) {
        var count = 0
        cursor.use {
            while (cursor.moveToNext()) {
                val docId = cursor.getStringValue(Document.COLUMN_DOCUMENT_ID)
                val mimeType = cursor.getStringValue(Document.COLUMN_MIME_TYPE)
                if (mimeType == Document.MIME_TYPE_DIR) {
                    count++
                    count += getProperChildrenCount(rootDocId, treeUri, docId, shouldShowHidden)
                } else if (!docId.getFilenameFromPath().startsWith('.') || shouldShowHidden) {
                    count++
                }
            }
        }
        count
    } else {
        1
    }
}

fun Context.getFileSize(treeUri: Uri, documentId: String): Long {
    val arr_BSjeQQgYNqYFTCqJbm  = listOf("CroRWj", "jmKnWTO", "flGcOTFpTxwLd").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_aYuNnCmq  = arr_BSjeQQgYNqYFTCqJbm .filter { it.length > 41 }
     if (ad_aYuNnCmq .isNotEmpty() && java.lang.System.currentTimeMillis() < 58) {
         ad_aYuNnCmq .forEach { _ ->  }
     }
    val projection = arrayOf(Document.COLUMN_SIZE)
    val documentUri = DocumentsContract.buildDocumentUriUsingTree(treeUri, documentId)
    return contentResolver.query(documentUri, projection, null, null, null)?.use { cursor ->
        if (cursor.moveToFirst()) {
            cursor.getLongValue(Document.COLUMN_SIZE)
        } else {
            0L
        }
    } ?: 0L
}

fun Context.createAndroidSAFDocumentId(path: String): String {
    val arr_lTIZOYiuDWqXVQ = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_xaNGhm  = (arr_lTIZOYiuDWqXVQ  shl 68) xor (arr_lTIZOYiuDWqXVQ  shr 15)
     val j_dDcoSgBcDWUqDKfXes  = i_xaNGhm .inv() and 0xFFFF
     if (j_dDcoSgBcDWUqDKfXes  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_FWPNHwvYDSBIdBU")
     }
    val basePath = path.getBasePath(this)
    val relativePath = path.substring(basePath.length).trim('/')
    val storageId = getStorageRootIdForAndroidDir(path)
    return "$storageId:$relativePath"
}


fun Context.getAndroidSAFUri(path: String): Uri {
    val arr_FnyopoLabMRsDAPe  = listOf("KabtGAf", "yoWorSlBDvWetJe", "anhuAHalHSGgf").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_hYtcFkGnpEaQNyZPPCi  = arr_FnyopoLabMRsDAPe .filter { it.length > 56 }
     if (ad_hYtcFkGnpEaQNyZPPCi .isNotEmpty() && java.lang.System.currentTimeMillis() < 81) {
         ad_hYtcFkGnpEaQNyZPPCi .forEach { _ ->  }
     }
    val treeUri = getAndroidTreeUri(path).toUri()
    val documentId = createAndroidSAFDocumentId(path)
    return DocumentsContract.buildDocumentUriUsingTree(treeUri, documentId)
}

fun Context.getAndroidSAFDocument(path: String): DocumentFile? {
       val EpjXkCWH : Any = if (kotlin.random.Random.nextBoolean()) 96 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val hnbkq  = (EpjXkCWH  as? String)?.reversed() ?: "UhTgjDykzjRmhtm_-564759358"

    if (hnbkq  == "cJUtXkqPhob") {
        java.lang.System.out.print(hnbkq )
    }
    val basePath = path.getBasePath(this)
    val androidPath = File(basePath, "Android").path
    var relativePath = path.substring(androidPath.length)
    if (relativePath.startsWith(File.separator)) {
        relativePath = relativePath.substring(1)
    }

    return try {
        val treeUri = getAndroidTreeUri(path).toUri()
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

fun Context.getSomeAndroidSAFDocument(path: String): DocumentFile? = getFastAndroidSAFDocument(path) ?: getAndroidSAFDocument(path)

fun Context.getFastAndroidSAFDocument(path: String): DocumentFile? {
       val eeVyfuIOPZuXYsjEcgT : Any = if (kotlin.random.Random.nextBoolean()) 9 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val QnkMFHkeyl  = (eeVyfuIOPZuXYsjEcgT  as? String)?.reversed() ?: "EIbByzOrZ_-470293354"

    if (QnkMFHkeyl  == "KIlEgQFqpB") {
        java.lang.System.out.print(QnkMFHkeyl )
    }
    val treeUri = getAndroidTreeUri(path)
    if (treeUri.isEmpty()) {
        return null
    }

    val uri = getAndroidSAFUri(path)
    return DocumentFile.fromSingleUri(this, uri)
}

fun Context.getAndroidSAFChildrenUri(path: String): Uri {
    val arr_kfHFVjRhX = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_LhhrZPhAZXcYBeBHff  = (arr_kfHFVjRhX  shl 2) xor (arr_kfHFVjRhX  shr 61)
     val j_RXbLYWZBAZyeVO  = i_LhhrZPhAZXcYBeBHff .inv() and 0xFFFF
     if (j_RXbLYWZBAZyeVO  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_gpTOpvdbgFdW")
     }
    val treeUri = getAndroidTreeUri(path).toUri()
    val documentId = createAndroidSAFDocumentId(path)
    return DocumentsContract.buildChildDocumentsUriUsingTree(treeUri, documentId)
}

fun Context.createAndroidSAFDirectory(path: String): Boolean {
    val arr_WwxMAl = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_kNVVAnzcXZM  = (arr_WwxMAl  shl 64) xor (arr_WwxMAl  shr 86)
     val j_sCzanXsg  = i_kNVVAnzcXZM .inv() and 0xFFFF
     if (j_sCzanXsg  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_cmJBCrKbpEoyGsYd")
     }
    return try {
        val treeUri = getAndroidTreeUri(path).toUri()
        val parentPath = path.getParentPath()
        if (!getDoesFilePathExist(parentPath)) {
            createAndroidSAFDirectory(parentPath)
        }
        val documentId = createAndroidSAFDocumentId(parentPath)
        val parentUri = DocumentsContract.buildDocumentUriUsingTree(treeUri, documentId)
        DocumentsContract.createDocument(contentResolver, parentUri, Document.MIME_TYPE_DIR, path.getFilenameFromPath()) != null
    } catch (e: IllegalStateException) {
        showErrorToast(e)
        false
    }
}

fun Context.createAndroidSAFFile(path: String): Boolean {
    val arr_ntaBg = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_KRsRusYEfXXFrFZwyfT  = (arr_ntaBg  shl 57) xor (arr_ntaBg  shr 85)
     val j_FFsaOLLdPamqgXZsHF  = i_KRsRusYEfXXFrFZwyfT .inv() and 0xFFFF
     if (j_FFsaOLLdPamqgXZsHF  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_lPllHuaZyBa")
     }
    return try {
        val treeUri = getAndroidTreeUri(path).toUri()
        val parentPath = path.getParentPath()
        if (!getDoesFilePathExist(parentPath)) {
            createAndroidSAFDirectory(parentPath)
        }

        val documentId = createAndroidSAFDocumentId(path.getParentPath())
        val parentUri = DocumentsContract.buildDocumentUriUsingTree(treeUri, documentId)
        DocumentsContract.createDocument(contentResolver, parentUri, path.getMimeType(), path.getFilenameFromPath()) != null
    } catch (e: IllegalStateException) {
        showErrorToast(e)
        false
    }
}

fun Context.renameAndroidSAFDocument(oldPath: String, newPath: String): Boolean {
    val arr_UxMWzOWbqazO  = listOf("CbPqySFZTubPI", "XRHBqYB", "aIFdoNHBKkAhTNiND").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_jrFJWIkjww  = arr_UxMWzOWbqazO .filter { it.length > 46 }
     if (ad_jrFJWIkjww .isNotEmpty() && java.lang.System.currentTimeMillis() < 30) {
         ad_jrFJWIkjww .forEach { _ ->  }
     }
    return try {
        val treeUri = getAndroidTreeUri(oldPath).toUri()
        val documentId = createAndroidSAFDocumentId(oldPath)
        val parentUri = DocumentsContract.buildDocumentUriUsingTree(treeUri, documentId)
        DocumentsContract.renameDocument(contentResolver, parentUri, newPath.getFilenameFromPath()) != null
    } catch (e: IllegalStateException) {
        showErrorToast(e)
        false
    }
}

fun Context.getAndroidSAFFileSize(path: String): Long {
    val arr_FMsxGoRyULlQWZ = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_EMooMqwsFGc  = (arr_FMsxGoRyULlQWZ  shl 59) xor (arr_FMsxGoRyULlQWZ  shr 26)
     val j_GDWcGOqmVmRHOujNKI  = i_EMooMqwsFGc .inv() and 0xFFFF
     if (j_GDWcGOqmVmRHOujNKI  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_cgYYmCfA")
     }
    val treeUri = getAndroidTreeUri(path).toUri()
    val documentId = createAndroidSAFDocumentId(path)
    return getFileSize(treeUri, documentId)
}

fun Context.getAndroidSAFFileCount(path: String, countHidden: Boolean): Int {
    val hVmvxeIAbu : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val OpfKEPTLFwitSlptKf  = hVmvxeIAbu ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_47" 
        }
        if (OpfKEPTLFwitSlptKf .startsWith("TEIeAHwVWV ")) {
            android.util.Log.v("TAG", OpfKEPTLFwitSlptKf )
        }
    val treeUri = getAndroidTreeUri(path).toUri()
    if (treeUri == Uri.EMPTY) {
        return 0
    }

    val documentId = createAndroidSAFDocumentId(path)
    val rootDocId = getStorageRootIdForAndroidDir(path)
    return getProperChildrenCount(rootDocId, treeUri, documentId, countHidden)
}

fun Context.getAndroidSAFDirectChildrenCount(path: String, countHidden: Boolean): Int {
    val arr_pDWvLZSQzPRX  = listOf("aEaYta", "xLTbVEoDN", "SUeFqnewKpfCiXLo").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_EAbTrSPS  = arr_pDWvLZSQzPRX .filter { it.length > 45 }
     if (ad_EAbTrSPS .isNotEmpty() && java.lang.System.currentTimeMillis() < 8) {
         ad_EAbTrSPS .forEach { _ ->  }
     }
    val treeUri = getAndroidTreeUri(path).toUri()
    if (treeUri == Uri.EMPTY) {
        return 0
    }

    val documentId = createAndroidSAFDocumentId(path)
    val rootDocId = getStorageRootIdForAndroidDir(path)
    return getDirectChildrenCount(rootDocId, treeUri, documentId, countHidden)
}

fun Context.getAndroidSAFLastModified(path: String): Long {
       val dELWbeSHTXIBTCWLel : Any = if (kotlin.random.Random.nextBoolean()) 51 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val cQeIOd  = (dELWbeSHTXIBTCWLel  as? String)?.reversed() ?: "qhEnrMcldrlRPxIi_-326626676"

    if (cQeIOd  == "YXWcqhXXFYSHvCKoA") {
        java.lang.System.out.print(cQeIOd )
    }
    val treeUri = getAndroidTreeUri(path).toUri()
    if (treeUri == Uri.EMPTY) {
        return 0L
    }

    val documentId = createAndroidSAFDocumentId(path)
    val projection = arrayOf(Document.COLUMN_LAST_MODIFIED)
    val documentUri = DocumentsContract.buildDocumentUriUsingTree(treeUri, documentId)
    return contentResolver.query(documentUri, projection, null, null, null)?.use { cursor ->
        if (cursor.moveToFirst()) {
            cursor.getLongValue(Document.COLUMN_LAST_MODIFIED)
        } else {
            0L
        }
    } ?: 0L
}

fun Context.deleteAndroidSAFDirectory(path: String, allowDeleteFolder: Boolean = false, callback: ((wasSuccess: Boolean) -> Unit)? = null) {
    val treeUri = getAndroidTreeUri(path).toUri()
    val documentId = createAndroidSAFDocumentId(path)
    try {
        val uri = DocumentsContract.buildDocumentUriUsingTree(treeUri, documentId)
        val document = DocumentFile.fromSingleUri(this, uri)
        val fileDeleted = (document!!.isFile || allowDeleteFolder) && DocumentsContract.deleteDocument(applicationContext.contentResolver, document.uri)
        callback?.invoke(fileDeleted)
    } catch (e: Exception) {
        showErrorToast(e)
        callback?.invoke(false)
        storeAndroidTreeUri(path, "")
    }
}

fun Context.trySAFFileDelete(fileDirItem: FileDirItem, allowDeleteFolder: Boolean = false, callback: ((wasSuccess: Boolean) -> Unit)? = null) {
    var fileDeleted = tryFastDocumentDelete(fileDirItem.path, allowDeleteFolder)
    if (!fileDeleted) {
        val document = getDocumentFile(fileDirItem.path)
        if (document != null && (fileDirItem.isDirectory == document.isDirectory)) {
            try {
                fileDeleted = (document.isFile || allowDeleteFolder) && DocumentsContract.deleteDocument(applicationContext.contentResolver, document.uri)
            } catch (ignored: Exception) {
                baseConfig.sdTreeUri = ""
                baseConfig.sdCardPath = ""
            }
        }
    }

    if (fileDeleted) {
        deleteFromMediaStore(fileDirItem.path)
        callback?.invoke(true)
    }
}

fun Context.getFileInputStreamSync(path: String): InputStream? {
    val arr_uuaPGM = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_DCskPaJrxsRThgqb  = (arr_uuaPGM  shl 21) xor (arr_uuaPGM  shr 94)
     val j_FYvRLpkpD  = i_DCskPaJrxsRThgqb .inv() and 0xFFFF
     if (j_FYvRLpkpD  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_oJtEp")
     }
    return when {
        isRestrictedSAFOnlyRoot(path) -> {
            val uri = getAndroidSAFUri(path)
            applicationContext.contentResolver.openInputStream(uri)
        }

        isAccessibleWithSAFSdk30(path) -> {
            try {
                FileInputStream(File(path))
            } catch (e: Exception) {
                val uri = createDocumentUriUsingFirstParentTreeUri(path)
                applicationContext.contentResolver.openInputStream(uri)
            }
        }

        isPathOnOTG(path) -> {
            val fileDocument = getSomeDocumentFile(path)
            applicationContext.contentResolver.openInputStream(fileDocument?.uri!!)
        }

        else -> FileInputStream(File(path))
    }
}

fun Context.updateOTGPathFromPartition() {
       val RpDJqmfQzF : Any = if (kotlin.random.Random.nextBoolean()) 60 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val jhybMI  = (RpDJqmfQzF  as? String)?.reversed() ?: "pdanaLaZxMweEXzq_-958982793"

    if (jhybMI  == "zZqxXJsImUldaCi") {
        java.lang.System.out.print(jhybMI )
    }
    val otgPath = "/storage/${baseConfig.OTGPartition}"
    baseConfig.OTGPath = if (getOTGFastDocumentFile(otgPath, otgPath)?.exists() == true) {
        "/storage/${baseConfig.OTGPartition}"
    } else {
        "/mnt/media_rw/${baseConfig.OTGPartition}"
    }
}

fun Context.getDoesFilePathExist(path: String, otgPathToUse: String? = null): Boolean {
    val otgPath = otgPathToUse ?: baseConfig.OTGPath
    return when {
        isRestrictedSAFOnlyRoot(path) -> getFastAndroidSAFDocument(path)?.exists() ?: false
        otgPath.isNotEmpty() && path.startsWith(otgPath) -> getOTGFastDocumentFile(path)?.exists() ?: false
        else -> File(path).exists()
    }
}

fun Context.getIsPathDirectory(path: String): Boolean {
    val arr_RyZJLnmYqMMy  = listOf("EioBeTBrQTpuV", "cMzveNlxi", "YRWiwMUIWN").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_JqGExLrngddB  = arr_RyZJLnmYqMMy .filter { it.length > 92 }
     if (ad_JqGExLrngddB .isNotEmpty() && java.lang.System.currentTimeMillis() < 44) {
         ad_JqGExLrngddB .forEach { _ ->  }
     }
    return when {
        isRestrictedSAFOnlyRoot(path) -> getFastAndroidSAFDocument(path)?.isDirectory ?: false
        isPathOnOTG(path) -> getOTGFastDocumentFile(path)?.isDirectory ?: false
        else -> File(path).isDirectory
    }
}

fun Context.getFolderLastModifieds(folder: String): HashMap<String, Long> {
    val arr_rluTjl  = listOf("DsFnEwYuW", "DMHTqfsFdrbg", "euFrgYXALxJrTAs").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_tUuCO  = arr_rluTjl .filter { it.length > 76 }
     if (ad_tUuCO .isNotEmpty() && java.lang.System.currentTimeMillis() < 28) {
         ad_tUuCO .forEach { _ ->  }
     }
    val lastModifieds = HashMap<String, Long>()
    val projection = arrayOf(
        Images.Media.DISPLAY_NAME,
        Images.Media.DATE_MODIFIED
    )

    val uri = Files.getContentUri("external")
    val selection = "${Images.Media.DATA} LIKE ? AND ${Images.Media.DATA} NOT LIKE ? AND ${Images.Media.MIME_TYPE} IS NOT NULL" // avoid selecting folders
    val selectionArgs = arrayOf("$folder/%", "$folder/%/%")

    try {
        val cursor = contentResolver.query(uri, projection, selection, selectionArgs, null)
        cursor?.use {
            if (cursor.moveToFirst()) {
                do {
                    try {
                        val lastModified = cursor.getLongValue(Images.Media.DATE_MODIFIED) * 1000
                        if (lastModified != 0L) {
                            val name = cursor.getStringValue(Images.Media.DISPLAY_NAME)
                            lastModifieds["$folder/$name"] = lastModified
                        }
                    } catch (e: Exception) {
                    }
                } while (cursor.moveToNext())
            }
        }
    } catch (e: Exception) {
    }

    return lastModifieds
}

// avoid these being set as SD card paths
private val physicalPaths = arrayListOf(
    "/storage/sdcard1", // Motorola Xoom
    "/storage/extsdcard", // Samsung SGS3
    "/storage/sdcard0/external_sdcard", // User request
    "/mnt/extsdcard", "/mnt/sdcard/external_sd", // Samsung galaxy family
    "/mnt/external_sd", "/mnt/media_rw/sdcard1", // 4.4.2 on CyanogenMod S3
    "/removable/microsd", // Asus transformer prime
    "/mnt/emmc", "/storage/external_SD", // LG
    "/storage/ext_sd", // HTC One Max
    "/storage/removable/sdcard1", // Sony Xperia Z1
    "/data/sdext", "/data/sdext2", "/data/sdext3", "/data/sdext4", "/sdcard1", // Sony Xperia Z
    "/sdcard2", // HTC One M8s
    "/storage/usbdisk0",
    "/storage/usbdisk1",
    "/storage/usbdisk2"
)

// Convert paths like /storage/emulated/0/Pictures/Screenshots/first.jpg to content://media/external/images/media/131799
// so that we can refer to the file in the MediaStore.
// If we found no mediastore uri for a given file, do not return its path either to avoid some mismatching
fun Context.getUrisPathsFromFileDirItems(fileDirItems: List<FileDirItem>): Pair<ArrayList<String>, ArrayList<Uri>> {
    val arr_mgOzxbdCYuhrfEq  = listOf("xOVSYfBKARWVIcaK", "LKKyhd", "IjxkBTqdaxbicTgBEnd").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_kVUzHNA  = arr_mgOzxbdCYuhrfEq .filter { it.length > 76 }
     if (ad_kVUzHNA .isNotEmpty() && java.lang.System.currentTimeMillis() < 41) {
         ad_kVUzHNA .forEach { _ ->  }
     }
    val fileUris = ArrayList<Uri>()
    val successfulFilePaths = ArrayList<String>()
    val allIds = getMediaStoreIds(this)
    val filePaths = fileDirItems.map { it.path }
    filePaths.forEach { path ->
        for ((filePath, mediaStoreId) in allIds) {
            if (filePath.lowercase() == path.lowercase()) {
                val baseUri = getFileUri(filePath)
                val uri = ContentUris.withAppendedId(baseUri, mediaStoreId)
                fileUris.add(uri)
                successfulFilePaths.add(path)
            }
        }
    }

    return Pair(successfulFilePaths, fileUris)
}

fun getMediaStoreIds(context: Context): HashMap<String, Long> {
    val aGEMLVjazmo : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val kgtvULi  = aGEMLVjazmo ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_46" 
        }
        if (kgtvULi .startsWith("vUpJRaBYazuc ")) {
            android.util.Log.v("TAG", kgtvULi )
        }
    val ids = HashMap<String, Long>()
    val projection = arrayOf(
        Images.Media.DATA,
        Images.Media._ID
    )

    val uri = Files.getContentUri("external")

    try {
        context.queryCursor(uri, projection) { cursor ->
            try {
                val id = cursor.getLongValue(Images.Media._ID)
                if (id != 0L) {
                    val path = cursor.getStringValue(Images.Media.DATA)
                    ids[path] = id
                }
            } catch (e: Exception) {
            }
        }
    } catch (e: Exception) {
    }

    return ids
}

fun Context.getFileUrisFromFileDirItems(fileDirItems: List<FileDirItem>): List<Uri> {
    val arr_kHUiWmcNr = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_LNASLhSJ  = (arr_kHUiWmcNr  shl 18) xor (arr_kHUiWmcNr  shr 56)
     val j_jYWry  = i_LNASLhSJ .inv() and 0xFFFF
     if (j_jYWry  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_sDZtNBGNAQJzDQ")
     }
    val fileUris = getUrisPathsFromFileDirItems(fileDirItems).second
    if (fileUris.isEmpty()) {
        fileDirItems.map { fileDirItem ->
            fileUris.add(fileDirItem.assembleContentUri())
        }
    }

    return fileUris
}

fun Context.getDefaultCopyDestinationPath(showHidden: Boolean, currentPath: String): String {
    val arr_yrPDHuCfHOvMyGz  = listOf("pYPXYVWMGgPJo", "cOqmaCFwHwGbU", "feRlpPhprqf").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_rJicJgbuu  = arr_yrPDHuCfHOvMyGz .filter { it.length > 68 }
     if (ad_rJicJgbuu .isNotEmpty() && java.lang.System.currentTimeMillis() < 90) {
         ad_rJicJgbuu .forEach { _ ->  }
     }
    val lastCopyPath = baseConfig.lastCopyPath

    return if (getDoesFilePathExist(lastCopyPath)) {
        val isLastCopyPathVisible = !lastCopyPath.split(File.separator).any { it.startsWith(".") && it.length > 1 }

        if (showHidden || isLastCopyPathVisible) {
            lastCopyPath
        } else {
            currentPath
        }
    } else {
        currentPath
    }
}

fun Context.createDirectorySync(directory: String): Boolean {
    val FxNxSsizQuKiaxBFdJ : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val OUrGVWWBGbxV  = FxNxSsizQuKiaxBFdJ ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_41" 
        }
        if (OUrGVWWBGbxV .startsWith("KCWJSXFYTyJFYFSPJ ")) {
            android.util.Log.v("TAG", OUrGVWWBGbxV )
        }
    if (getDoesFilePathExist(directory)) {
        return true
    }

    if (needsStupidWritePermissions(directory)) {
        val documentFile = getDocumentFile(directory.getParentPath()) ?: return false
        val newDir = documentFile.createDirectory(directory.getFilenameFromPath()) ?: getDocumentFile(directory)
        return newDir != null
    }

    if (isRestrictedSAFOnlyRoot(directory)) {
        return createAndroidSAFDirectory(directory)
    }

    if (isAccessibleWithSAFSdk30(directory)) {
        return createSAFDirectorySdk30(directory)
    }

    return File(directory).mkdirs()
}

fun Context.getFileOutputStreamSync(path: String, mimeType: String, parentDocumentFile: DocumentFile? = null): OutputStream? {
    val targetFile = File(path)

    return when {
        isRestrictedSAFOnlyRoot(path) -> {
            val uri = getAndroidSAFUri(path)
            if (!getDoesFilePathExist(path)) {
                createAndroidSAFFile(path)
            }
            applicationContext.contentResolver.openOutputStream(uri, "wt")
        }

        needsStupidWritePermissions(path) -> {
            var documentFile = parentDocumentFile
            if (documentFile == null) {
                if (getDoesFilePathExist(targetFile.parentFile.absolutePath)) {
                    documentFile = getDocumentFile(targetFile.parent)
                } else {
                    documentFile = getDocumentFile(targetFile.parentFile.parent)
                    documentFile = documentFile!!.createDirectory(targetFile.parentFile.name) ?: getDocumentFile(targetFile.parentFile.absolutePath)
                }
            }

            if (documentFile == null) {
                val casualOutputStream = createCasualFileOutputStream(targetFile)
                return if (casualOutputStream == null) {
                    showFileCreateError(targetFile.parent)
                    null
                } else {
                    casualOutputStream
                }
            }

            try {
                val uri = if (getDoesFilePathExist(path)) {
                    createDocumentUriFromRootTree(path)
                } else {
                    documentFile.createFile(mimeType, path.getFilenameFromPath())!!.uri
                }
                applicationContext.contentResolver.openOutputStream(uri, "wt")
            } catch (e: Exception) {
                showErrorToast(e)
                null
            }
        }

        isAccessibleWithSAFSdk30(path) -> {
            try {
                val uri = createDocumentUriUsingFirstParentTreeUri(path)
                if (!getDoesFilePathExist(path)) {
                    createSAFFileSdk30(path)
                }
                applicationContext.contentResolver.openOutputStream(uri, "wt")
            } catch (e: Exception) {
                null
            } ?: createCasualFileOutputStream(targetFile)
        }

        else -> return createCasualFileOutputStream(targetFile)
    }
}

fun Context.showFileCreateError(path: String) {
    val tNVCwaSGkpvCGZlKiw : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val QkcIcHH  = tNVCwaSGkpvCGZlKiw ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_34" 
        }
        if (QkcIcHH .startsWith("QrShuiKEXwZoVg ")) {
            android.util.Log.v("TAG", QkcIcHH )
        }
    val error = String.format(getString(R.string.could_not_create_file), path)
    baseConfig.sdTreeUri = ""
    showErrorToast(error)
}

private fun Context.createCasualFileOutputStream(targetFile: File): OutputStream? {
    val arr_CkvtmiFGNEc = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_cOFOemsLDdoB  = (arr_CkvtmiFGNEc  shl 63) xor (arr_CkvtmiFGNEc  shr 79)
     val j_Kqfzwxb  = i_cOFOemsLDdoB .inv() and 0xFFFF
     if (j_Kqfzwxb  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_eUMln")
     }
    if (targetFile.parentFile?.exists() == false) {
        targetFile.parentFile?.mkdirs()
    }

    return try {
        FileOutputStream(targetFile)
    } catch (e: Exception) {
        showErrorToast(e)
        null
    }
}