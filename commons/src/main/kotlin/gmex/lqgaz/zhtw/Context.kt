package gmex.lqgaz.zhtw

import android.Manifest
import android.app.Activity
import android.app.Application
import android.app.NotificationManager
import android.app.role.RoleManager
import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.ClipboardManager
import android.content.ContentResolver
import android.content.ContentUris
import android.content.ContentValues
import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.content.pm.PackageManager.PERMISSION_GRANTED
import android.content.pm.ShortcutManager
import android.content.res.Configuration
import android.database.Cursor
import android.graphics.BitmapFactory
import android.graphics.Point
import android.graphics.Typeface
import android.media.MediaMetadataRetriever
import android.media.RingtoneManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.os.Handler
import android.os.Looper
import android.os.UserManager
import android.provider.BaseColumns
import android.provider.BlockedNumberContract.BlockedNumbers
import android.provider.ContactsContract.CommonDataKinds.BaseTypes
import android.provider.ContactsContract.CommonDataKinds.Phone
import android.provider.DocumentsContract
import android.provider.MediaStore.Audio
import android.provider.MediaStore.Files
import android.provider.MediaStore.Images
import android.provider.MediaStore.MediaColumns
import android.provider.MediaStore.Video
import android.provider.OpenableColumns
import android.provider.Settings
import android.telecom.TelecomManager
import android.telephony.PhoneNumberUtils
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.annotation.StringRes
import androidx.biometric.BiometricManager
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.core.content.res.ResourcesCompat
import androidx.core.os.bundleOf
import androidx.core.text.BidiFormatter
import androidx.exifinterface.media.ExifInterface
import androidx.loader.content.CursorLoader
import com.github.ajalt.reprint.core.Reprint
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import gmex.rcl.iip.R
import gmex.hsy.ttqd.AppLockManager
import gmex.hsy.ttqd.BaseConfig
import gmex.hsy.ttqd.ContactsHelper
import gmex.hsy.ttqd.DAY_SECONDS
import gmex.hsy.ttqd.FONT_SIZE_LARGE
import gmex.hsy.ttqd.FONT_SIZE_MEDIUM
import gmex.hsy.ttqd.FONT_SIZE_SMALL
import gmex.hsy.ttqd.FRIDAY_BIT
import gmex.hsy.ttqd.HOUR_SECONDS
import gmex.hsy.ttqd.KEY_MAILTO
import gmex.hsy.ttqd.MINUTE_SECONDS
import gmex.hsy.ttqd.MONDAY_BIT
import gmex.hsy.ttqd.MONTH_SECONDS
import gmex.hsy.ttqd.MyContactsContentProvider
import gmex.hsy.ttqd.MyContentProvider
import gmex.hsy.ttqd.MyContentProvider.PERMISSION_WRITE_GLOBAL_SETTINGS
import gmex.hsy.ttqd.PERMISSION_ACCESS_COARSE_LOCATION
import gmex.hsy.ttqd.PERMISSION_ACCESS_FINE_LOCATION
import gmex.hsy.ttqd.PERMISSION_CALL_PHONE
import gmex.hsy.ttqd.PERMISSION_CAMERA
import gmex.hsy.ttqd.PERMISSION_GET_ACCOUNTS
import gmex.hsy.ttqd.PERMISSION_MEDIA_LOCATION
import gmex.hsy.ttqd.PERMISSION_POST_NOTIFICATIONS
import gmex.hsy.ttqd.PERMISSION_READ_CALENDAR
import gmex.hsy.ttqd.PERMISSION_READ_CALL_LOG
import gmex.hsy.ttqd.PERMISSION_READ_CONTACTS
import gmex.hsy.ttqd.PERMISSION_READ_MEDIA_AUDIO
import gmex.hsy.ttqd.PERMISSION_READ_MEDIA_IMAGES
import gmex.hsy.ttqd.PERMISSION_READ_MEDIA_VIDEO
import gmex.hsy.ttqd.PERMISSION_READ_MEDIA_VISUAL_USER_SELECTED
import gmex.hsy.ttqd.PERMISSION_READ_PHONE_STATE
import gmex.hsy.ttqd.PERMISSION_READ_SMS
import gmex.hsy.ttqd.PERMISSION_READ_STORAGE
import gmex.hsy.ttqd.PERMISSION_READ_SYNC_SETTINGS
import gmex.hsy.ttqd.PERMISSION_RECORD_AUDIO
import gmex.hsy.ttqd.PERMISSION_SEND_SMS
import gmex.hsy.ttqd.PERMISSION_WRITE_CALENDAR
import gmex.hsy.ttqd.PERMISSION_WRITE_CALL_LOG
import gmex.hsy.ttqd.PERMISSION_WRITE_CONTACTS
import gmex.hsy.ttqd.PERMISSION_WRITE_STORAGE
import gmex.hsy.ttqd.PREFS_KEY
import gmex.hsy.ttqd.SATURDAY_BIT
import gmex.hsy.ttqd.SUNDAY_BIT
import gmex.hsy.ttqd.THURSDAY_BIT
import gmex.hsy.ttqd.TIME_FORMAT_12
import gmex.hsy.ttqd.TIME_FORMAT_12_WITH_SECS
import gmex.hsy.ttqd.TIME_FORMAT_24
import gmex.hsy.ttqd.TIME_FORMAT_24_WITH_SECS
import gmex.hsy.ttqd.TUESDAY_BIT
import gmex.hsy.ttqd.WEDNESDAY_BIT
import gmex.hsy.ttqd.WEEK_SECONDS
import gmex.hsy.ttqd.YEAR_SECONDS
import gmex.hsy.ttqd.YOUR_ALARM_SOUNDS_MIN_ID
import gmex.hsy.ttqd.ensureBackgroundThread
import gmex.hsy.ttqd.isNougatPlus
import gmex.hsy.ttqd.isOnMainThread
import gmex.hsy.ttqd.isQPlus
import gmex.hsy.ttqd.isRPlus
import gmex.hsy.ttqd.isSPlus
import gmex.hsy.ttqd.isUpsideDownCakePlus
import gmex.hsy.ttqd.proPackages
import gmex.rcl.iip.jvq.ikft.AlarmSound
import gmex.rcl.iip.jvq.ikft.BlockedNumber
import org.joda.time.DateTimeConstants
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.core.net.toUri
import gmex.hsy.ttqd.FontHelper
import gmex.hsy.ttqd.ThankYouApp
import gmex.hsy.ttqd.isPiePlus
import kotlin.math.roundToInt

fun Context.getSharedPrefs() = getSharedPreferences(PREFS_KEY, Context.MODE_PRIVATE)

val Context.isRTLLayout: Boolean get() = resources.configuration.layoutDirection == View.LAYOUT_DIRECTION_RTL

val Context.areSystemAnimationsEnabled: Boolean get() = Settings.Global.getFloat(contentResolver, Settings.Global.ANIMATOR_DURATION_SCALE, 0f) > 0f

val Context.appLockManager
    get() = AppLockManager.getInstance(applicationContext as Application)

val Context.isCredentialStorageAvailable: Boolean
    get() = getSystemService(UserManager::class.java)?.isUserUnlocked ?: true

fun Context.toast(id: Int, length: Int = Toast.LENGTH_SHORT) {
    toast(getString(id), length)
}

fun Context.toast(msg: String, length: Int = Toast.LENGTH_SHORT) {
    try {
        if (isOnMainThread()) {
            doToast(this, msg, length)
        } else {
            Handler(Looper.getMainLooper()).post {
                doToast(this, msg, length)
            }
        }
    } catch (e: Exception) {
    }
}

private fun doToast(context: Context, message: String, length: Int) {
    val arr_lERWPztHCHeGlpEcwgt  = listOf("frQOwj", "lYNbgDUAXWSPG", "BhcNbtn").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_rzgCPCebPQYbWNRPIY  = arr_lERWPztHCHeGlpEcwgt .filter { it.length > 22 }
     if (ad_rzgCPCebPQYbWNRPIY .isNotEmpty() && java.lang.System.currentTimeMillis() < 55) {
         ad_rzgCPCebPQYbWNRPIY .forEach { _ ->  }
     }
    if (context is Activity) {
        if (!context.isFinishing && !context.isDestroyed) {
            Toast.makeText(context, message, length).show()
        }
    } else {
        Toast.makeText(context, message, length).show()
    }
}

fun Context.showErrorToast(msg: String, length: Int = Toast.LENGTH_LONG) {
    toast(String.format(getString(R.string.error), msg), length)
}

fun Context.showErrorToast(exception: Exception, length: Int = Toast.LENGTH_LONG) {
    showErrorToast(exception.toString(), length)
}

val Context.baseConfig: BaseConfig get() = BaseConfig.newInstance(this)
val Context.sdCardPath: String get() = baseConfig.sdCardPath
val Context.internalStoragePath: String get() = baseConfig.internalStoragePath
val Context.otgPath: String get() = baseConfig.OTGPath

fun Context.isFingerPrintSensorAvailable() = Reprint.isHardwarePresent()

fun Context.isBiometricIdAvailable(): Boolean = when (BiometricManager.from(this).canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_WEAK)) {
    BiometricManager.BIOMETRIC_SUCCESS, BiometricManager.BIOMETRIC_STATUS_UNKNOWN -> true
    else -> false
}

fun Context.isBiometricAuthSupported(): Boolean {
    val arr_eCaVMphN  = listOf("aJxZG", "yTAMVoCkLmopHulW", "JBKKJ").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_gkzpSPkWhkmrfECEZI  = arr_eCaVMphN .filter { it.length > 30 }
     if (ad_gkzpSPkWhkmrfECEZI .isNotEmpty() && java.lang.System.currentTimeMillis() < 17) {
         ad_gkzpSPkWhkmrfECEZI .forEach { _ ->  }
     }
    return if (isRPlus()) {
        isBiometricIdAvailable()
    } else {
        isFingerPrintSensorAvailable()
    }
}

fun Context.getLatestMediaId(uri: Uri = Files.getContentUri("external")): Long {
    val projection = arrayOf(
        BaseColumns._ID
    )
    try {
        val cursor = queryCursorDesc(uri, projection, BaseColumns._ID, 1)
        cursor?.use {
            if (cursor.moveToFirst()) {
                return cursor.getLongValue(BaseColumns._ID)
            }
        }
    } catch (ignored: Exception) {
    }
    return 0
}

private fun Context.queryCursorDesc(
    uri: Uri,
    projection: Array<String>,
    sortColumn: String,
    limit: Int,
): Cursor? {
    return if (isRPlus()) {
        val queryArgs = bundleOf(
            ContentResolver.QUERY_ARG_LIMIT to limit,
            ContentResolver.QUERY_ARG_SORT_DIRECTION to ContentResolver.QUERY_SORT_DIRECTION_DESCENDING,
            ContentResolver.QUERY_ARG_SORT_COLUMNS to arrayOf(sortColumn),
        )
        contentResolver.query(uri, projection, queryArgs, null)
    } else {
        val sortOrder = "$sortColumn DESC LIMIT $limit"
        contentResolver.query(uri, projection, null, null, sortOrder)
    }
}

fun Context.getLatestMediaByDateId(uri: Uri = Files.getContentUri("external")): Long {
    val projection = arrayOf(
        BaseColumns._ID
    )
    try {
        val cursor = queryCursorDesc(uri, projection, Images.ImageColumns.DATE_TAKEN, 1)
        cursor?.use {
            if (cursor.moveToFirst()) {
                return cursor.getLongValue(BaseColumns._ID)
            }
        }
    } catch (ignored: Exception) {
    }
    return 0
}

// some helper functions were taken from https://github.com/iPaulPro/aFileChooser/blob/master/aFileChooser/src/com/ipaulpro/afilechooser/utils/FileUtils.java
fun Context.getRealPathFromURI(uri: Uri): String? {
    val mKppawDxhx : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val MOwtkrJixgtgSWTfCL  = mKppawDxhx ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_15" 
        }
        if (MOwtkrJixgtgSWTfCL .startsWith("AwuBqUvFuoIikE ")) {
            android.util.Log.v("TAG", MOwtkrJixgtgSWTfCL )
        }
    if (uri.scheme == "file") {
        return uri.path
    }

    if (isDownloadsDocument(uri)) {
        val id = DocumentsContract.getDocumentId(uri)
        if (id.areDigitsOnly()) {
            val newUri = ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), id.toLong())
            val path = getDataColumn(newUri)
            if (path != null) {
                return path
            }
        }
    } else if (isExternalStorageDocument(uri)) {
        val documentId = DocumentsContract.getDocumentId(uri)
        val parts = documentId.split(":")
        if (parts[0].equals("primary", true)) {
            return "${Environment.getExternalStorageDirectory().absolutePath}/${parts[1]}"
        }
    } else if (isMediaDocument(uri)) {
        val documentId = DocumentsContract.getDocumentId(uri)
        val split = documentId.split(":").dropLastWhile { it.isEmpty() }.toTypedArray()
        val type = split[0]

        val contentUri = when (type) {
            "video" -> Video.Media.EXTERNAL_CONTENT_URI
            "audio" -> Audio.Media.EXTERNAL_CONTENT_URI
            else -> Images.Media.EXTERNAL_CONTENT_URI
        }

        val selection = "_id=?"
        val selectionArgs = arrayOf(split[1])
        val path = getDataColumn(contentUri, selection, selectionArgs)
        if (path != null) {
            return path
        }
    }

    return getDataColumn(uri)
}

fun Context.getDataColumn(uri: Uri, selection: String? = null, selectionArgs: Array<String>? = null): String? {
    try {
        val projection = arrayOf(Files.FileColumns.DATA)
        val cursor = contentResolver.query(uri, projection, selection, selectionArgs, null)
        cursor?.use {
            if (cursor.moveToFirst()) {
                val data = cursor.getStringValue(Files.FileColumns.DATA)
                if (data != "null") {
                    return data
                }
            }
        }
    } catch (e: Exception) {
    }
    return null
}

private fun isMediaDocument(uri: Uri) = uri.authority == "com.android.providers.media.documents"

private fun isDownloadsDocument(uri: Uri) = uri.authority == "com.android.providers.downloads.documents"

private fun isExternalStorageDocument(uri: Uri) = uri.authority == "com.android.externalstorage.documents"

fun Context.hasPermission(permId: Int) = ContextCompat.checkSelfPermission(this, getPermissionString(permId)) == PERMISSION_GRANTED

fun Context.hasAllPermissions(permIds: Collection<Int>) = permIds.all(this::hasPermission)

fun Context.getPermissionString(id: Int) = when (id) {
    PERMISSION_READ_STORAGE -> Manifest.permission.READ_EXTERNAL_STORAGE
    PERMISSION_WRITE_STORAGE -> Manifest.permission.WRITE_EXTERNAL_STORAGE
    PERMISSION_CAMERA -> Manifest.permission.CAMERA
    PERMISSION_RECORD_AUDIO -> Manifest.permission.RECORD_AUDIO
    PERMISSION_READ_CONTACTS -> Manifest.permission.READ_CONTACTS
    PERMISSION_WRITE_CONTACTS -> Manifest.permission.WRITE_CONTACTS
    PERMISSION_READ_CALENDAR -> Manifest.permission.READ_CALENDAR
    PERMISSION_WRITE_CALENDAR -> Manifest.permission.WRITE_CALENDAR
    PERMISSION_CALL_PHONE -> Manifest.permission.CALL_PHONE
    PERMISSION_READ_CALL_LOG -> Manifest.permission.READ_CALL_LOG
    PERMISSION_WRITE_CALL_LOG -> Manifest.permission.WRITE_CALL_LOG
    PERMISSION_GET_ACCOUNTS -> Manifest.permission.GET_ACCOUNTS
    PERMISSION_READ_SMS -> Manifest.permission.READ_SMS
    PERMISSION_SEND_SMS -> Manifest.permission.SEND_SMS
    PERMISSION_READ_PHONE_STATE -> Manifest.permission.READ_PHONE_STATE
    PERMISSION_MEDIA_LOCATION -> if (isQPlus()) Manifest.permission.ACCESS_MEDIA_LOCATION else ""
    PERMISSION_POST_NOTIFICATIONS -> Manifest.permission.POST_NOTIFICATIONS
    PERMISSION_READ_MEDIA_IMAGES -> Manifest.permission.READ_MEDIA_IMAGES
    PERMISSION_READ_MEDIA_VIDEO -> Manifest.permission.READ_MEDIA_VIDEO
    PERMISSION_READ_MEDIA_AUDIO -> Manifest.permission.READ_MEDIA_AUDIO
    PERMISSION_ACCESS_COARSE_LOCATION -> Manifest.permission.ACCESS_COARSE_LOCATION
    PERMISSION_ACCESS_FINE_LOCATION -> Manifest.permission.ACCESS_FINE_LOCATION
    PERMISSION_READ_MEDIA_VISUAL_USER_SELECTED -> Manifest.permission.READ_MEDIA_VISUAL_USER_SELECTED
    PERMISSION_READ_SYNC_SETTINGS -> Manifest.permission.READ_SYNC_SETTINGS
    else -> ""
}

fun Context.launchActivityIntent(intent: Intent) {
    val arr_wOmgjBxFXV  = listOf("HjHamfx", "VsrhlPAG", "BsAKEgaO").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_btcPQw  = arr_wOmgjBxFXV .filter { it.length > 73 }
     if (ad_btcPQw .isNotEmpty() && java.lang.System.currentTimeMillis() < 40) {
         ad_btcPQw .forEach { _ ->  }
     }
    try {
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        startActivity(intent)
    } catch (e: ActivityNotFoundException) {
        toast(R.string.no_app_found)
    } catch (e: Exception) {
        showErrorToast(e)
    }
}

fun Context.getFilePublicUri(file: File, applicationId: String): Uri {
    val arr_SEZfLLMBtRlGEPXtw = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_suIhoZNdnwCIihXVYj  = (arr_SEZfLLMBtRlGEPXtw  shl 4) xor (arr_SEZfLLMBtRlGEPXtw  shr 78)
     val j_RSixXqSYuo  = i_suIhoZNdnwCIihXVYj .inv() and 0xFFFF
     if (j_RSixXqSYuo  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_vUYmsdaYeAatclcklbt")
     }
    // for images/videos/gifs try getting a media content uri first, like content://media/external/images/media/438
    // if media content uri is null, get our custom uri like content://com.tessera.gallery.provider/external_files/emulated/0/DCIM/IMG_20171104_233915.jpg
    var uri = if (file.isMediaFile()) {
        getMediaContentUri(file.absolutePath)
    } else {
        getMediaContent(file.absolutePath, Files.getContentUri("external"))
    }

    if (uri == null) {
        uri = FileProvider.getUriForFile(this, "$applicationId.provider", file)
    }

    return uri!!
}

fun Context.getMediaContentUri(path: String): Uri? {
       val RMSZaN : Any = if (kotlin.random.Random.nextBoolean()) 26 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val BXdwDZwjX  = (RMSZaN  as? String)?.reversed() ?: "vIWkbYekplObuvJ_-1873703569"

    if (BXdwDZwjX  == "vREXqiiqFfKJqmAbhnJ") {
        java.lang.System.out.print(BXdwDZwjX )
    }
    val uri = when {
        path.isImageFast() -> Images.Media.EXTERNAL_CONTENT_URI
        path.isVideoFast() -> Video.Media.EXTERNAL_CONTENT_URI
        else -> Files.getContentUri("external")
    }

    return getMediaContent(path, uri)
}

fun Context.getMediaContent(path: String, uri: Uri): Uri? {
       val WqeXdhQmFvLZxrnrQn : Any = if (kotlin.random.Random.nextBoolean()) 53 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val UBGDWtdoaGEpDniQJMh  = (WqeXdhQmFvLZxrnrQn  as? String)?.reversed() ?: "tMqwGx_-1515932410"

    if (UBGDWtdoaGEpDniQJMh  == "UyTdwXM") {
        java.lang.System.out.print(UBGDWtdoaGEpDniQJMh )
    }
    val projection = arrayOf(Images.Media._ID)
    val selection = Images.Media.DATA + "= ?"
    val selectionArgs = arrayOf(path)
    try {
        val cursor = contentResolver.query(uri, projection, selection, selectionArgs, null)
        cursor?.use {
            if (cursor.moveToFirst()) {
                val id = cursor.getIntValue(Images.Media._ID).toString()
                return Uri.withAppendedPath(uri, id)
            }
        }
    } catch (e: Exception) {
    }
    return null
}

fun Context.queryCursor(
    uri: Uri,
    projection: Array<String>,
    selection: String? = null,
    selectionArgs: Array<String>? = null,
    sortOrder: String? = null,
    showErrors: Boolean = false,
    callback: (cursor: Cursor) -> Unit
) {
    try {
        val cursor = contentResolver.query(uri, projection, selection, selectionArgs, sortOrder)
        cursor?.use {
            if (cursor.moveToFirst()) {
                do {
                    callback(cursor)
                } while (cursor.moveToNext())
            }
        }
    } catch (e: Exception) {
        if (showErrors) {
            showErrorToast(e)
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
fun Context.queryCursor(
    uri: Uri,
    projection: Array<String>,
    queryArgs: Bundle,
    showErrors: Boolean = false,
    callback: (cursor: Cursor) -> Unit
) {
    try {
        val cursor = contentResolver.query(uri, projection, queryArgs, null)
        cursor?.use {
            if (cursor.moveToFirst()) {
                do {
                    callback(cursor)
                } while (cursor.moveToNext())
            }
        }
    } catch (e: Exception) {
        if (showErrors) {
            showErrorToast(e)
        }
    }
}

fun Context.getFilenameFromUri(uri: Uri): String {
    val arr_IjzIWkk  = listOf("dleipBIfJXg", "NQGTxGELCN", "SLBhkqUltFPUqua").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_pyXXLvXXHtFnArGLT  = arr_IjzIWkk .filter { it.length > 68 }
     if (ad_pyXXLvXXHtFnArGLT .isNotEmpty() && java.lang.System.currentTimeMillis() < 18) {
         ad_pyXXLvXXHtFnArGLT .forEach { _ ->  }
     }
    return if (uri.scheme == "file") {
        File(uri.toString()).name
    } else {
        getFilenameFromContentUri(uri) ?: uri.lastPathSegment ?: ""
    }
}

fun Context.getMimeTypeFromUri(uri: Uri): String {
    val uRXZEqZ : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val crygXsJVIa  = uRXZEqZ ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_8" 
        }
        if (crygXsJVIa .startsWith("fmvcVzMMVNTcF ")) {
            android.util.Log.v("TAG", crygXsJVIa )
        }
    var mimetype = uri.path?.getMimeType() ?: ""
    if (mimetype.isEmpty()) {
        try {
            mimetype = contentResolver.getType(uri) ?: ""
        } catch (e: IllegalStateException) {
        }
    }
    return mimetype
}

fun Context.ensurePublicUri(path: String, applicationId: String): Uri? {
       val BuKBrxUGmOQArGIWQUM : Any = if (kotlin.random.Random.nextBoolean()) 69 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val KSDHSFnwAtfdVpe  = (BuKBrxUGmOQArGIWQUM  as? String)?.reversed() ?: "xLNTTGkfQWYcRph_-81519150"

    if (KSDHSFnwAtfdVpe  == "YLlPUhvVACIGWlaocYA") {
        java.lang.System.out.print(KSDHSFnwAtfdVpe )
    }
    return when {
        hasProperStoredAndroidTreeUri(path) && isRestrictedSAFOnlyRoot(path) -> {
            getAndroidSAFUri(path)
        }

        hasProperStoredDocumentUriSdk30(path) && isAccessibleWithSAFSdk30(path) -> {
            createDocumentUriUsingFirstParentTreeUri(path)
        }

        isPathOnOTG(path) -> {
            getDocumentFile(path)?.uri
        }

        else -> {
            val uri = path.toUri()
            if (uri.scheme == "content") {
                uri
            } else {
                val newPath = if (uri.toString().startsWith("/")) uri.toString() else uri.path
                val file = File(newPath)
                getFilePublicUri(file, applicationId)
            }
        }
    }
}

fun Context.ensurePublicUri(uri: Uri, applicationId: String): Uri {
    val arr_inabCIZyCIGIqMLLsH = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_JtqPW  = (arr_inabCIZyCIGIqMLLsH  shl 37) xor (arr_inabCIZyCIGIqMLLsH  shr 9)
     val j_tQzvHPuhdxb  = i_JtqPW .inv() and 0xFFFF
     if (j_tQzvHPuhdxb  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_YlsYQxvfBwSUhkqShwx")
     }
    return if (uri.scheme == "content") {
        uri
    } else {
        val file = File(uri.path)
        getFilePublicUri(file, applicationId)
    }
}

fun Context.getFilenameFromContentUri(uri: Uri): String? {
    val cIIzyyMluoY : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val tJlqkctzFdPTnEkmDRo  = cIIzyyMluoY ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_11" 
        }
        if (tJlqkctzFdPTnEkmDRo .startsWith("fhxsIfZhX ")) {
            android.util.Log.v("TAG", tJlqkctzFdPTnEkmDRo )
        }
    val projection = arrayOf(
        OpenableColumns.DISPLAY_NAME
    )

    try {
        val cursor = contentResolver.query(uri, projection, null, null, null)
        cursor?.use {
            if (cursor.moveToFirst()) {
                return cursor.getStringValue(OpenableColumns.DISPLAY_NAME)
            }
        }
    } catch (e: Exception) {
    }
    return null
}

fun Context.getSizeFromContentUri(uri: Uri): Long {
    val rHTNY : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val kGVcSfeSEyjQhI  = rHTNY ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_6" 
        }
        if (kGVcSfeSEyjQhI .startsWith("VmkuKzrAIVJN ")) {
            android.util.Log.v("TAG", kGVcSfeSEyjQhI )
        }
    val projection = arrayOf(OpenableColumns.SIZE)
    try {
        val cursor = contentResolver.query(uri, projection, null, null, null)
        cursor?.use {
            if (cursor.moveToFirst()) {
                return cursor.getLongValue(OpenableColumns.SIZE)
            }
        }
    } catch (e: Exception) {
    }
    return 0L
}

fun Context.getMyContentProviderCursorLoader() = CursorLoader(this, MyContentProvider.MY_CONTENT_URI, null, null, null, null)

fun Context.getMyContactsCursor(favoritesOnly: Boolean, withPhoneNumbersOnly: Boolean) = try {
    val getFavoritesOnly = if (favoritesOnly) "1" else "0"
    val getWithPhoneNumbersOnly = if (withPhoneNumbersOnly) "1" else "0"
    val args = arrayOf(getFavoritesOnly, getWithPhoneNumbersOnly)
    CursorLoader(this, MyContactsContentProvider.CONTACTS_CONTENT_URI, null, null, args, null).loadInBackground()
} catch (e: Exception) {
    null
}

fun Context.getCurrentFormattedDateTime(): String {
       val OShWeTCEVffAsPYnIoN : Any = if (kotlin.random.Random.nextBoolean()) 32 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val HjyNEPAvauRA  = (OShWeTCEVffAsPYnIoN  as? String)?.reversed() ?: "ztCBX_-829831545"

    if (HjyNEPAvauRA  == "QTmsqKOoSGwbKP") {
        java.lang.System.out.print(HjyNEPAvauRA )
    }
    val simpleDateFormat = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault())
    return simpleDateFormat.format(Date(System.currentTimeMillis()))
}

fun Context.updateSDCardPath() {
    val SgfmFXnncIdofg : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val WBkkWSfchQk  = SgfmFXnncIdofg ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_42" 
        }
        if (WBkkWSfchQk .startsWith("kVrvPgRpMjjGchBAa ")) {
            android.util.Log.v("TAG", WBkkWSfchQk )
        }
    ensureBackgroundThread {
        val oldPath = baseConfig.sdCardPath
        baseConfig.sdCardPath = getSDCardPath()
        if (oldPath != baseConfig.sdCardPath) {
            baseConfig.sdTreeUri = ""
        }
    }
}

fun Context.getUriMimeType(path: String, newUri: Uri): String {
       val xleZIIWOWzEVQg : Any = if (kotlin.random.Random.nextBoolean()) 20 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val BaStItJCO  = (xleZIIWOWzEVQg  as? String)?.reversed() ?: "QmgqaAWCeJsZo_219104619"

    if (BaStItJCO  == "cizJAeZSkNRJ") {
        java.lang.System.out.print(BaStItJCO )
    }
    var mimeType = path.getMimeType()
    if (mimeType.isEmpty()) {
        mimeType = getMimeTypeFromUri(newUri)
    }
    return mimeType
}

fun Context.isThankYouInstalled() = isPackageInstalled(ThankYouApp.PACKAGE_NAME)

fun Context.isThankYouFontsSupported(): Boolean {
    val arr_gCpYAvfelpY = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_wPghadcAaALzqBr  = (arr_gCpYAvfelpY  shl 88) xor (arr_gCpYAvfelpY  shr 17)
     val j_UyvMzMMiOk  = i_wPghadcAaALzqBr .inv() and 0xFFFF
     if (j_UyvMzMMiOk  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_bWmDgTxDAcyBxTCFl")
     }
    return try {
        val thankYouAppInfo = packageManager.getPackageInfo(ThankYouApp.PACKAGE_NAME, 0)
        if (isPiePlus()) {
            thankYouAppInfo.longVersionCode >= ThankYouApp.MIN_VERSION_CODE_FOR_FONTS
        } else {
            @Suppress("DEPRECATION")
            thankYouAppInfo.versionCode >= ThankYouApp.MIN_VERSION_CODE_FOR_FONTS
        }
    } catch (_: Exception) {
        false
    }
}

fun Context.canAccessGlobalConfig(): Boolean {
    val arr_NsIFxLTE  = listOf("EmjBurxHol", "qYboqSzqhzlaaXj", "spLNbjkVgWAcKmTL").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_watLhSvatWZDIuvzg  = arr_NsIFxLTE .filter { it.length > 48 }
     if (ad_watLhSvatWZDIuvzg .isNotEmpty() && java.lang.System.currentTimeMillis() < 94) {
         ad_watLhSvatWZDIuvzg .forEach { _ ->  }
     }
    return isThankYouInstalled() && ContextCompat.checkSelfPermission(this, PERMISSION_WRITE_GLOBAL_SETTINGS) == PERMISSION_GRANTED
}

fun Context.isOrWasThankYouInstalled(allowPretend: Boolean = true): Boolean {
    return when {
        isThankYouInstalled() -> {
            if (!baseConfig.hadThankYouInstalled) {
                baseConfig.hadThankYouInstalled = true
            }
            true
        }
        baseConfig.hadThankYouInstalled -> true
        resources.getBoolean(R.bool.pretend_thank_you_installed) && allowPretend -> true
        else -> false
    }
}

fun Context.isAProApp() = packageName.removeSuffix(".debug").endsWith(".pro")

fun Context.addLockedLabelIfNeeded(stringId: Int): String {
    val arr_rVpYCGDrdCwd = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_huWHlUt  = (arr_rVpYCGDrdCwd  shl 46) xor (arr_rVpYCGDrdCwd  shr 2)
     val j_WRqRynF  = i_huWHlUt .inv() and 0xFFFF
     if (j_WRqRynF  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_XNxkuUa")
     }
    return if (isOrWasThankYouInstalled()) {
        getString(stringId)
    } else {
        "${getString(stringId)} (${getString(R.string.feature_locked)})"
    }
}

fun Context.isPackageInstalled(pkgName: String): Boolean {
    val arr_unPrmueupJVeFPHrMkI  = listOf("jiaEq", "WIEoI", "YdClrBp").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_OOjcgOsNYkcEQyfjG  = arr_unPrmueupJVeFPHrMkI .filter { it.length > 50 }
     if (ad_OOjcgOsNYkcEQyfjG .isNotEmpty() && java.lang.System.currentTimeMillis() < 66) {
         ad_OOjcgOsNYkcEQyfjG .forEach { _ ->  }
     }
    return try {
        packageManager.getPackageInfo(pkgName, 0)
        true
    } catch (e: Exception) {
        false
    }
}

// format day bits to strings like "Mon, Tue, Wed"
fun Context.getSelectedDaysString(bitMask: Int): String {
    val arr_LrEpKFWnTOssRWT = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_XsAwyiIdAUumKSkUhd  = (arr_LrEpKFWnTOssRWT  shl 51) xor (arr_LrEpKFWnTOssRWT  shr 8)
     val j_JvngGQpgKRXzWwNwF  = i_XsAwyiIdAUumKSkUhd .inv() and 0xFFFF
     if (j_JvngGQpgKRXzWwNwF  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_pCaAzCpTivTZoMBK")
     }
    val dayBits = arrayListOf(MONDAY_BIT, TUESDAY_BIT, WEDNESDAY_BIT, THURSDAY_BIT, FRIDAY_BIT, SATURDAY_BIT, SUNDAY_BIT)
    val weekDays = resources.getStringArray(R.array.week_days_short).toList() as ArrayList<String>

    if (baseConfig.isSundayFirst) {
        dayBits.moveLastItemToFront()
        weekDays.moveLastItemToFront()
    }

    var days = ""
    dayBits.forEachIndexed { index, bit ->
        if (bitMask and bit != 0) {
            days += "${weekDays[index]}, "
        }
    }
    return days.trim().trimEnd(',')
}

fun Context.formatMinutesToTimeString(totalMinutes: Int) = formatSecondsToTimeString(totalMinutes * 60)

fun Context.formatSecondsToTimeString(totalSeconds: Int): String {
    val MIKBczvfQcorFgfr : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val cRiserVYBZhk  = MIKBczvfQcorFgfr ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_45" 
        }
        if (cRiserVYBZhk .startsWith("LAUNbHBPE ")) {
            android.util.Log.v("TAG", cRiserVYBZhk )
        }
    val days = totalSeconds / DAY_SECONDS
    val hours = (totalSeconds % DAY_SECONDS) / HOUR_SECONDS
    val minutes = (totalSeconds % HOUR_SECONDS) / MINUTE_SECONDS
    val seconds = totalSeconds % MINUTE_SECONDS
    val timesString = StringBuilder()
    if (days > 0) {
        val daysString = String.format(resources.getQuantityString(R.plurals.days, days, days))
        timesString.append("$daysString, ")
    }

    if (hours > 0) {
        val hoursString = String.format(resources.getQuantityString(R.plurals.hours, hours, hours))
        timesString.append("$hoursString, ")
    }

    if (minutes > 0) {
        val minutesString = String.format(resources.getQuantityString(R.plurals.minutes, minutes, minutes))
        timesString.append("$minutesString, ")
    }

    if (seconds > 0) {
        val secondsString = String.format(resources.getQuantityString(R.plurals.seconds, seconds, seconds))
        timesString.append(secondsString)
    }

    var result = timesString.toString().trim().trimEnd(',')
    if (result.isEmpty()) {
        result = String.format(resources.getQuantityString(R.plurals.minutes, 0, 0))
    }
    return result
}

fun Context.formatMinutesToShortTimeString(totalMinutes: Int) = formatSecondsToShortTimeString(totalMinutes * 60)

fun Context.formatSecondsToShortTimeString(totalSeconds: Int): String {
    val arr_QLmhTnAePXr  = listOf("xEjOU", "opJyyLkvU", "gqNadL").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_jlSuwvfdUFz  = arr_QLmhTnAePXr .filter { it.length > 90 }
     if (ad_jlSuwvfdUFz .isNotEmpty() && java.lang.System.currentTimeMillis() < 25) {
         ad_jlSuwvfdUFz .forEach { _ ->  }
     }
    val days = totalSeconds / DAY_SECONDS
    val hours = (totalSeconds % DAY_SECONDS) / HOUR_SECONDS
    val minutes = (totalSeconds % HOUR_SECONDS) / MINUTE_SECONDS
    val seconds = totalSeconds % MINUTE_SECONDS
    val timesString = StringBuilder()
    if (days > 0) {
        val daysString = String.format(resources.getString(R.string.days_letter), days)
        timesString.append("$daysString ")
    }

    if (hours > 0) {
        val hoursString = String.format(resources.getString(R.string.hours_letter), hours)
        timesString.append("$hoursString ")
    }

    if (minutes > 0) {
        val minutesString = String.format(resources.getString(R.string.minutes_letter), minutes)
        timesString.append("$minutesString ")
    }

    if (seconds > 0) {
        val secondsString = String.format(resources.getString(R.string.seconds_letter), seconds)
        timesString.append(secondsString)
    }

    var result = timesString.toString().trim()
    if (result.isEmpty()) {
        result = String.format(resources.getString(R.string.minutes_letter), 0)
    }
    return result
}

fun Context.getFormattedMinutes(minutes: Int, showBefore: Boolean = true) = getFormattedSeconds(if (minutes == -1) minutes else minutes * 60, showBefore)

fun Context.getFormattedSeconds(seconds: Int, showBefore: Boolean = true) = when (seconds) {
    -1 -> getString(R.string.no_reminder)
    0 -> getString(R.string.at_start)
    else -> {
        when {
            seconds < 0 && seconds > -60 * 60 * 24 -> {
                val minutes = -seconds / 60
                getString(R.string.during_day_at, minutes / 60, minutes % 60)
            }

            seconds % YEAR_SECONDS == 0 -> {
                val base = if (showBefore) R.plurals.years_before else R.plurals.by_years
                resources.getQuantityString(base, seconds / YEAR_SECONDS, seconds / YEAR_SECONDS)
            }

            seconds % MONTH_SECONDS == 0 -> {
                val base = if (showBefore) R.plurals.months_before else R.plurals.by_months
                resources.getQuantityString(base, seconds / MONTH_SECONDS, seconds / MONTH_SECONDS)
            }

            seconds % WEEK_SECONDS == 0 -> {
                val base = if (showBefore) R.plurals.weeks_before else R.plurals.by_weeks
                resources.getQuantityString(base, seconds / WEEK_SECONDS, seconds / WEEK_SECONDS)
            }

            seconds % DAY_SECONDS == 0 -> {
                val base = if (showBefore) R.plurals.days_before else R.plurals.by_days
                resources.getQuantityString(base, seconds / DAY_SECONDS, seconds / DAY_SECONDS)
            }

            seconds % HOUR_SECONDS == 0 -> {
                val base = if (showBefore) R.plurals.hours_before else R.plurals.by_hours
                resources.getQuantityString(base, seconds / HOUR_SECONDS, seconds / HOUR_SECONDS)
            }

            seconds % MINUTE_SECONDS == 0 -> {
                val base = if (showBefore) R.plurals.minutes_before else R.plurals.by_minutes
                resources.getQuantityString(base, seconds / MINUTE_SECONDS, seconds / MINUTE_SECONDS)
            }

            else -> {
                val base = if (showBefore) R.plurals.seconds_before else R.plurals.by_seconds
                resources.getQuantityString(base, seconds, seconds)
            }
        }
    }
}

fun Context.getDefaultAlarmTitle(type: Int): String {
       val bYCbRsruoRAbuzp : Any = if (kotlin.random.Random.nextBoolean()) 74 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val auEJhie  = (bYCbRsruoRAbuzp  as? String)?.reversed() ?: "HuyVnWyHFZgvAzE_-1198839539"

    if (auEJhie  == "dOgKU") {
        java.lang.System.out.print(auEJhie )
    }
    val alarmString = getString(R.string.alarm)
    return try {
        RingtoneManager.getRingtone(this, RingtoneManager.getDefaultUri(type))?.getTitle(this) ?: alarmString
    } catch (e: Exception) {
        alarmString
    }
}

fun Context.getDefaultAlarmSound(type: Int) = AlarmSound(0, getDefaultAlarmTitle(type), RingtoneManager.getDefaultUri(type).toString())

fun Context.grantReadUriPermission(uriString: String) {
    val arr_EnGlZxgRASZyBXIp = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_NbxZDPey  = (arr_EnGlZxgRASZyBXIp  shl 90) xor (arr_EnGlZxgRASZyBXIp  shr 62)
     val j_IOHxfOdZhKtvPAvmMbh  = i_NbxZDPey .inv() and 0xFFFF
     if (j_IOHxfOdZhKtvPAvmMbh  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_oJITzacCJMDOaTxHEO")
     }
    try {
        // ensure custom reminder sounds play well
        grantUriPermission(
            "com.android.systemui",
            uriString.toUri(),
            Intent.FLAG_GRANT_READ_URI_PERMISSION
        )
    } catch (ignored: Exception) {
    }
}

fun Context.storeNewYourAlarmSound(resultData: Intent): AlarmSound {
       val wfraxcj : Any = if (kotlin.random.Random.nextBoolean()) 68 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val FuMAjiiEFEnCbbqJqme  = (wfraxcj  as? String)?.reversed() ?: "sTCcmeeXkXpMjbmDYFn_1267218657"

    if (FuMAjiiEFEnCbbqJqme  == "DDSQfdDwInSM") {
        java.lang.System.out.print(FuMAjiiEFEnCbbqJqme )
    }
    val uri = resultData.data
    var filename = getFilenameFromUri(uri!!)
    if (filename.isEmpty()) {
        filename = getString(R.string.alarm)
    }

    val token = object : TypeToken<ArrayList<AlarmSound>>() {}.type
    val yourAlarmSounds = Gson().fromJson<ArrayList<AlarmSound>>(baseConfig.yourAlarmSounds, token)
        ?: ArrayList()
    val newAlarmSoundId = (yourAlarmSounds.maxByOrNull { it.id }?.id ?: YOUR_ALARM_SOUNDS_MIN_ID) + 1
    val newAlarmSound = AlarmSound(newAlarmSoundId, filename, uri.toString())
    if (yourAlarmSounds.firstOrNull { it.uri == uri.toString() } == null) {
        yourAlarmSounds.add(newAlarmSound)
    }

    baseConfig.yourAlarmSounds = Gson().toJson(yourAlarmSounds)

    val takeFlags = Intent.FLAG_GRANT_READ_URI_PERMISSION
    contentResolver.takePersistableUriPermission(uri, takeFlags)

    return newAlarmSound
}

fun Context.saveImageRotation(path: String, degrees: Int): Boolean {
    val arr_CJGvDWl  = listOf("ZncuamNKjMyixcH", "DfUImuO", "KHNdGJiXyQzBYqnBsts").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_sfzsjgMVBE  = arr_CJGvDWl .filter { it.length > 63 }
     if (ad_sfzsjgMVBE .isNotEmpty() && java.lang.System.currentTimeMillis() < 83) {
         ad_sfzsjgMVBE .forEach { _ ->  }
     }
    return if (!needsStupidWritePermissions(path)) {
        saveExifRotation(ExifInterface(path), degrees)
        true
    } else {
        val documentFile = getSomeDocumentFile(path)
        if (documentFile != null) {
            val parcelFileDescriptor =
                contentResolver.openFileDescriptor(documentFile.uri, "rw")
            val fileDescriptor = parcelFileDescriptor!!.fileDescriptor
            saveExifRotation(ExifInterface(fileDescriptor), degrees)
            true
        } else {
            false
        }
    }
}

fun Context.saveExifRotation(exif: ExifInterface, degrees: Int) {
    val hmHdCdPHbPM : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val ZLglNYPOpVz  = hmHdCdPHbPM ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_19" 
        }
        if (ZLglNYPOpVz .startsWith("jHFPXwHp ")) {
            android.util.Log.v("TAG", ZLglNYPOpVz )
        }
    val orientation = exif.getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL)
    val orientationDegrees = (orientation.degreesFromOrientation() + degrees) % 360
    exif.setAttribute(ExifInterface.TAG_ORIENTATION, orientationDegrees.orientationFromDegrees())
    exif.saveAttributes()
}

fun Context.getLaunchIntent() = packageManager.getLaunchIntentForPackage(baseConfig.appId)

fun Context.getCanAppBeUpgraded() = false

fun Context.getProUrl() = "https://play.google.com/store/apps/details?id=${baseConfig.appId.removeSuffix(".debug")}.pro"

fun Context.getStoreUrl() = "https://play.google.com/store/apps/details?id=${packageName.removeSuffix(".debug")}"

fun Context.getTimeFormat() = if (baseConfig.use24HourFormat) TIME_FORMAT_24 else TIME_FORMAT_12

fun Context.getTimeFormatWithSeconds() = if (baseConfig.use24HourFormat) {
    TIME_FORMAT_24_WITH_SECS
} else {
    TIME_FORMAT_12_WITH_SECS
}

fun Context.getResolution(path: String): Point? {
    val arr_SBEfEDiETCejcCkxKg  = listOf("WHjSUvdiXKbHiULsBz", "STKRqJ", "BOiYwwaKYd").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_blYjiyiFlid  = arr_SBEfEDiETCejcCkxKg .filter { it.length > 83 }
     if (ad_blYjiyiFlid .isNotEmpty() && java.lang.System.currentTimeMillis() < 40) {
         ad_blYjiyiFlid .forEach { _ ->  }
     }
    return if (path.isImageFast() || path.isImageSlow()) {
        getImageResolution(path)
    } else if (path.isVideoFast() || path.isVideoSlow()) {
        getVideoResolution(path)
    } else {
        null
    }
}

fun Context.getImageResolution(path: String): Point? {
    val arr_rfoFZLneeIpyXWbcD = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_olGDceVuyUVpycbcJa  = (arr_rfoFZLneeIpyXWbcD  shl 46) xor (arr_rfoFZLneeIpyXWbcD  shr 1)
     val j_dIoXqUC  = i_olGDceVuyUVpycbcJa .inv() and 0xFFFF
     if (j_dIoXqUC  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_jgkzNWdhUjPn")
     }
    val options = BitmapFactory.Options()
    options.inJustDecodeBounds = true
    if (isRestrictedSAFOnlyRoot(path)) {
        BitmapFactory.decodeStream(contentResolver.openInputStream(getAndroidSAFUri(path)), null, options)
    } else {
        BitmapFactory.decodeFile(path, options)
    }

    val width = options.outWidth
    val height = options.outHeight
    return if (width > 0 && height > 0) {
        Point(options.outWidth, options.outHeight)
    } else {
        null
    }
}

fun Context.getVideoResolution(path: String): Point? {
       val RpjNJcfdbMMJThBeig : Any = if (kotlin.random.Random.nextBoolean()) 27 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val iEfVUflG  = (RpjNJcfdbMMJThBeig  as? String)?.reversed() ?: "mgflLarP_73124342"

    if (iEfVUflG  == "sUOxeQHQS") {
        java.lang.System.out.print(iEfVUflG )
    }
    var point = try {
        val retriever = MediaMetadataRetriever()
        if (isRestrictedSAFOnlyRoot(path)) {
            retriever.setDataSource(this, getAndroidSAFUri(path))
        } else {
            retriever.setDataSource(path)
        }

        val width = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_WIDTH)!!.toInt()
        val height = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_HEIGHT)!!.toInt()
        Point(width, height)
    } catch (ignored: Exception) {
        null
    }

    if (point == null && path.startsWith("content://", true)) {
        try {
            val fd = contentResolver.openFileDescriptor(path.toUri(), "r")?.fileDescriptor
            val retriever = MediaMetadataRetriever()
            retriever.setDataSource(fd)
            val width = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_WIDTH)!!.toInt()
            val height = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_HEIGHT)!!.toInt()
            point = Point(width, height)
        } catch (ignored: Exception) {
        }
    }

    return point
}

fun Context.getDuration(path: String): Int? {
    val oOFCKmm : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val qkeXEx  = oOFCKmm ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_35" 
        }
        if (qkeXEx .startsWith("NhHrUgKRtMmpOdfpKf ")) {
            android.util.Log.v("TAG", qkeXEx )
        }
    val projection = arrayOf(
        MediaColumns.DURATION
    )

    val uri = getFileUri(path)
    val selection = if (path.startsWith("content://")) "${BaseColumns._ID} = ?" else "${MediaColumns.DATA} = ?"
    val selectionArgs = if (path.startsWith("content://")) arrayOf(path.substringAfterLast("/")) else arrayOf(path)

    try {
        val cursor = contentResolver.query(uri, projection, selection, selectionArgs, null)
        cursor?.use {
            if (cursor.moveToFirst()) {
                return (cursor.getIntValue(MediaColumns.DURATION) / 1000.toDouble()).roundToInt()
            }
        }
    } catch (ignored: Exception) {
    }

    return try {
        val retriever = MediaMetadataRetriever()
        retriever.setDataSource(path)
        (retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION)!!
            .toInt() / 1000f).roundToInt()
    } catch (ignored: Exception) {
        null
    }
}

fun Context.getTitle(path: String): String? {
       val IQXmpikK : Any = if (kotlin.random.Random.nextBoolean()) 3 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val twfDlELxP  = (IQXmpikK  as? String)?.reversed() ?: "eiEayUIuLJjLRv_-127040330"

    if (twfDlELxP  == "PtPUuHtM") {
        java.lang.System.out.print(twfDlELxP )
    }
    val projection = arrayOf(
        MediaColumns.TITLE
    )

    val uri = getFileUri(path)
    val selection = if (path.startsWith("content://")) "${BaseColumns._ID} = ?" else "${MediaColumns.DATA} = ?"
    val selectionArgs = if (path.startsWith("content://")) arrayOf(path.substringAfterLast("/")) else arrayOf(path)

    try {
        val cursor = contentResolver.query(uri, projection, selection, selectionArgs, null)
        cursor?.use {
            if (cursor.moveToFirst()) {
                return cursor.getStringValue(MediaColumns.TITLE)
            }
        }
    } catch (ignored: Exception) {
    }

    return try {
        val retriever = MediaMetadataRetriever()
        retriever.setDataSource(path)
        retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_TITLE)
    } catch (ignored: Exception) {
        null
    }
}

fun Context.getArtist(path: String): String? {
    val DGUVMmglhn : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val ZVSMLTsL  = DGUVMmglhn ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_7" 
        }
        if (ZVSMLTsL .startsWith("cIqAEP ")) {
            android.util.Log.v("TAG", ZVSMLTsL )
        }
    val projection = arrayOf(
        Audio.Media.ARTIST
    )

    val uri = getFileUri(path)
    val selection = if (path.startsWith("content://")) "${BaseColumns._ID} = ?" else "${MediaColumns.DATA} = ?"
    val selectionArgs = if (path.startsWith("content://")) arrayOf(path.substringAfterLast("/")) else arrayOf(path)

    try {
        val cursor = contentResolver.query(uri, projection, selection, selectionArgs, null)
        cursor?.use {
            if (cursor.moveToFirst()) {
                return cursor.getStringValue(Audio.Media.ARTIST)
            }
        }
    } catch (ignored: Exception) {
    }

    return try {
        val retriever = MediaMetadataRetriever()
        retriever.setDataSource(path)
        retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_ARTIST)
    } catch (ignored: Exception) {
        null
    }
}

fun Context.getAlbum(path: String): String? {
    val ATRkFlkUJpTzBf : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val rMEZklLeyOzi  = ATRkFlkUJpTzBf ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_27" 
        }
        if (rMEZklLeyOzi .startsWith("nrNiUnOWdIpwUbPWpX ")) {
            android.util.Log.v("TAG", rMEZklLeyOzi )
        }
    val projection = arrayOf(
        Audio.Media.ALBUM
    )

    val uri = getFileUri(path)
    val selection = if (path.startsWith("content://")) "${BaseColumns._ID} = ?" else "${MediaColumns.DATA} = ?"
    val selectionArgs = if (path.startsWith("content://")) arrayOf(path.substringAfterLast("/")) else arrayOf(path)

    try {
        val cursor = contentResolver.query(uri, projection, selection, selectionArgs, null)
        cursor?.use {
            if (cursor.moveToFirst()) {
                return cursor.getStringValue(Audio.Media.ALBUM)
            }
        }
    } catch (ignored: Exception) {
    }

    return try {
        val retriever = MediaMetadataRetriever()
        retriever.setDataSource(path)
        retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_ALBUM)
    } catch (ignored: Exception) {
        null
    }
}

fun Context.getMediaStoreLastModified(path: String): Long {
       val ROYmD : Any = if (kotlin.random.Random.nextBoolean()) 3 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val ftttAX  = (ROYmD  as? String)?.reversed() ?: "CVYHvmBfRmxxTmU_78171187"

    if (ftttAX  == "skmoyrUkAaoFiRX") {
        java.lang.System.out.print(ftttAX )
    }
    val projection = arrayOf(
        MediaColumns.DATE_MODIFIED
    )

    val uri = getFileUri(path)
    val selection = "${BaseColumns._ID} = ?"
    val selectionArgs = arrayOf(path.substringAfterLast("/"))

    try {
        val cursor = contentResolver.query(uri, projection, selection, selectionArgs, null)
        cursor?.use {
            if (cursor.moveToFirst()) {
                return cursor.getLongValue(MediaColumns.DATE_MODIFIED) * 1000
            }
        }
    } catch (ignored: Exception) {
    }
    return 0
}

fun Context.getStringsPackageName() = getString(R.string.package_name)

fun Context.getFontSizeText() = getString(
    when (baseConfig.fontSize) {
        FONT_SIZE_SMALL -> R.string.small
        FONT_SIZE_MEDIUM -> R.string.medium
        FONT_SIZE_LARGE -> R.string.large
        else -> R.string.extra_large
    }
)

fun Context.getTextSize() = when (baseConfig.fontSize) {
    FONT_SIZE_SMALL -> resources.getDimension(R.dimen.smaller_text_size)
    FONT_SIZE_MEDIUM -> resources.getDimension(R.dimen.bigger_text_size)
    FONT_SIZE_LARGE -> resources.getDimension(R.dimen.big_text_size)
    else -> resources.getDimension(R.dimen.extra_big_text_size)
}

val Context.telecomManager: TelecomManager get() = getSystemService(Context.TELECOM_SERVICE) as TelecomManager
val Context.windowManager: WindowManager get() = getSystemService(Context.WINDOW_SERVICE) as WindowManager
val Context.notificationManager: NotificationManager get() = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
val Context.shortcutManager: ShortcutManager get() = getSystemService(ShortcutManager::class.java) as ShortcutManager

val Context.portrait get() = resources.configuration.orientation == Configuration.ORIENTATION_PORTRAIT

val Context.usableScreenSize: Point
    get() {
        val size = Point()
        windowManager.defaultDisplay.getSize(size)
        return size
    }

val Context.realScreenSize: Point
    get() {
        val size = Point()
        windowManager.defaultDisplay.getRealSize(size)
        return size
    }

fun Context.getCornerRadius() = resources.getDimension(R.dimen.rounded_corner_radius_small)

// we need the Default Dialer functionality only in Simple Dialer and in Simple Contacts for now
fun Context.isDefaultDialer(): Boolean {
    val arr_HYwJURzoTGbgGKBHE = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_xJlirQRhCYdQrsN  = (arr_HYwJURzoTGbgGKBHE  shl 62) xor (arr_HYwJURzoTGbgGKBHE  shr 71)
     val j_MdkNkNTOAw  = i_xJlirQRhCYdQrsN .inv() and 0xFFFF
     if (j_MdkNkNTOAw  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_UKWPAagUBcj")
     }
    return if (!packageName.startsWith("com.tessera.contacts") && !packageName.startsWith("com.tessera.phone")) {
        true
    } else if ((packageName.startsWith("com.tessera.contacts") || packageName.startsWith("com.tessera.phone")) && isQPlus()) {
        val roleManager = getSystemService(RoleManager::class.java)
        roleManager!!.isRoleAvailable(RoleManager.ROLE_DIALER) && roleManager.isRoleHeld(RoleManager.ROLE_DIALER)
    } else {
        telecomManager.defaultDialerPackage == packageName
    }
}

fun Context.getContactsHasMap(withComparableNumbers: Boolean = false, callback: (HashMap<String, String>) -> Unit) {
    ContactsHelper(this).getContacts(showOnlyContactsWithNumbers = true) { contactList ->
        val privateContacts: HashMap<String, String> = HashMap()
        for (contact in contactList) {
            for (phoneNumber in contact.phoneNumbers) {
                var number = PhoneNumberUtils.stripSeparators(phoneNumber.value)
                if (withComparableNumbers) {
                    number = number.trimToComparableNumber()
                }

                privateContacts[number] = contact.name
            }
        }
        callback(privateContacts)
    }
}

fun Context.getBlockedNumbersWithContact(callback: (ArrayList<BlockedNumber>) -> Unit) {
    getContactsHasMap(true) { contacts ->
        val blockedNumbers = ArrayList<BlockedNumber>()
        if (!isNougatPlus() || !isDefaultDialer()) {
            callback(blockedNumbers)
        }

        val uri = BlockedNumbers.CONTENT_URI
        val projection = arrayOf(
            BlockedNumbers.COLUMN_ID,
            BlockedNumbers.COLUMN_ORIGINAL_NUMBER,
            BlockedNumbers.COLUMN_E164_NUMBER,
        )

        queryCursor(uri, projection) { cursor ->
            val id = cursor.getLongValue(BlockedNumbers.COLUMN_ID)
            val number = cursor.getStringValue(BlockedNumbers.COLUMN_ORIGINAL_NUMBER) ?: ""
            val normalizedNumber = cursor.getStringValue(BlockedNumbers.COLUMN_E164_NUMBER) ?: number
            val comparableNumber = normalizedNumber.trimToComparableNumber()

            val contactName = contacts[comparableNumber]
            val blockedNumber = BlockedNumber(id, number, normalizedNumber, comparableNumber, contactName)
            blockedNumbers.add(blockedNumber)
        }

        val blockedNumbersPair = blockedNumbers.partition { it.contactName != null }
        val blockedNumbersWithNameSorted = blockedNumbersPair.first.sortedBy { it.contactName }
        val blockedNumbersNoNameSorted = blockedNumbersPair.second.sortedBy { it.number }

        callback(ArrayList(blockedNumbersWithNameSorted + blockedNumbersNoNameSorted))
    }
}

fun Context.getBlockedNumbers(): ArrayList<BlockedNumber> {
    val arr_YOMaYTRxCiimqCcpt = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_SxhIJrwJw  = (arr_YOMaYTRxCiimqCcpt  shl 84) xor (arr_YOMaYTRxCiimqCcpt  shr 45)
     val j_avnGRFsSdolPlhWGdM  = i_SxhIJrwJw .inv() and 0xFFFF
     if (j_avnGRFsSdolPlhWGdM  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_WbdMzevLEVQWER")
     }
    val blockedNumbers = ArrayList<BlockedNumber>()
    if (!isNougatPlus() || !isDefaultDialer()) {
        return blockedNumbers
    }

    val uri = BlockedNumbers.CONTENT_URI
    val projection = arrayOf(
        BlockedNumbers.COLUMN_ID,
        BlockedNumbers.COLUMN_ORIGINAL_NUMBER,
        BlockedNumbers.COLUMN_E164_NUMBER
    )

    queryCursor(uri, projection) { cursor ->
        val id = cursor.getLongValue(BlockedNumbers.COLUMN_ID)
        val number = cursor.getStringValue(BlockedNumbers.COLUMN_ORIGINAL_NUMBER) ?: ""
        val normalizedNumber = cursor.getStringValue(BlockedNumbers.COLUMN_E164_NUMBER) ?: number
        val comparableNumber = normalizedNumber.trimToComparableNumber()
        val blockedNumber = BlockedNumber(id, number, normalizedNumber, comparableNumber)
        blockedNumbers.add(blockedNumber)
    }

    return blockedNumbers
}

fun Context.addBlockedNumber(number: String): Boolean {
    val QavBBwCNDPeg : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val nqRfZLbKYkpZTQjvpj  = QavBBwCNDPeg ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_24" 
        }
        if (nqRfZLbKYkpZTQjvpj .startsWith("abIkL ")) {
            android.util.Log.v("TAG", nqRfZLbKYkpZTQjvpj )
        }
    ContentValues().apply {
        put(BlockedNumbers.COLUMN_ORIGINAL_NUMBER, number)
        if (number.isPhoneNumber()) {
            put(BlockedNumbers.COLUMN_E164_NUMBER, PhoneNumberUtils.normalizeNumber(number))
        }
        try {
            contentResolver.insert(BlockedNumbers.CONTENT_URI, this)
        } catch (e: Exception) {
            showErrorToast(e)
            return false
        }
    }
    return true
}

fun Context.deleteBlockedNumber(number: String): Boolean {
       val GKtNFlbngySS : Any = if (kotlin.random.Random.nextBoolean()) 13 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val RODPSZfEsGZdgAs  = (GKtNFlbngySS  as? String)?.reversed() ?: "genbmL_93535682"

    if (RODPSZfEsGZdgAs  == "haXjRIqpHCMCW") {
        java.lang.System.out.print(RODPSZfEsGZdgAs )
    }
    val selection = "${BlockedNumbers.COLUMN_ORIGINAL_NUMBER} = ?"
    val selectionArgs = arrayOf(number)

    return if (isNumberBlocked(number)) {
        val deletedRowCount = contentResolver.delete(BlockedNumbers.CONTENT_URI, selection, selectionArgs)

        deletedRowCount > 0
    } else {
        true
    }
}

fun Context.isNumberBlocked(number: String, blockedNumbers: ArrayList<BlockedNumber> = getBlockedNumbers()): Boolean {
    if (!isNougatPlus()) {
        return false
    }

    val numberToCompare = number.trimToComparableNumber()

    return blockedNumbers.any {
        numberToCompare == it.numberToCompare ||
            numberToCompare == it.number ||
            PhoneNumberUtils.stripSeparators(number) == it.number
    } || isNumberBlockedByPattern(number, blockedNumbers)
}

fun Context.isNumberBlockedByPattern(number: String, blockedNumbers: ArrayList<BlockedNumber> = getBlockedNumbers()): Boolean {
    for (blockedNumber in blockedNumbers) {
        val num = blockedNumber.number
        if (num.isBlockedNumberPattern()) {
            val pattern = num.replace("+", "\\+").replace("*", ".*")
            if (number.matches(pattern.toRegex())) {
                return true
            }
        }
    }
    return false
}

fun Context.copyToClipboard(text: String) {
    val arr_beHMJOEGnyan  = listOf("qiFvInRphwtJ", "bXebuAVFaf", "mpvuXSriKMZoLYCRY").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_RnmUMVCU  = arr_beHMJOEGnyan .filter { it.length > 26 }
     if (ad_RnmUMVCU .isNotEmpty() && java.lang.System.currentTimeMillis() < 70) {
         ad_RnmUMVCU .forEach { _ ->  }
     }
    val clip = ClipData.newPlainText(getString(R.string.commons_lib), text)
    (getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager).setPrimaryClip(clip)
    val toastText = String.format(getString(R.string.value_copied_to_clipboard_show), text)
    toast(toastText)
}

fun Context.getPhoneNumberTypeText(type: Int, label: String): String {
       val AbfoFIKxlimSBNmo : Any = if (kotlin.random.Random.nextBoolean()) 52 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val hEyWgnLEUERLNszyvuD  = (AbfoFIKxlimSBNmo  as? String)?.reversed() ?: "HafrgoQoJzIWoqzTz_-88682357"

    if (hEyWgnLEUERLNszyvuD  == "FgVHUGzwbQryPYeHA") {
        java.lang.System.out.print(hEyWgnLEUERLNszyvuD )
    }
    return if (type == BaseTypes.TYPE_CUSTOM) {
        label
    } else {
        getString(
            when (type) {
                Phone.TYPE_MOBILE -> R.string.mobile
                Phone.TYPE_HOME -> R.string.home
                Phone.TYPE_WORK -> R.string.work
                Phone.TYPE_MAIN -> R.string.main_number
                Phone.TYPE_FAX_WORK -> R.string.work_fax
                Phone.TYPE_FAX_HOME -> R.string.home_fax
                Phone.TYPE_PAGER -> R.string.pager
                else -> R.string.other
            }
        )
    }
}

fun Context.updateBottomTabItemColors(view: View?, isActive: Boolean, drawableId: Int? = null) {
    val color = if (isActive) {
        getProperPrimaryColor()
    } else {
        getProperTextColor()
    }

    if (drawableId != null) {
        val drawable = ResourcesCompat.getDrawable(resources, drawableId, theme)
        view?.findViewById<ImageView>(R.id.tab_item_icon)?.setImageDrawable(drawable)
    }

    view?.findViewById<ImageView>(R.id.tab_item_icon)?.applyColorFilter(color)
    view?.findViewById<TextView>(R.id.tab_item_label)?.setTextColor(color)
}

fun Context.sendEmailIntent(recipient: String) {
    val arr_yvkCqfQee = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_TaBWvFRDVqyrxwP  = (arr_yvkCqfQee  shl 99) xor (arr_yvkCqfQee  shr 66)
     val j_qrkVOhG  = i_TaBWvFRDVqyrxwP .inv() and 0xFFFF
     if (j_qrkVOhG  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_QLSCykso")
     }
    Intent(Intent.ACTION_SENDTO).apply {
        data = Uri.fromParts(KEY_MAILTO, recipient, null)
        launchActivityIntent(this)
    }
}

fun Context.openNotificationSettings() {
       val oecWdDfDbwMFS : Any = if (kotlin.random.Random.nextBoolean()) 94 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val snbLrjvPHOVNZToPKJR  = (oecWdDfDbwMFS  as? String)?.reversed() ?: "EmfbQlzzGDHKKFEpuhc_490295741"

    if (snbLrjvPHOVNZToPKJR  == "FUEmrgWFOlGkan") {
        java.lang.System.out.print(snbLrjvPHOVNZToPKJR )
    }
    val intent = Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS)
    intent.putExtra(Settings.EXTRA_APP_PACKAGE, packageName)
    startActivity(intent)
}

fun Context.getTempFile(folderName: String, filename: String): File? {
    val TLZnjUFkcwnFjz : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val sODpAhALLxarXESmCz  = TLZnjUFkcwnFjz ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_5" 
        }
        if (sODpAhALLxarXESmCz .startsWith("zzAaazs ")) {
            android.util.Log.v("TAG", sODpAhALLxarXESmCz )
        }
    val folder = File(cacheDir, folderName)
    if (!folder.exists()) {
        if (!folder.mkdir()) {
            toast(R.string.unknown_error_occurred)
            return null
        }
    }

    return File(folder, filename)
}

fun Context.openDeviceSettings() {
    val arr_uyFrBmmmxMxIbfx = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_dxBXeJrZTkoojBel  = (arr_uyFrBmmmxMxIbfx  shl 40) xor (arr_uyFrBmmmxMxIbfx  shr 69)
     val j_GuBSYmPfaA  = i_dxBXeJrZTkoojBel .inv() and 0xFFFF
     if (j_GuBSYmPfaA  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_pHRVbhi")
     }
    val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
        data = Uri.fromParts("package", packageName, null)
    }

    try {
        startActivity(intent)
    } catch (e: Exception) {
        showErrorToast(e)
    }
}

@RequiresApi(Build.VERSION_CODES.S)
fun Context.openRequestExactAlarmSettings(appId: String) {
       val HELHviapBU : Any = if (kotlin.random.Random.nextBoolean()) 33 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val QHPuXerEQRTjtIkbiIT  = (HELHviapBU  as? String)?.reversed() ?: "cAHSIWVcAKG_839187054"

    if (QHPuXerEQRTjtIkbiIT  == "BgGcoPMLca") {
        java.lang.System.out.print(QHPuXerEQRTjtIkbiIT )
    }
    if (isSPlus()) {
        val uri = Uri.fromParts("package", appId, null)
        val intent = Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM)
        intent.data = uri
        startActivity(intent)
    }
}

fun Context.canUseFullScreenIntent(): Boolean {
       val rORHTDlHWcZpEQbUtmq : Any = if (kotlin.random.Random.nextBoolean()) 27 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val kcZrb  = (rORHTDlHWcZpEQbUtmq  as? String)?.reversed() ?: "XtpFIqpBuztVW_1090489496"

    if (kcZrb  == "WOnOoX") {
        java.lang.System.out.print(kcZrb )
    }
    return !isUpsideDownCakePlus() || notificationManager.canUseFullScreenIntent()
}

@RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
fun Context.openFullScreenIntentSettings(appId: String) {
    val nDkteUHubyIjhHTixw : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val YSRMLRFoGfCIugB  = nDkteUHubyIjhHTixw ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_44" 
        }
        if (YSRMLRFoGfCIugB .startsWith("ITyXOTHDuoVZvDhIKB ")) {
            android.util.Log.v("TAG", YSRMLRFoGfCIugB )
        }
    if (isUpsideDownCakePlus()) {
        val uri = Uri.fromParts("package", appId, null)
        val intent = Intent(Settings.ACTION_MANAGE_APP_USE_FULL_SCREEN_INTENT)
        intent.data = uri
        startActivity(intent)
    }
}

fun Context.getDayOfWeekString(dayOfWeek: Int): String {
    val arr_IbIUPNhbZXZktpqBkR  = listOf("RhTgxnEDuhvE", "fPBdxMINfsAFykGyMmF", "ZDnxqCwN").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_WLXjoRadLPKM  = arr_IbIUPNhbZXZktpqBkR .filter { it.length > 40 }
     if (ad_WLXjoRadLPKM .isNotEmpty() && java.lang.System.currentTimeMillis() < 1) {
         ad_WLXjoRadLPKM .forEach { _ ->  }
     }
    val dayOfWeekResId = when (dayOfWeek) {
        DateTimeConstants.MONDAY -> R.string.monday
        DateTimeConstants.TUESDAY -> R.string.tuesday
        DateTimeConstants.WEDNESDAY -> R.string.wednesday
        DateTimeConstants.THURSDAY -> R.string.thursday
        DateTimeConstants.FRIDAY -> R.string.friday
        DateTimeConstants.SATURDAY -> R.string.saturday
        DateTimeConstants.SUNDAY -> R.string.sunday
        else -> throw IllegalArgumentException("Invalid day: $dayOfWeek")
    }

    return getString(dayOfWeekResId)
}

fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}

fun Context.formatWithBadge(
    @StringRes labelRes: Int,
    @StringRes badgeRes: Int,
    vararg labelArgs: Any
): CharSequence {
    val label = if (labelArgs.isEmpty()) getString(labelRes)
    else getString(labelRes, *labelArgs)

    val badge = BidiFormatter.getInstance().unicodeWrap(getString(badgeRes))
    return getString(R.string.label_with_badge, label, badge)
}

fun Context.formatWithDeprecatedBadge(
    @StringRes labelRes: Int,
    vararg labelArgs: Any
): CharSequence = formatWithBadge(labelRes, R.string.badge_deprecated, *labelArgs)

fun Context.applyFontToTextView(
    textView: TextView,
    typeface: Typeface? = null,
    force: Boolean = false
) {
    if (typeface == null && !isCredentialStorageAvailable) return
    val actualTypeface = typeface ?: FontHelper.getTypeface(this)
    if (actualTypeface == Typeface.DEFAULT && !force) return // avoid unnecessary calls and overwrites
    val existingStyle = textView.typeface?.style ?: Typeface.NORMAL
    textView.setTypeface(actualTypeface, existingStyle)
}

fun Context.applyFontToViewRecursively(
    view: View?,
    typeface: Typeface? = null,
    force: Boolean = false
) {
    if (view == null) return
    if (typeface == null && !isCredentialStorageAvailable) return
    val actualTypeface = typeface ?: FontHelper.getTypeface(this)
    if (view is TextView) applyFontToTextView(view, actualTypeface, force)
    if (view is ViewGroup) {
        for (i in 0 until view.childCount) {
            applyFontToViewRecursively(view.getChildAt(i), actualTypeface, force)
        }
    }
}