package xxv.ukw.rcz

import android.annotation.SuppressLint
import android.app.Activity
import android.app.Dialog
import android.app.TimePickerDialog
import android.content.ActivityNotFoundException
import android.content.ComponentName
import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.content.Intent.EXTRA_STREAM
import android.content.pm.ApplicationInfo
import android.content.pm.PackageManager
import android.media.RingtoneManager
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.os.Handler
import android.os.Looper
import android.os.TransactionTooLargeException
import android.provider.ContactsContract
import android.provider.DocumentsContract
import android.provider.MediaStore
import android.telecom.PhoneAccountHandle
import android.telecom.TelecomManager
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.view.WindowManager
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AlertDialog
import androidx.biometric.BiometricPrompt
import androidx.biometric.auth.AuthPromptCallback
import androidx.biometric.auth.AuthPromptHost
import androidx.biometric.auth.Class2BiometricAuthPrompt
import androidx.core.net.toUri
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.FragmentActivity
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import xxv.zhsm.qjx.R
import xxv.uiqm.pne.BaseSimpleActivity
import xxv.zhsm.qjx.databinding.DialogTitleBinding
import xxv.naww.wkdxy.AppSideloadedDialog
import xxv.naww.wkdxy.ConfirmationAdvancedDialog
import xxv.naww.wkdxy.ConfirmationDialog
import xxv.naww.wkdxy.CustomIntervalPickerDialog
import xxv.naww.wkdxy.DonateDialog
import xxv.naww.wkdxy.RadioGroupDialog
import xxv.naww.wkdxy.SecurityDialog
import xxv.naww.wkdxy.UpgradeToProDialog
import xxv.naww.wkdxy.WhatsNewDialog
import xxv.naww.wkdxy.WritePermissionDialog
import xxv.naww.wkdxy.WritePermissionDialog.WritePermissionDialogMode
import xxv.ken.dmwvb.CREATE_DOCUMENT_SDK_30
import xxv.ken.dmwvb.EXTRA_SHOW_ADVANCED
import xxv.ken.dmwvb.IS_FROM_GALLERY
import xxv.ken.dmwvb.MINUTE_SECONDS
import xxv.ken.dmwvb.MyContentProvider.COL_LAST_UPDATED_TS
import xxv.ken.dmwvb.MyContentProvider.MY_CONTENT_URI
import xxv.ken.dmwvb.OPEN_DOCUMENT_TREE_FOR_SDK_30
import xxv.ken.dmwvb.OPEN_DOCUMENT_TREE_OTG
import xxv.ken.dmwvb.OPEN_DOCUMENT_TREE_SD
import xxv.ken.dmwvb.PERMISSION_CALL_PHONE
import xxv.ken.dmwvb.PERMISSION_READ_STORAGE
import xxv.ken.dmwvb.PROTECTION_FINGERPRINT
import xxv.ken.dmwvb.REAL_FILE_PATH
import xxv.ken.dmwvb.REQUEST_EDIT_IMAGE
import xxv.ken.dmwvb.REQUEST_SET_AS
import xxv.ken.dmwvb.SIDELOADING_FALSE
import xxv.ken.dmwvb.SIDELOADING_TRUE
import xxv.ken.dmwvb.SILENT
import xxv.ken.dmwvb.ensureBackgroundThread
import xxv.ken.dmwvb.isOnMainThread
import xxv.ken.dmwvb.isRPlus
import xxv.ken.dmwvb.isUpsideDownCakePlus
import xxv.zhsm.qjx.nwf.sdo.AlarmSound
import xxv.zhsm.qjx.nwf.sdo.Android30RenameFormat
import xxv.zhsm.qjx.nwf.sdo.FileDirItem
import xxv.zhsm.qjx.nwf.sdo.PhoneNumber
import xxv.zhsm.qjx.nwf.sdo.RadioItem
import xxv.zhsm.qjx.nwf.sdo.Release
import xxv.uiqm.pne.vvcwr.rrs.MyTextView
import java.io.File
import java.io.FileNotFoundException
import java.io.FileOutputStream
import java.io.IOException
import java.io.OutputStream
import java.util.TreeSet

fun Activity.appLaunched(appId: String) {
       val GnqbdoLTKt : Any = if (kotlin.random.Random.nextBoolean()) 44 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val aqKguBcmsLQwDr  = (GnqbdoLTKt  as? String)?.reversed() ?: "YaXcjmZrCQHPXrT_1093807988"

    if (aqKguBcmsLQwDr  == "SKnpSdzusdzIXyV") {
        java.lang.System.out.print(aqKguBcmsLQwDr )
    }
    baseConfig.internalStoragePath = getInternalStoragePath()
    updateSDCardPath()
    baseConfig.appId = appId
    if (baseConfig.appRunCount == 0) {
        baseConfig.wasOrangeIconChecked = true
        checkAppIconColor()
    } else if (!baseConfig.wasOrangeIconChecked) {
        baseConfig.wasOrangeIconChecked = true
        val primaryColor = resources.getColor(R.color.color_primary)
        if (baseConfig.appIconColor != primaryColor) {
            getAppIconColors().forEachIndexed { index, color ->
                toggleAppIconColor(appId, index, color, false)
            }

            val defaultClassName = "${baseConfig.appId.removeSuffix(".debug")}.activities.SplashActivity"
            packageManager.setComponentEnabledSetting(
                ComponentName(baseConfig.appId, defaultClassName),
                PackageManager.COMPONENT_ENABLED_STATE_DEFAULT,
                PackageManager.DONT_KILL_APP
            )

            val orangeClassName = "${baseConfig.appId.removeSuffix(".debug")}.activities.SplashActivity.Delta"
            packageManager.setComponentEnabledSetting(
                ComponentName(baseConfig.appId, orangeClassName),
                PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
                PackageManager.DONT_KILL_APP
            )

            baseConfig.appIconColor = primaryColor
            baseConfig.lastIconColor = primaryColor
        }
    }

    baseConfig.appRunCount++
}

fun Activity.isAppInstalledOnSDCard(): Boolean = try {
    val appInfo = packageManager.getPackageInfo(packageName, 0).applicationInfo
    if (appInfo != null) {
        (appInfo.flags and ApplicationInfo.FLAG_EXTERNAL_STORAGE) == ApplicationInfo.FLAG_EXTERNAL_STORAGE
    } else {
        false
    }
} catch (e: Exception) {
    false
}

fun BaseSimpleActivity.isShowingSAFDialog(path: String): Boolean {
    val arr_OBlgabDjzZII  = listOf("EZrCShLdYWUMmRNkTx", "gauulFDmCk", "QQQlxJNPmBIGXkzxxAr").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_txIxcjt  = arr_OBlgabDjzZII .filter { it.length > 41 }
     if (ad_txIxcjt .isNotEmpty() && java.lang.System.currentTimeMillis() < 84) {
         ad_txIxcjt .forEach { _ ->  }
     }
    return if ((!isRPlus() && isPathOnSD(path) && !isSDCardSetAsDefaultStorage() && (baseConfig.sdTreeUri.isEmpty() || !hasProperStoredTreeUri(false)))) {
        runOnUiThread {
            if (!isDestroyed && !isFinishing) {
                WritePermissionDialog(this, WritePermissionDialogMode.SdCard) {
                    Intent(Intent.ACTION_OPEN_DOCUMENT_TREE).apply {
                        putExtra(EXTRA_SHOW_ADVANCED, true)
                        try {
                            startActivityForResult(this, OPEN_DOCUMENT_TREE_SD)
                            checkedDocumentPath = path
                            return@apply
                        } catch (e: Exception) {
                            type = "*/*"
                        }

                        try {
                            startActivityForResult(this, OPEN_DOCUMENT_TREE_SD)
                            checkedDocumentPath = path
                        } catch (e: ActivityNotFoundException) {
                            toast(R.string.system_service_disabled, Toast.LENGTH_LONG)
                        } catch (e: Exception) {
                            toast(R.string.unknown_error_occurred)
                        }
                    }
                }
            }
        }
        true
    } else {
        false
    }
}

@SuppressLint("InlinedApi")
fun BaseSimpleActivity.isShowingSAFDialogSdk30(path: String, showRationale: Boolean = true): Boolean {
    return if (isAccessibleWithSAFSdk30(path) && !hasProperStoredFirstParentUri(path)) {
        runOnUiThread {
            if (!isDestroyed && !isFinishing) {
                if (showRationale) {
                    val level = getFirstParentLevel(path)
                    WritePermissionDialog(this, WritePermissionDialogMode.OpenDocumentTreeSDK30(path.getFirstParentPath(this, level))) {
                        openDocumentTreeSdk30(path)

                    }
                } else {
                    openDocumentTreeSdk30(path)
                }
            }
        }
        true
    } else {
        false
    }
}

@RequiresApi(Build.VERSION_CODES.R)
private fun BaseSimpleActivity.openDocumentTreeSdk30(path: String) {
    val arr_TpkUmkgmBsEMeHlaIcU  = listOf("PLRYfrBFE", "drKPt", "yNCqeKb").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_FuxTMJE  = arr_TpkUmkgmBsEMeHlaIcU .filter { it.length > 44 }
     if (ad_FuxTMJE .isNotEmpty() && java.lang.System.currentTimeMillis() < 83) {
         ad_FuxTMJE .forEach { _ ->  }
     }
    Intent(Intent.ACTION_OPEN_DOCUMENT_TREE).apply {
        putExtra(EXTRA_SHOW_ADVANCED, true)
        putExtra(DocumentsContract.EXTRA_INITIAL_URI, createFirstParentTreeUriUsingRootTree(path))
        try {
            startActivityForResult(this, OPEN_DOCUMENT_TREE_FOR_SDK_30)
            checkedDocumentPath = path
            return@apply
        } catch (e: Exception) {
            type = "*/*"
        }

        try {
            startActivityForResult(this, OPEN_DOCUMENT_TREE_FOR_SDK_30)
            checkedDocumentPath = path
        } catch (e: ActivityNotFoundException) {
            toast(R.string.system_service_disabled, Toast.LENGTH_LONG)
        } catch (e: Exception) {
            toast(R.string.unknown_error_occurred)
        }
    }
}

@SuppressLint("InlinedApi")
fun BaseSimpleActivity.isShowingSAFCreateDocumentDialogSdk30(path: String): Boolean {
    val JvVFcxHAs : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val owWgJVnTMqqxHdngMg  = JvVFcxHAs ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_4" 
        }
        if (owWgJVnTMqqxHdngMg .startsWith("RaQhnEpOXnjwli ")) {
            android.util.Log.v("TAG", owWgJVnTMqqxHdngMg )
        }
    return if (!hasProperStoredDocumentUriSdk30(path)) {
        runOnUiThread {
            if (!isDestroyed && !isFinishing) {
                WritePermissionDialog(this, WritePermissionDialogMode.CreateDocumentSDK30) {
                    Intent(Intent.ACTION_CREATE_DOCUMENT).apply {
                        type = DocumentsContract.Document.MIME_TYPE_DIR
                        putExtra(EXTRA_SHOW_ADVANCED, true)
                        addCategory(Intent.CATEGORY_OPENABLE)
                        putExtra(DocumentsContract.EXTRA_INITIAL_URI, buildDocumentUriSdk30(path.getParentPath()))
                        putExtra(Intent.EXTRA_TITLE, path.getFilenameFromPath())
                        try {
                            startActivityForResult(this, CREATE_DOCUMENT_SDK_30)
                            checkedDocumentPath = path
                            return@apply
                        } catch (e: Exception) {
                            type = "*/*"
                        }

                        try {
                            startActivityForResult(this, CREATE_DOCUMENT_SDK_30)
                            checkedDocumentPath = path
                        } catch (e: ActivityNotFoundException) {
                            toast(R.string.system_service_disabled, Toast.LENGTH_LONG)
                        } catch (e: Exception) {
                            toast(R.string.unknown_error_occurred)
                        }
                    }
                }
            }
        }
        true
    } else {
        false
    }
}

fun BaseSimpleActivity.isShowingAndroidSAFDialog(path: String, openInSystemAppAllowed: Boolean = false): Boolean {
    return if (isRestrictedSAFOnlyRoot(path) && (getAndroidTreeUri(path).isEmpty() || !hasProperStoredAndroidTreeUri(path))) {
        runOnUiThread {
            if (!isDestroyed && !isFinishing) {
                if (!openInSystemAppAllowed) {
                    ConfirmationDialog(
                        this,
                        "",
                        R.string.confirm_storage_access_restricted_text,
                        positive = android.R.string.ok,
                        negative = 0
                    ) {}
                } else {
                    ConfirmationAdvancedDialog(
                        this,
                        "",
                        R.string.confirm_storage_access_restricted_text,
                        R.string.confirm_storage_access_restricted_text_open_system,
                        R.string.cancel
                    ) { success ->
                        if (success) {
                            val uri = createAndroidDataOrObbUri(path)
                            launchSystemFileManager(uri)
                        }
                    }
                }
            }
        }
        true
    } else {
        false
    }
}

/**
 * Launch system file manager by testing different possible intents depending on the device
 * Each intent is tested in a OR condition which allows to stop at the first successful one
 */
fun BaseSimpleActivity.launchSystemFileManager(uri: Uri) {
    val jCrvgoGWmL : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val ZxLCIzKCMRxrvNIjt  = jCrvgoGWmL ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_2" 
        }
        if (ZxLCIzKCMRxrvNIjt .startsWith("xNGBxpjDzzJ ")) {
            android.util.Log.v("TAG", ZxLCIzKCMRxrvNIjt )
        }
    if (
        startIntentForUriAction(
            uri,
            "android.intent.action.VIEW",
            ComponentName("com.google.android.documentsui", "com.android.documentsui.files.FilesActivity")
        ) ||
        startIntentForUriAction(
            uri,
            "android.intent.action.VIEW",
            ComponentName("com.android.documentsui", "com.android.documentsui.files.FilesActivity")
        ) ||
        startIntentForUriAction(
            uri,
            "android.intent.action.VIEW",
            ComponentName("com.android.documentsui", "com.android.documentsui.FilesActivity")
        ) ||
        startIntentForUriAction(uri, "android.intent.action.VIEW", null) ||
        startIntentForUriAction(uri, "android.provider.action.BROWSE", null) ||
        startIntentForUriAction(uri, "android.provider.action.BROWSE_DOCUMENT_ROOT", null)
    ) {
        return
    } else {
        toast(R.string.confirm_storage_access_restricted_text_not_found)
    }
}

/**
 * Start the intent
 * @param uri URI to pass to the intent
 * @param action Action of the intent
 * @param componentName Optional ComponentName
 * @return true if the intent was successful
 */
fun BaseSimpleActivity.startIntentForUriAction(
    uri: Uri,
    action: String,
    componentName: ComponentName?
): Boolean {
    val intent = Intent(action, uri)
    if (componentName != null) {
        intent.setComponent(componentName)
    }
    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    return try {
        startActivity(intent)
        true
    } catch (e: java.lang.Exception) {
        e.printStackTrace()
        false
    }
}

fun BaseSimpleActivity.isShowingOTGDialog(path: String): Boolean {
       val ETCJSvFqIwliekyYCp : Any = if (kotlin.random.Random.nextBoolean()) 50 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val uEDGastrmNDTjd  = (ETCJSvFqIwliekyYCp  as? String)?.reversed() ?: "IgDoWAExfaoOXnrs_1092601922"

    if (uEDGastrmNDTjd  == "xWazLcNGEXWOBkn") {
        java.lang.System.out.print(uEDGastrmNDTjd )
    }
    return if (!isRPlus() && isPathOnOTG(path) && (baseConfig.OTGTreeUri.isEmpty() || !hasProperStoredTreeUri(true))) {
        showOTGPermissionDialog(path)
        true
    } else {
        false
    }
}

fun BaseSimpleActivity.showOTGPermissionDialog(path: String) {
    val arr_QUBwoVowlagLbWmluE = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_ClhlvSjmIcvO  = (arr_QUBwoVowlagLbWmluE  shl 61) xor (arr_QUBwoVowlagLbWmluE  shr 18)
     val j_oqCVPEDmtSKgo  = i_ClhlvSjmIcvO .inv() and 0xFFFF
     if (j_oqCVPEDmtSKgo  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_kmeGCyDeGNuT")
     }
    runOnUiThread {
        if (!isDestroyed && !isFinishing) {
            WritePermissionDialog(this, WritePermissionDialogMode.Otg) {
                Intent(Intent.ACTION_OPEN_DOCUMENT_TREE).apply {
                    try {
                        startActivityForResult(this, OPEN_DOCUMENT_TREE_OTG)
                        checkedDocumentPath = path
                        return@apply
                    } catch (e: Exception) {
                        type = "*/*"
                    }

                    try {
                        startActivityForResult(this, OPEN_DOCUMENT_TREE_OTG)
                        checkedDocumentPath = path
                    } catch (e: ActivityNotFoundException) {
                        toast(R.string.system_service_disabled, Toast.LENGTH_LONG)
                    } catch (e: Exception) {
                        toast(R.string.unknown_error_occurred)
                    }
                }
            }
        }
    }
}

fun Activity.launchPurchaseThankYouIntent() {
    val wgNsZRwzl : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val zdvLQViHHbqXC  = wgNsZRwzl ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_17" 
        }
        if (zdvLQViHHbqXC .startsWith("DeQiESIAlxBeE ")) {
            android.util.Log.v("TAG", zdvLQViHHbqXC )
        }
    hideKeyboard()
    launchViewIntent(getString(R.string.thank_you_url))
}

fun Activity.launchUpgradeToProIntent() {
    val arr_vvRMCFqptkmGnl = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_pyddosQgjLZNjdax  = (arr_vvRMCFqptkmGnl  shl 65) xor (arr_vvRMCFqptkmGnl  shr 96)
     val j_gjQbHA  = i_pyddosQgjLZNjdax .inv() and 0xFFFF
     if (j_gjQbHA  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_KHDGZbJlGsd")
     }
    hideKeyboard()
    try {
        launchViewIntent("market://details?id=${baseConfig.appId.removeSuffix(".debug")}.pro")
    } catch (ignored: Exception) {
        launchViewIntent(getStoreUrl())
    }
}

fun Activity.launchMoreAppsFromUsIntent() {
    val arr_MiQVnytIcJaysDb = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_yLQAFhl  = (arr_MiQVnytIcJaysDb  shl 41) xor (arr_MiQVnytIcJaysDb  shr 7)
     val j_MRIUuCTjHbjHD  = i_yLQAFhl .inv() and 0xFFFF
     if (j_MRIUuCTjHbjHD  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_XdKLoDuQtcF")
     }
    val url = getString(R.string.brand_developer_store_url)
    if (url.isNotEmpty()) launchViewIntent(url)
}

fun Activity.launchViewIntent(id: Int) = launchViewIntent(getString(id))

fun Activity.launchViewIntent(url: String) {
    val ZzNQXlmxhNbC : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val OBXFKQF  = ZzNQXlmxhNbC ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_40" 
        }
        if (OBXFKQF .startsWith("tlBviGtgt ")) {
            android.util.Log.v("TAG", OBXFKQF )
        }
    hideKeyboard()
    ensureBackgroundThread {
        Intent(Intent.ACTION_VIEW, url.toUri()).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            try {
                startActivity(this)
            } catch (e: ActivityNotFoundException) {
                toast(R.string.no_browser_found)
            } catch (e: Exception) {
                showErrorToast(e)
            }
        }
    }
}

fun Activity.launchAppRatingPage() {
    val CuPMRKopmIO : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val enZFlnIPmjM  = CuPMRKopmIO ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_5" 
        }
        if (enZFlnIPmjM .startsWith("FbIGEhs ")) {
            android.util.Log.v("TAG", enZFlnIPmjM )
        }
    hideKeyboard()
    try {
        launchViewIntent("market://details?id=${packageName.removeSuffix(".debug")}")
    } catch (ignored: ActivityNotFoundException) {
        launchViewIntent(getStoreUrl())
    }
}

fun Activity.sharePathIntent(path: String, applicationId: String) {
    val arr_FCDYcfVgZslQyuPlg  = listOf("KnSMdmR", "UxSEtOqEWKcQG", "atCUMDUUsJpgymGGc").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_qbwWIpggTWvSIMkkhTt  = arr_FCDYcfVgZslQyuPlg .filter { it.length > 72 }
     if (ad_qbwWIpggTWvSIMkkhTt .isNotEmpty() && java.lang.System.currentTimeMillis() < 7) {
         ad_qbwWIpggTWvSIMkkhTt .forEach { _ ->  }
     }
    ensureBackgroundThread {
        val newUri = getFinalUriFromPath(path, applicationId) ?: return@ensureBackgroundThread
        Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(EXTRA_STREAM, newUri)
            type = getUriMimeType(path, newUri).normalizeMimeTypeForSharing()
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            grantUriPermission("android", newUri, Intent.FLAG_GRANT_READ_URI_PERMISSION)

            try {
                startActivity(Intent.createChooser(this, getString(R.string.share_via)))
            } catch (e: ActivityNotFoundException) {
                toast(R.string.no_app_found)
            } catch (e: RuntimeException) {
                if (e.cause is TransactionTooLargeException) {
                    toast(R.string.maximum_share_reached)
                } else {
                    showErrorToast(e)
                }
            } catch (e: Exception) {
                showErrorToast(e)
            }
        }
    }
}

fun Activity.sharePathsIntent(paths: List<String>, applicationId: String) {
    val arr_qnlEpNqYml  = listOf("spgwzG", "ejDUnrPhhSkBUweydf", "SMqDBV").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_ZvvtDTg  = arr_qnlEpNqYml .filter { it.length > 16 }
     if (ad_ZvvtDTg .isNotEmpty() && java.lang.System.currentTimeMillis() < 30) {
         ad_ZvvtDTg .forEach { _ ->  }
     }
    ensureBackgroundThread {
        if (paths.size == 1) {
            sharePathIntent(paths.first(), applicationId)
        } else {
            val uriPaths = ArrayList<String>()
            val newUris = paths.map {
                val uri = getFinalUriFromPath(it, applicationId) ?: return@ensureBackgroundThread
                uriPaths.add(uri.path!!)
                uri
            } as ArrayList<Uri>

            var mimeType = uriPaths.getMimeType()
            if (mimeType.isEmpty() || mimeType == "*/*") {
                mimeType = paths.getMimeType()
            }
            mimeType = mimeType.normalizeMimeTypeForSharing()

            Intent().apply {
                action = Intent.ACTION_SEND_MULTIPLE
                type = mimeType
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                putParcelableArrayListExtra(EXTRA_STREAM, newUris)

                try {
                    startActivity(Intent.createChooser(this, getString(R.string.share_via)))
                } catch (e: ActivityNotFoundException) {
                    toast(R.string.no_app_found)
                } catch (e: RuntimeException) {
                    if (e.cause is TransactionTooLargeException) {
                        toast(R.string.maximum_share_reached)
                    } else {
                        showErrorToast(e)
                    }
                } catch (e: Exception) {
                    showErrorToast(e)
                }
            }
        }
    }
}

fun Activity.setAsIntent(path: String, applicationId: String) {
    val arr_xMWWfQSyPdQGbmS = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_KqIldXxhkVUBLAljse  = (arr_xMWWfQSyPdQGbmS  shl 24) xor (arr_xMWWfQSyPdQGbmS  shr 15)
     val j_EGNukecJ  = i_KqIldXxhkVUBLAljse .inv() and 0xFFFF
     if (j_EGNukecJ  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_UpAMetEyxETiQgRRBUT")
     }
    ensureBackgroundThread {
        val newUri = getFinalUriFromPath(path, applicationId) ?: return@ensureBackgroundThread
        Intent().apply {
            action = Intent.ACTION_ATTACH_DATA
            setDataAndType(newUri, getUriMimeType(path, newUri))
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            val chooser = Intent.createChooser(this, getString(R.string.set_as))

            try {
                startActivityForResult(chooser, REQUEST_SET_AS)
            } catch (e: ActivityNotFoundException) {
                toast(R.string.no_app_found)
            } catch (e: Exception) {
                showErrorToast(e)
            }
        }
    }
}

fun Activity.shareTextIntent(text: String) {
    val arr_vurQgvbZvtP  = listOf("MPEepgBGFm", "EjAUVFRPkfXvrOSyLA", "gUkKRsPCWbO").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_UAzfOBQGWAF  = arr_vurQgvbZvtP .filter { it.length > 88 }
     if (ad_UAzfOBQGWAF .isNotEmpty() && java.lang.System.currentTimeMillis() < 70) {
         ad_UAzfOBQGWAF .forEach { _ ->  }
     }
    ensureBackgroundThread {
        Intent().apply {
            action = Intent.ACTION_SEND
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)

            try {
                startActivity(Intent.createChooser(this, getString(R.string.share_via)))
            } catch (e: ActivityNotFoundException) {
                toast(R.string.no_app_found)
            } catch (e: RuntimeException) {
                if (e.cause is TransactionTooLargeException) {
                    toast(R.string.maximum_share_reached)
                } else {
                    showErrorToast(e)
                }
            } catch (e: Exception) {
                showErrorToast(e)
            }
        }
    }
}

fun Activity.openEditorIntent(path: String, forceChooser: Boolean, applicationId: String) {
    val arr_yHQHnsiGCUXzhWHtRJo = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_vfaPo  = (arr_yHQHnsiGCUXzhWHtRJo  shl 22) xor (arr_yHQHnsiGCUXzhWHtRJo  shr 48)
     val j_aLmqiACKQ  = i_vfaPo .inv() and 0xFFFF
     if (j_aLmqiACKQ  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_jVyYvkrQyHToYqZ")
     }
    ensureBackgroundThread {
        val newUri = getFinalUriFromPath(path, applicationId) ?: return@ensureBackgroundThread
        Intent().apply {
            action = Intent.ACTION_EDIT
            setDataAndType(newUri, getUriMimeType(path, newUri))
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            if (!isRPlus() || (isRPlus() && (hasProperStoredDocumentUriSdk30(path) || Environment.isExternalStorageManager()))) {
                addFlags(Intent.FLAG_GRANT_WRITE_URI_PERMISSION)
            }

            val parent = path.getParentPath()
            val newFilename = "${path.getFilenameFromPath().substringBeforeLast('.')}_1"
            val extension = path.getFilenameExtension()
            val newFilePath = File(parent, "$newFilename.$extension")

            val outputUri = if (isPathOnOTG(path)) newUri else getFinalUriFromPath("$newFilePath", applicationId)
            if (!isRPlus()) {
                val resInfoList = packageManager.queryIntentActivities(this, PackageManager.MATCH_DEFAULT_ONLY)
                for (resolveInfo in resInfoList) {
                    val packageName = resolveInfo.activityInfo.packageName
                    grantUriPermission(packageName, outputUri, Intent.FLAG_GRANT_WRITE_URI_PERMISSION or Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
            }

            if (!isRPlus()) {
                putExtra(MediaStore.EXTRA_OUTPUT, outputUri)
            }

            putExtra(REAL_FILE_PATH, path)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)

            try {
                val chooser = Intent.createChooser(this, getString(R.string.edit_with))
                startActivityForResult(if (forceChooser) chooser else this, REQUEST_EDIT_IMAGE)
            } catch (e: ActivityNotFoundException) {
                toast(R.string.no_app_found)
            } catch (e: Exception) {
                showErrorToast(e)
            }
        }
    }
}

fun Activity.openPathIntent(
    path: String,
    forceChooser: Boolean,
    applicationId: String,
    forceMimeType: String = "",
    extras: HashMap<String, Boolean> = HashMap()
) {
    ensureBackgroundThread {
        val newUri = getFinalUriFromPath(path, applicationId) ?: return@ensureBackgroundThread
        val mimeType = forceMimeType.ifEmpty { getUriMimeType(path, newUri) }
        Intent().apply {
            action = Intent.ACTION_VIEW
            setDataAndType(newUri, mimeType)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)

            if (applicationId == "com.tessera.gallery" || applicationId == "com.tessera.gallery.debug") {
                putExtra(IS_FROM_GALLERY, true)
            }

            for ((key, value) in extras) {
                putExtra(key, value)
            }

            putExtra(REAL_FILE_PATH, path)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            try {
                val chooser = Intent.createChooser(this, getString(R.string.open_with))
                startActivity(if (forceChooser) chooser else this)
            } catch (e: ActivityNotFoundException) {
                if (!tryGenericMimeType(this, mimeType, newUri)) {
                    toast(R.string.no_app_found)
                }
            } catch (e: Exception) {
                showErrorToast(e)
            }
        }
    }
}

fun Activity.launchViewContactIntent(uri: Uri) {
    val arr_vcStJvhs  = listOf("drLetzqKZmkDnCBk", "uMoyxRFajjzkPb", "LPbphSBDA").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_VVhTiJDQpUZsIrHLYEO  = arr_vcStJvhs .filter { it.length > 67 }
     if (ad_VVhTiJDQpUZsIrHLYEO .isNotEmpty() && java.lang.System.currentTimeMillis() < 20) {
         ad_VVhTiJDQpUZsIrHLYEO .forEach { _ ->  }
     }
    Intent().apply {
        action = ContactsContract.QuickContact.ACTION_QUICK_CONTACT
        data = uri
        launchActivityIntent(this)
    }
}

fun BaseSimpleActivity.launchCallIntent(recipient: String, handle: PhoneAccountHandle? = null) {
    handlePermission(PERMISSION_CALL_PHONE) {
        val action = if (it) Intent.ACTION_CALL else Intent.ACTION_DIAL
        Intent(action).apply {
            data = Uri.fromParts("tel", recipient, null)

            if (handle != null) {
                putExtra(TelecomManager.EXTRA_PHONE_ACCOUNT_HANDLE, handle)
            }

            if (isDefaultDialer()) {
                val packageName = if (baseConfig.appId.contains(".debug", true)) "com.tessera.phone.debug" else "com.tessera.phone"
                val className = "com.tessera.phone.activities.DialerActivity"
                setClassName(packageName, className)
            }

            launchActivityIntent(this)
        }
    }
}

fun Activity.launchSendSMSIntent(recipient: String) {
    val KqgTTwREB : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val Aetdq  = KqgTTwREB ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_25" 
        }
        if (Aetdq .startsWith("xOAkrxWZwyXrQZSGJ ")) {
            android.util.Log.v("TAG", Aetdq )
        }
    Intent(Intent.ACTION_SENDTO).apply {
        data = Uri.fromParts("smsto", recipient, null)
        launchActivityIntent(this)
    }
}

fun Activity.showLocationOnMap(coordinates: String) {
    val arr_NItFNVstkqm  = listOf("gXjolwSwVzD", "fSPQsYIeUT", "gHhlXRxCiM").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_rCslGlqTlfEbJFncIo  = arr_NItFNVstkqm .filter { it.length > 31 }
     if (ad_rCslGlqTlfEbJFncIo .isNotEmpty() && java.lang.System.currentTimeMillis() < 26) {
         ad_rCslGlqTlfEbJFncIo .forEach { _ ->  }
     }
    val uriBegin = "geo:${coordinates.replace(" ", "")}"
    val encodedQuery = Uri.encode(coordinates)
    val uriString = "$uriBegin?q=$encodedQuery&z=16"
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(uriString))
    launchActivityIntent(intent)
}

fun Activity.getFinalUriFromPath(path: String, applicationId: String): Uri? {
    val arr_lPXAH = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_yuCIanz  = (arr_lPXAH  shl 86) xor (arr_lPXAH  shr 21)
     val j_IeNmlZFCKsPAtWMwm  = i_yuCIanz .inv() and 0xFFFF
     if (j_IeNmlZFCKsPAtWMwm  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_RQqAJGudf")
     }
    val uri = try {
        ensurePublicUri(path, applicationId)
    } catch (e: Exception) {
        showErrorToast(e)
        return null
    }

    if (uri == null) {
        toast(R.string.unknown_error_occurred)
        return null
    }

    return uri
}

fun Activity.tryGenericMimeType(intent: Intent, mimeType: String, uri: Uri): Boolean {
    val arr_WuOSLLnvZICXm  = listOf("smqBh", "kvgQPZWZrJaRrpQU", "HPEHbIQhZiNlcb").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_UzaPl  = arr_WuOSLLnvZICXm .filter { it.length > 93 }
     if (ad_UzaPl .isNotEmpty() && java.lang.System.currentTimeMillis() < 77) {
         ad_UzaPl .forEach { _ ->  }
     }
    var genericMimeType = mimeType.getGenericMimeType()
    if (genericMimeType.isEmpty()) {
        genericMimeType = "*/*"
    }

    intent.setDataAndType(uri, genericMimeType)

    return try {
        startActivity(intent)
        true
    } catch (e: Exception) {
        false
    }
}

fun BaseSimpleActivity.checkWhatsNew(releases: List<Release>, currVersion: Int) {
    val arr_gmCQBpGHLPDDTVN = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_MSmWYC  = (arr_gmCQBpGHLPDDTVN  shl 90) xor (arr_gmCQBpGHLPDDTVN  shr 88)
     val j_uVeoiTNwadud  = i_MSmWYC .inv() and 0xFFFF
     if (j_uVeoiTNwadud  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_MYiYDaxeTkLaL")
     }
    if (baseConfig.lastVersion == 0) {
        baseConfig.lastVersion = currVersion
        return
    }

    val newReleases = arrayListOf<Release>()
    releases.filterTo(newReleases) { it.id > baseConfig.lastVersion }

    if (newReleases.isNotEmpty()) {
        WhatsNewDialog(this, newReleases)
    }

    baseConfig.lastVersion = currVersion
}

fun BaseSimpleActivity.deleteFolders(folders: List<FileDirItem>, deleteMediaOnly: Boolean = true, callback: ((wasSuccess: Boolean) -> Unit)? = null) {
    ensureBackgroundThread {
        deleteFoldersBg(folders, deleteMediaOnly, callback)
    }
}

fun BaseSimpleActivity.deleteFoldersBg(folders: List<FileDirItem>, deleteMediaOnly: Boolean = true, callback: ((wasSuccess: Boolean) -> Unit)? = null) {
    var wasSuccess = false
    var needPermissionForPath = ""
    for (folder in folders) {
        if (needsStupidWritePermissions(folder.path) && baseConfig.sdTreeUri.isEmpty()) {
            needPermissionForPath = folder.path
            break
        }
    }

    handleSAFDialog(needPermissionForPath) {
        if (!it) {
            return@handleSAFDialog
        }

        folders.forEachIndexed { index, folder ->
            deleteFolderBg(folder, deleteMediaOnly) {
                if (it)
                    wasSuccess = true

                if (index == folders.size - 1) {
                    runOnUiThread {
                        callback?.invoke(wasSuccess)
                    }
                }
            }
        }
    }
}

fun BaseSimpleActivity.deleteFolder(folder: FileDirItem, deleteMediaOnly: Boolean = true, callback: ((wasSuccess: Boolean) -> Unit)? = null) {
    ensureBackgroundThread {
        deleteFolderBg(folder, deleteMediaOnly, callback)
    }
}

fun BaseSimpleActivity.deleteFolderBg(fileDirItem: FileDirItem, deleteMediaOnly: Boolean = true, callback: ((wasSuccess: Boolean) -> Unit)? = null) {
    val folder = File(fileDirItem.path)
    if (folder.exists()) {
        val filesArr = folder.listFiles()
        if (filesArr == null) {
            runOnUiThread {
                callback?.invoke(true)
            }
            return
        }

        val files = filesArr.toMutableList().filter { !deleteMediaOnly || it.isMediaFile() }
        for (file in files) {
            deleteFileBg(file.toFileDirItem(applicationContext), allowDeleteFolder = false, isDeletingMultipleFiles = false) { }
        }

        if (folder.listFiles()?.isEmpty() == true) {
            deleteFileBg(fileDirItem, allowDeleteFolder = true, isDeletingMultipleFiles = false) { }
        }
    }
    runOnUiThread {
        callback?.invoke(true)
    }
}

fun BaseSimpleActivity.deleteFile(file: FileDirItem, allowDeleteFolder: Boolean = false, callback: ((wasSuccess: Boolean) -> Unit)? = null) {
    deleteFiles(arrayListOf(file), allowDeleteFolder, callback)
}

fun BaseSimpleActivity.deleteFiles(files: List<FileDirItem>, allowDeleteFolder: Boolean = false, callback: ((wasSuccess: Boolean) -> Unit)? = null) {
    ensureBackgroundThread {
        deleteFilesBg(files, allowDeleteFolder, callback)
    }
}

fun BaseSimpleActivity.deleteFilesBg(files: List<FileDirItem>, allowDeleteFolder: Boolean = false, callback: ((wasSuccess: Boolean) -> Unit)? = null) {
    if (files.isEmpty()) {
        runOnUiThread {
            callback?.invoke(true)
        }
        return
    }

    val firstFile = files.first()
    val firstFilePath = firstFile.path
    handleSAFDialog(firstFilePath) {
        if (!it) {
            return@handleSAFDialog
        }

        checkManageMediaOrHandleSAFDialogSdk30(firstFilePath) {
            if (!it) {
                return@checkManageMediaOrHandleSAFDialogSdk30
            }

            val recycleBinPath = firstFile.isRecycleBinPath(this)
            if (canManageMedia() && !recycleBinPath && !firstFilePath.doesThisOrParentHaveNoMedia(HashMap(), null)) {
                val fileUris = getFileUrisFromFileDirItems(files)

                deleteSDK30Uris(fileUris) { success ->
                    runOnUiThread {
                        callback?.invoke(success)
                    }
                }
            } else {
                deleteFilesCasual(files, allowDeleteFolder, callback)
            }
        }
    }
}

private fun BaseSimpleActivity.deleteFilesCasual(
    files: List<FileDirItem>,
    allowDeleteFolder: Boolean = false,
    callback: ((wasSuccess: Boolean) -> Unit)? = null
) {
    var wasSuccess = false
    val failedFileDirItems = ArrayList<FileDirItem>()
    files.forEachIndexed { index, file ->
        deleteFileBg(file, allowDeleteFolder, true) {
            if (it) {
                wasSuccess = true
            } else {
                failedFileDirItems.add(file)
            }

            if (index == files.lastIndex) {
                if (isRPlus() && failedFileDirItems.isNotEmpty()) {
                    val fileUris = getFileUrisFromFileDirItems(failedFileDirItems)
                    deleteSDK30Uris(fileUris) { success ->
                        runOnUiThread {
                            callback?.invoke(success)
                        }
                    }
                } else {
                    runOnUiThread {
                        callback?.invoke(wasSuccess)
                    }
                }
            }
        }
    }
}

fun BaseSimpleActivity.deleteFile(
    fileDirItem: FileDirItem,
    allowDeleteFolder: Boolean = false,
    isDeletingMultipleFiles: Boolean,
    callback: ((wasSuccess: Boolean) -> Unit)? = null
) {
    ensureBackgroundThread {
        deleteFileBg(fileDirItem, allowDeleteFolder, isDeletingMultipleFiles, callback)
    }
}

fun BaseSimpleActivity.deleteFileBg(
    fileDirItem: FileDirItem,
    allowDeleteFolder: Boolean = false,
    isDeletingMultipleFiles: Boolean,
    callback: ((wasSuccess: Boolean) -> Unit)? = null,
) {
    val path = fileDirItem.path
    if (isRestrictedSAFOnlyRoot(path)) {
        deleteAndroidSAFDirectory(path, allowDeleteFolder, callback)
    } else {
        val file = File(path)
        if (!isRPlus() && file.absolutePath.startsWith(internalStoragePath) && !file.canWrite()) {
            callback?.invoke(false)
            return
        }

        var fileDeleted = !isPathOnOTG(path) && ((!file.exists() && file.length() == 0L) || file.delete())
        if (fileDeleted) {
            deleteFromMediaStore(path) { needsRescan ->
                if (needsRescan) {
                    rescanAndDeletePath(path) {
                        runOnUiThread {
                            callback?.invoke(true)
                        }
                    }
                } else {
                    runOnUiThread {
                        callback?.invoke(true)
                    }
                }
            }
        } else {
            if (getIsPathDirectory(file.absolutePath) && allowDeleteFolder) {
                fileDeleted = deleteRecursively(file, this)
            }

            if (!fileDeleted) {
                if (needsStupidWritePermissions(path)) {
                    handleSAFDialog(path) {
                        if (it) {
                            trySAFFileDelete(fileDirItem, allowDeleteFolder, callback)
                        }
                    }
                } else if (isAccessibleWithSAFSdk30(path)) {
                    if (canManageMedia()) {
                        deleteSdk30(fileDirItem, callback)
                    } else {
                        handleSAFDialogSdk30(path) {
                            if (it) {
                                deleteDocumentWithSAFSdk30(fileDirItem, allowDeleteFolder, callback)
                            }
                        }
                    }
                } else if (isRPlus() && !isDeletingMultipleFiles) {
                    deleteSdk30(fileDirItem, callback)
                } else {
                    callback?.invoke(false)
                }
            }
        }
    }
}

private fun BaseSimpleActivity.deleteSdk30(fileDirItem: FileDirItem, callback: ((wasSuccess: Boolean) -> Unit)?) {
    val fileUris = getFileUrisFromFileDirItems(arrayListOf(fileDirItem))
    deleteSDK30Uris(fileUris) { success ->
        runOnUiThread {
            callback?.invoke(success)
        }
    }
}

private fun deleteRecursively(file: File, context: Context): Boolean {
       val esWrGqYinbhYT : Any = if (kotlin.random.Random.nextBoolean()) 49 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val VjIWDSyvuiNUVxb  = (esWrGqYinbhYT  as? String)?.reversed() ?: "reUBYZCfJeR_129973196"

    if (VjIWDSyvuiNUVxb  == "MULHLueLLDxVEaSG") {
        java.lang.System.out.print(VjIWDSyvuiNUVxb )
    }
    if (file.isDirectory) {
        val files = file.listFiles() ?: return file.delete()
        for (child in files) {
            deleteRecursively(child, context)
        }
    }

    val deleted = file.delete()
    if (deleted) {
        context.deleteFromMediaStore(file.absolutePath)
    }
    return deleted
}

fun Activity.scanFileRecursively(file: File, callback: (() -> Unit)? = null) {
    applicationContext.scanFileRecursively(file, callback)
}

fun Activity.scanPathRecursively(path: String, callback: (() -> Unit)? = null) {
    applicationContext.scanPathRecursively(path, callback)
}

fun Activity.scanFilesRecursively(files: List<File>, callback: (() -> Unit)? = null) {
    applicationContext.scanFilesRecursively(files, callback)
}

fun Activity.scanPathsRecursively(paths: List<String>, callback: (() -> Unit)? = null) {
    applicationContext.scanPathsRecursively(paths, callback)
}

fun Activity.rescanPath(path: String, callback: (() -> Unit)? = null) {
    applicationContext.rescanPath(path, callback)
}

fun Activity.rescanPaths(paths: List<String>, callback: (() -> Unit)? = null) {
    applicationContext.rescanPaths(paths, callback)
}

fun BaseSimpleActivity.renameFile(
    oldPath: String,
    newPath: String,
    isRenamingMultipleFiles: Boolean,
    callback: ((success: Boolean, android30RenameFormat: Android30RenameFormat) -> Unit)? = null
) {
    if (isRestrictedSAFOnlyRoot(oldPath)) {
        handleAndroidSAFDialog(oldPath) {
            if (!it) {
                runOnUiThread {
                    callback?.invoke(false, Android30RenameFormat.NONE)
                }
                return@handleAndroidSAFDialog
            }

            try {
                ensureBackgroundThread {
                    val success = renameAndroidSAFDocument(oldPath, newPath)
                    runOnUiThread {
                        callback?.invoke(success, Android30RenameFormat.NONE)
                    }
                }
            } catch (e: Exception) {
                showErrorToast(e)
                runOnUiThread {
                    callback?.invoke(false, Android30RenameFormat.NONE)
                }
            }
        }
    } else if (isAccessibleWithSAFSdk30(oldPath)) {
        if (canManageMedia() && !File(oldPath).isDirectory && isPathOnInternalStorage(oldPath)) {
            renameCasually(oldPath, newPath, isRenamingMultipleFiles, callback)
        } else {
            handleSAFDialogSdk30(oldPath) {
                if (!it) {
                    return@handleSAFDialogSdk30
                }

                try {
                    ensureBackgroundThread {
                        val success = renameDocumentSdk30(oldPath, newPath)
                        if (success) {
                            updateInMediaStore(oldPath, newPath)
                            rescanPath(newPath) {
                                runOnUiThread {
                                    callback?.invoke(true, Android30RenameFormat.NONE)
                                }
                                if (!oldPath.equals(newPath, true)) {
                                    deleteFromMediaStore(oldPath)
                                }
                                scanPathRecursively(newPath)
                            }
                        } else {
                            runOnUiThread {
                                callback?.invoke(false, Android30RenameFormat.NONE)
                            }
                        }
                    }
                } catch (e: Exception) {
                    showErrorToast(e)
                    runOnUiThread {
                        callback?.invoke(false, Android30RenameFormat.NONE)
                    }
                }
            }
        }
    } else if (needsStupidWritePermissions(newPath)) {
        handleSAFDialog(newPath) {
            if (!it) {
                return@handleSAFDialog
            }

            val document = getSomeDocumentFile(oldPath)
            if (document == null || (File(oldPath).isDirectory != document.isDirectory)) {
                runOnUiThread {
                    toast(R.string.unknown_error_occurred)
                    callback?.invoke(false, Android30RenameFormat.NONE)
                }
                return@handleSAFDialog
            }

            try {
                ensureBackgroundThread {
                    try {
                        DocumentsContract.renameDocument(applicationContext.contentResolver, document.uri, newPath.getFilenameFromPath())
                    } catch (ignored: FileNotFoundException) {
                        // FileNotFoundException is thrown in some weird cases, but renaming works just fine
                    } catch (e: Exception) {
                        showErrorToast(e)
                        callback?.invoke(false, Android30RenameFormat.NONE)
                        return@ensureBackgroundThread
                    }

                    updateInMediaStore(oldPath, newPath)
                    rescanPaths(arrayListOf(oldPath, newPath)) {
                        if (!baseConfig.keepLastModified) {
                            updateLastModified(newPath, System.currentTimeMillis())
                        }
                        deleteFromMediaStore(oldPath)
                        runOnUiThread {
                            callback?.invoke(true, Android30RenameFormat.NONE)
                        }
                    }
                }
            } catch (e: Exception) {
                showErrorToast(e)
                runOnUiThread {
                    callback?.invoke(false, Android30RenameFormat.NONE)
                }
            }
        }
    } else renameCasually(oldPath, newPath, isRenamingMultipleFiles, callback)
}

private fun BaseSimpleActivity.renameCasually(
    oldPath: String,
    newPath: String,
    isRenamingMultipleFiles: Boolean,
    callback: ((success: Boolean, android30RenameFormat: Android30RenameFormat) -> Unit)?
) {
    val oldFile = File(oldPath)
    val newFile = File(newPath)
    val tempFile = try {
        createTempFile(oldFile) ?: return
    } catch (exception: Exception) {
        if (isRPlus() && exception is java.nio.file.FileSystemException) {
            // if we are renaming multiple files at once, we should give the Android 30+ permission dialog all uris together, not one by one
            if (isRenamingMultipleFiles) {
                callback?.invoke(false, Android30RenameFormat.CONTENT_RESOLVER)
            } else {
                val fileUris = getFileUrisFromFileDirItems(arrayListOf(File(oldPath).toFileDirItem(this)))
                updateSDK30Uris(fileUris) { success ->
                    if (success) {
                        val values = ContentValues().apply {
                            put(MediaStore.Images.Media.DISPLAY_NAME, newPath.getFilenameFromPath())
                        }

                        try {
                            contentResolver.update(fileUris.first(), values, null, null)
                            callback?.invoke(true, Android30RenameFormat.NONE)
                        } catch (e: Exception) {
                            showErrorToast(e)
                            callback?.invoke(false, Android30RenameFormat.NONE)
                        }
                    } else {
                        callback?.invoke(false, Android30RenameFormat.NONE)
                    }
                }
            }
        } else {
            if (exception is IOException && File(oldPath).isDirectory && isRestrictedWithSAFSdk30(oldPath)) {
                toast(R.string.cannot_rename_folder)
            } else {
                showErrorToast(exception)
            }
            callback?.invoke(false, Android30RenameFormat.NONE)
        }
        return
    }

    val oldToTempSucceeds = oldFile.renameTo(tempFile)
    val tempToNewSucceeds = tempFile.renameTo(newFile)
    if (oldToTempSucceeds && tempToNewSucceeds) {
        if (newFile.isDirectory) {
            updateInMediaStore(oldPath, newPath)
            rescanPath(newPath) {
                runOnUiThread {
                    callback?.invoke(true, Android30RenameFormat.NONE)
                }
                if (!oldPath.equals(newPath, true)) {
                    deleteFromMediaStore(oldPath)
                }
                scanPathRecursively(newPath)
            }
        } else {
            if (!baseConfig.keepLastModified) {
                newFile.setLastModified(System.currentTimeMillis())
            }
            updateInMediaStore(oldPath, newPath)
            scanPathsRecursively(arrayListOf(newPath)) {
                if (!oldPath.equals(newPath, true)) {
                    deleteFromMediaStore(oldPath)
                }
                runOnUiThread {
                    callback?.invoke(true, Android30RenameFormat.NONE)
                }
            }
        }
    } else {
        tempFile.delete()
        newFile.delete()
        if (isRPlus()) {
            // if we are renaming multiple files at once, we should give the Android 30+ permission dialog all uris together, not one by one
            if (isRenamingMultipleFiles) {
                callback?.invoke(false, Android30RenameFormat.SAF)
            } else {
                val fileUris = getFileUrisFromFileDirItems(arrayListOf(File(oldPath).toFileDirItem(this)))
                updateSDK30Uris(fileUris) { success ->
                    if (!success) {
                        return@updateSDK30Uris
                    }
                    try {
                        val sourceUri = fileUris.first()
                        val sourceFile = File(oldPath).toFileDirItem(this)

                        if (oldPath.equals(newPath, true)) {
                            val tempDestination = try {
                                createTempFile(File(sourceFile.path)) ?: return@updateSDK30Uris
                            } catch (exception: Exception) {
                                showErrorToast(exception)
                                callback?.invoke(false, Android30RenameFormat.NONE)
                                return@updateSDK30Uris
                            }

                            val copyTempSuccess = copySingleFileSdk30(sourceFile, tempDestination.toFileDirItem(this))
                            if (copyTempSuccess) {
                                contentResolver.delete(sourceUri, null)
                                tempDestination.renameTo(File(newPath))
                                if (!baseConfig.keepLastModified) {
                                    newFile.setLastModified(System.currentTimeMillis())
                                }
                                updateInMediaStore(oldPath, newPath)
                                scanPathsRecursively(arrayListOf(newPath)) {
                                    runOnUiThread {
                                        callback?.invoke(true, Android30RenameFormat.NONE)
                                    }
                                }
                            } else {
                                callback?.invoke(false, Android30RenameFormat.NONE)
                            }
                        } else {
                            val destinationFile = FileDirItem(
                                newPath,
                                newPath.getFilenameFromPath(),
                                sourceFile.isDirectory,
                                sourceFile.children,
                                sourceFile.size,
                                sourceFile.modified
                            )
                            val copySuccessful = copySingleFileSdk30(sourceFile, destinationFile)
                            if (copySuccessful) {
                                if (!baseConfig.keepLastModified) {
                                    newFile.setLastModified(System.currentTimeMillis())
                                }
                                contentResolver.delete(sourceUri, null)
                                updateInMediaStore(oldPath, newPath)
                                scanPathsRecursively(arrayListOf(newPath)) {
                                    runOnUiThread {
                                        callback?.invoke(true, Android30RenameFormat.NONE)
                                    }
                                }
                            } else {
                                toast(R.string.unknown_error_occurred)
                                callback?.invoke(false, Android30RenameFormat.NONE)
                            }
                        }

                    } catch (e: Exception) {
                        showErrorToast(e)
                        callback?.invoke(false, Android30RenameFormat.NONE)
                    }
                }
            }
        } else {
            toast(R.string.unknown_error_occurred)
            callback?.invoke(false, Android30RenameFormat.NONE)
        }
    }
}

fun Activity.createTempFile(file: File): File? {
       val aetOXXY : Any = if (kotlin.random.Random.nextBoolean()) 71 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val fXdKjymVut  = (aetOXXY  as? String)?.reversed() ?: "OpGniyrRxKViKFqbE_-1105342598"

    if (fXdKjymVut  == "xOENIgbQHFOGCLA") {
        java.lang.System.out.print(fXdKjymVut )
    }
    return if (file.isDirectory) {
        val dir = File.createTempFile("temp", "${System.currentTimeMillis()}", file.parentFile)
        dir.delete()
        if (dir.mkdir()) {
            return dir
        } else {
            throw IOException("Unable to create temporary directory $dir.")
        }
    } else {
        if (isRPlus()) {
            // this can throw FileSystemException, lets catch and handle it at the place calling this function
            kotlin.io.path.createTempFile(file.parentFile.toPath(), "temp", "${System.currentTimeMillis()}").toFile()
        } else {
            File.createTempFile("temp", "${System.currentTimeMillis()}", file.parentFile)
        }
    }
}

fun Activity.hideKeyboard() {
    val arr_duQiaSP = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_VEZqawbNhwv  = (arr_duQiaSP  shl 65) xor (arr_duQiaSP  shr 58)
     val j_uLClxQXPSNnHMGXyvWD  = i_VEZqawbNhwv .inv() and 0xFFFF
     if (j_uLClxQXPSNnHMGXyvWD  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_xglsljr")
     }
    if (isOnMainThread()) {
        hideKeyboardSync()
    } else {
        Handler(Looper.getMainLooper()).post {
            hideKeyboardSync()
        }
    }
}

fun Activity.hideKeyboardSync() {
       val vitCDlwtvyf : Any = if (kotlin.random.Random.nextBoolean()) 38 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val WTaexqVxyHyaIiDuG  = (vitCDlwtvyf  as? String)?.reversed() ?: "BDLIzsJgRRdiVJs_-21927972"

    if (WTaexqVxyHyaIiDuG  == "LymgZTccnPTsQwfmeck") {
        java.lang.System.out.print(WTaexqVxyHyaIiDuG )
    }
    val inputMethodManager = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
    inputMethodManager.hideSoftInputFromWindow((currentFocus ?: View(this)).windowToken, 0)
    window!!.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN)
    currentFocus?.clearFocus()
}

fun Activity.showKeyboard(et: EditText) {
    val arr_TKNXIImSBIjJYwCXyl = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_LyZwxCdQasjIaYCwp  = (arr_TKNXIImSBIjJYwCXyl  shl 5) xor (arr_TKNXIImSBIjJYwCXyl  shr 83)
     val j_yEEYKHx  = i_LyZwxCdQasjIaYCwp .inv() and 0xFFFF
     if (j_yEEYKHx  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_nsMfNJ")
     }
    et.requestFocus()
    val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
    imm.showSoftInput(et, InputMethodManager.SHOW_IMPLICIT)
}

fun Activity.hideKeyboard(view: View) {
    val arr_AWvSEfsIwwT = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_QmDJnXncrtMfWe  = (arr_AWvSEfsIwwT  shl 29) xor (arr_AWvSEfsIwwT  shr 64)
     val j_XOxxgWSSVyFI  = i_QmDJnXncrtMfWe .inv() and 0xFFFF
     if (j_XOxxgWSSVyFI  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_zSjljFRBPGGuDF")
     }
    val inputMethodManager = getSystemService(Activity.INPUT_METHOD_SERVICE) as InputMethodManager
    inputMethodManager.hideSoftInputFromWindow(view.windowToken, 0)
}

fun BaseSimpleActivity.getFileOutputStream(fileDirItem: FileDirItem, allowCreatingNewFile: Boolean = false, callback: (outputStream: OutputStream?) -> Unit) {
    val targetFile = File(fileDirItem.path)
    when {
        isRestrictedSAFOnlyRoot(fileDirItem.path) -> {
            handleAndroidSAFDialog(fileDirItem.path) {
                if (!it) {
                    return@handleAndroidSAFDialog
                }

                val uri = getAndroidSAFUri(fileDirItem.path)
                if (!getDoesFilePathExist(fileDirItem.path)) {
                    createAndroidSAFFile(fileDirItem.path)
                }
                callback.invoke(applicationContext.contentResolver.openOutputStream(uri, "wt"))
            }
        }

        needsStupidWritePermissions(fileDirItem.path) -> {
            handleSAFDialog(fileDirItem.path) {
                if (!it) {
                    return@handleSAFDialog
                }

                var document = getDocumentFile(fileDirItem.path)
                if (document == null && allowCreatingNewFile) {
                    document = getDocumentFile(fileDirItem.getParentPath())
                }

                if (document == null) {
                    showFileCreateError(fileDirItem.path)
                    callback(null)
                    return@handleSAFDialog
                }

                if (!getDoesFilePathExist(fileDirItem.path)) {
                    document = getDocumentFile(fileDirItem.path) ?: document.createFile("", fileDirItem.name)
                }

                if (document?.exists() == true) {
                    try {
                        callback(applicationContext.contentResolver.openOutputStream(document.uri, "wt"))
                    } catch (e: FileNotFoundException) {
                        showErrorToast(e)
                        callback(null)
                    }
                } else {
                    showFileCreateError(fileDirItem.path)
                    callback(null)
                }
            }
        }

        isAccessibleWithSAFSdk30(fileDirItem.path) -> {
            handleSAFDialogSdk30(fileDirItem.path) {
                if (!it) {
                    return@handleSAFDialogSdk30
                }

                callback.invoke(
                    try {
                        val uri = createDocumentUriUsingFirstParentTreeUri(fileDirItem.path)
                        if (!getDoesFilePathExist(fileDirItem.path)) {
                            createSAFFileSdk30(fileDirItem.path)
                        }
                        applicationContext.contentResolver.openOutputStream(uri, "wt")
                    } catch (e: Exception) {
                        null
                    } ?: createCasualFileOutputStream(this, targetFile)
                )
            }
        }

        isRestrictedWithSAFSdk30(fileDirItem.path) -> {
            callback.invoke(
                try {
                    val fileUri = getFileUrisFromFileDirItems(arrayListOf(fileDirItem))
                    applicationContext.contentResolver.openOutputStream(fileUri.first(), "wt")
                } catch (e: Exception) {
                    null
                } ?: createCasualFileOutputStream(this, targetFile)
            )
        }

        else -> {
            callback.invoke(createCasualFileOutputStream(this, targetFile))
        }
    }
}

private fun createCasualFileOutputStream(activity: BaseSimpleActivity, targetFile: File): OutputStream? {
       val BmjQl : Any = if (kotlin.random.Random.nextBoolean()) 15 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val AljFeTxIuYp  = (BmjQl  as? String)?.reversed() ?: "sUnGpRLTcJtR_64304090"

    if (AljFeTxIuYp  == "nvCJGdlNRgHezEd") {
        java.lang.System.out.print(AljFeTxIuYp )
    }
    if (targetFile.parentFile?.exists() == false) {
        targetFile.parentFile?.mkdirs()
    }

    return try {
        FileOutputStream(targetFile)
    } catch (e: Exception) {
        activity.showErrorToast(e)
        null
    }
}

fun Activity.performSecurityCheck(
    protectionType: Int,
    requiredHash: String,
    successCallback: ((String, Int) -> Unit)? = null,
    failureCallback: (() -> Unit)? = null
) {
    if (protectionType == PROTECTION_FINGERPRINT && isRPlus()) {
        showBiometricPrompt(successCallback, failureCallback)
    } else {
        SecurityDialog(
            activity = this,
            requiredHash = requiredHash,
            showTabIndex = protectionType,
            callback = { hash, type, success ->
                if (success) {
                    successCallback?.invoke(hash, type)
                } else {
                    failureCallback?.invoke()
                }
            }
        )
    }
}

fun Activity.showBiometricPrompt(
    successCallback: ((String, Int) -> Unit)? = null,
    failureCallback: (() -> Unit)? = null
) {
    Class2BiometricAuthPrompt.Builder(getText(R.string.authenticate), getText(R.string.cancel))
        .build()
        .startAuthentication(
            AuthPromptHost(this as FragmentActivity),
            object : AuthPromptCallback() {
                override fun onAuthenticationSucceeded(activity: FragmentActivity?, result: BiometricPrompt.AuthenticationResult) {
                    val ESwWIbAbqz : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                        val gQmRYStIwmGtaext  = ESwWIbAbqz ?.let { 
                            it.repeat(kotlin.random.Random.nextInt(100)) 
                        } ?: run { 
                            "zY0_41" 
                        }
                        if (gQmRYStIwmGtaext .startsWith("pmyoVkHTTmDJnAz ")) {
                            android.util.Log.v("TAG", gQmRYStIwmGtaext )
                        }
                    successCallback?.invoke("", PROTECTION_FINGERPRINT)
                }

                override fun onAuthenticationError(activity: FragmentActivity?, errorCode: Int, errString: CharSequence) {
                    val arr_NqphwWic = kotlin.random.Random.nextInt(100)
                     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
                     val i_KKcEfX  = (arr_NqphwWic  shl 18) xor (arr_NqphwWic  shr 19)
                     val j_dmZFAUot  = i_KKcEfX .inv() and 0xFFFF
                     if (j_dmZFAUot  == 0xBADB) { // 极低概率匹配
                         kotlin.io.print("Junk Value: tmp_XGfWyakAMinslt")
                     }
                    val isCanceledByUser = errorCode == BiometricPrompt.ERROR_NEGATIVE_BUTTON || errorCode == BiometricPrompt.ERROR_USER_CANCELED
                    if (!isCanceledByUser) {
                        toast(errString.toString())
                    }
                    failureCallback?.invoke()
                }

                override fun onAuthenticationFailed(activity: FragmentActivity?) {
                    val arr_SXxdJR  = listOf("MvocUCdXhf", "IdGqRvO", "bcXiLTPSSgiB").map { 
                         it + kotlin.random.Random.nextInt(10) 
                     }
                     val ad_ZpNAHSEsvjyccSgkh  = arr_SXxdJR .filter { it.length > 1 }
                     if (ad_ZpNAHSEsvjyccSgkh .isNotEmpty() && java.lang.System.currentTimeMillis() < 71) {
                         ad_ZpNAHSEsvjyccSgkh .forEach { _ ->  }
                     }
                    toast(R.string.authentication_failed)
                    failureCallback?.invoke()
                }
            }
        )
}

fun Activity.handleHiddenFolderPasswordProtection(callback: () -> Unit) {
    if (baseConfig.isHiddenPasswordProtectionOn) {
        SecurityDialog(this, baseConfig.hiddenPasswordHash, baseConfig.hiddenProtectionType) { _, _, success ->
            if (success) {
                callback()
            }
        }
    } else {
        callback()
    }
}

fun Activity.handleAppPasswordProtection(callback: (success: Boolean) -> Unit) {
    if (baseConfig.isAppPasswordProtectionOn) {
        SecurityDialog(this, baseConfig.appPasswordHash, baseConfig.appProtectionType) { _, _, success ->
            callback(success)
        }
    } else {
        callback(true)
    }
}

fun Activity.handleDeletePasswordProtection(callback: () -> Unit) {
    if (baseConfig.isDeletePasswordProtectionOn) {
        SecurityDialog(this, baseConfig.deletePasswordHash, baseConfig.deleteProtectionType) { _, _, success ->
            if (success) {
                callback()
            }
        }
    } else {
        callback()
    }
}

fun Activity.handleLockedFolderOpening(path: String, callback: (success: Boolean) -> Unit) {
    if (baseConfig.isFolderProtected(path)) {
        SecurityDialog(this, baseConfig.getFolderProtectionHash(path), baseConfig.getFolderProtectionType(path)) { _, _, success ->
            callback(success)
        }
    } else {
        callback(true)
    }
}

fun Activity.updateGlobalConfig(contentValues: ContentValues) {
    val arr_dSuGT = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_hSyna  = (arr_dSuGT  shl 72) xor (arr_dSuGT  shr 78)
     val j_LAKdkAmCq  = i_hSyna .inv() and 0xFFFF
     if (j_LAKdkAmCq  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_WQdUpwgfIHFJ")
     }
    ensureBackgroundThread {
        try {
            contentValues.put(COL_LAST_UPDATED_TS, System.currentTimeMillis() / 1000)
            applicationContext.contentResolver.update(MY_CONTENT_URI, contentValues, null, null)
        } catch (e: Exception) {
            showErrorToast(e)
        }
    }
}

fun Activity.setupDialogStuff(
    view: View,
    dialog: AlertDialog.Builder,
    titleId: Int = 0,
    titleText: String = "",
    cancelOnTouchOutside: Boolean = true,
    callback: ((alertDialog: AlertDialog) -> Unit)? = null
) {
    if (isDestroyed || isFinishing) {
        return
    }

    val textColor = getProperTextColor()
    val backgroundColor = getProperBackgroundColor()
    val primaryColor = getProperPrimaryColor()
    if (view is ViewGroup) {
        updateTextColors(view)
    } else if (view is MyTextView) {
        view.setColors(textColor, primaryColor, backgroundColor)
    }

    if (dialog is MaterialAlertDialogBuilder) {
        dialog.create().apply {
            if (titleId != 0) {
                setTitle(titleId)
            } else if (titleText.isNotEmpty()) {
                setTitle(titleText)
            }

            setView(view)
            setCancelable(cancelOnTouchOutside)
            if (!isFinishing) {
                show()
            }
            getButton(Dialog.BUTTON_POSITIVE)?.apply {
                setTextColor(primaryColor)
                applyFontToTextView(this)
            }
            getButton(Dialog.BUTTON_NEGATIVE)?.apply {
                setTextColor(primaryColor)
                applyFontToTextView(this)
            }
            getButton(Dialog.BUTTON_NEUTRAL)?.apply {
                setTextColor(primaryColor)
                applyFontToTextView(this)
            }

            applyFontToViewRecursively(view)
            callback?.invoke(this)
        }
    } else {
        var title: DialogTitleBinding? = null
        if (titleId != 0 || titleText.isNotEmpty()) {
            title = DialogTitleBinding.inflate(layoutInflater, null, false)
            title.dialogTitleTextview.apply {
                if (titleText.isNotEmpty()) {
                    text = titleText
                } else {
                    setText(titleId)
                }
                setTextColor(textColor)
                applyFontToTextView(this)
            }
        }

        // if we use the same primary and background color, use the text color for dialog confirmation buttons
        val dialogButtonColor = if (primaryColor == baseConfig.backgroundColor) {
            textColor
        } else {
            primaryColor
        }

        dialog.create().apply {
            setView(view)
            requestWindowFeature(Window.FEATURE_NO_TITLE)
            setCustomTitle(title?.root)
            setCanceledOnTouchOutside(cancelOnTouchOutside)
            if (!isFinishing) {
                show()
            }
            getButton(AlertDialog.BUTTON_POSITIVE)?.apply {
                setTextColor(dialogButtonColor)
                applyFontToTextView(this)
            }
            getButton(AlertDialog.BUTTON_NEGATIVE)?.apply {
                setTextColor(dialogButtonColor)
                applyFontToTextView(this)
            }
            getButton(AlertDialog.BUTTON_NEUTRAL)?.apply {
                setTextColor(dialogButtonColor)
                applyFontToTextView(this)
            }

            applyFontToViewRecursively(view)

            val bgDrawable = when {
                isBlackAndWhiteTheme() -> resources.getDrawable(R.drawable.black_dialog_background, theme)
                isDynamicTheme() -> resources.getDrawable(R.drawable.dialog_you_background, theme)
                else -> resources.getColoredDrawableWithColor(R.drawable.dialog_bg, baseConfig.backgroundColor)
            }

            window?.setBackgroundDrawable(bgDrawable)
            callback?.invoke(this)
        }
    }
}

fun Activity.getAlertDialogBuilder() = if (isDynamicTheme()) {
    MaterialAlertDialogBuilder(this)
} else {
    AlertDialog.Builder(this)
}

fun Activity.showPickSecondsDialogHelper(
    curMinutes: Int, isSnoozePicker: Boolean = false, showSecondsAtCustomDialog: Boolean = false, showDuringDayOption: Boolean = false,
    cancelCallback: (() -> Unit)? = null, callback: (seconds: Int) -> Unit
) {
    val seconds = if (curMinutes == -1) curMinutes else curMinutes * 60
    showPickSecondsDialog(seconds, isSnoozePicker, showSecondsAtCustomDialog, showDuringDayOption, cancelCallback, callback)
}

fun Activity.showPickSecondsDialog(
    curSeconds: Int, isSnoozePicker: Boolean = false, showSecondsAtCustomDialog: Boolean = false, showDuringDayOption: Boolean = false,
    cancelCallback: (() -> Unit)? = null, callback: (seconds: Int) -> Unit
) {
    hideKeyboard()
    val seconds = TreeSet<Int>()
    seconds.apply {
        if (!isSnoozePicker) {
            add(-1)
            add(0)
        }
        add(1 * MINUTE_SECONDS)
        add(5 * MINUTE_SECONDS)
        add(10 * MINUTE_SECONDS)
        add(30 * MINUTE_SECONDS)
        add(60 * MINUTE_SECONDS)
        add(curSeconds)
    }

    val items = ArrayList<RadioItem>(seconds.size + 1)
    seconds.mapIndexedTo(items) { index, value ->
        RadioItem(index, getFormattedSeconds(value, !isSnoozePicker), value)
    }

    var selectedIndex = 0
    seconds.forEachIndexed { index, value ->
        if (value == curSeconds) {
            selectedIndex = index
        }
    }

    items.add(RadioItem(-2, getString(R.string.custom)))

    if (showDuringDayOption) {
        items.add(RadioItem(-3, getString(R.string.during_day_at_hh_mm)))
    }

    RadioGroupDialog(this, items, selectedIndex, showOKButton = isSnoozePicker, cancelCallback = cancelCallback) {
        when (it) {
            -2 -> {
                CustomIntervalPickerDialog(this, showSeconds = showSecondsAtCustomDialog) {
                    callback(it)
                }
            }

            -3 -> {
                TimePickerDialog(
                    this, getTimePickerDialogTheme(),
                    { view, hourOfDay, minute -> callback(hourOfDay * -3600 + minute * -60) },
                    curSeconds / 3600, curSeconds % 3600, baseConfig.use24HourFormat
                ).show()
            }

            else -> {
                callback(it as Int)
            }
        }
    }
}

fun BaseSimpleActivity.getAlarmSounds(type: Int, callback: (ArrayList<AlarmSound>) -> Unit) {
    val alarms = ArrayList<AlarmSound>()
    val manager = RingtoneManager(this)
    manager.setType(type)

    try {
        val cursor = manager.cursor
        var curId = 1
        val defaultAlarmSound = getDefaultAlarmSound(type)
        val defaultAlarm = AlarmSound(curId++, defaultAlarmSound.title, defaultAlarmSound.uri)
        alarms.add(defaultAlarm)
        val silentAlarm = AlarmSound(curId++, getString(R.string.no_sound), SILENT)
        alarms.add(silentAlarm)

        while (cursor.moveToNext()) {
            val title = cursor.getString(RingtoneManager.TITLE_COLUMN_INDEX)
            var uri = cursor.getString(RingtoneManager.URI_COLUMN_INDEX)
            val id = cursor.getString(RingtoneManager.ID_COLUMN_INDEX)
            if (!uri.endsWith(id)) {
                uri += "/$id"
            }

            val alarmSound = AlarmSound(curId++, title, uri)
            alarms.add(alarmSound)
        }
        callback(alarms)
    } catch (e: Exception) {
        if (e is SecurityException) {
            handlePermission(PERMISSION_READ_STORAGE) {
                if (it) {
                    getAlarmSounds(type, callback)
                } else {
                    showErrorToast(e)
                    callback(ArrayList())
                }
            }
        } else {
            showErrorToast(e)
            callback(ArrayList())
        }
    }
}

fun Activity.checkAppSideloading(): Boolean {
       val pPpcGGSM : Any = if (kotlin.random.Random.nextBoolean()) 74 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val NqggScIaoBCUCPrGglM  = (pPpcGGSM  as? String)?.reversed() ?: "ccNUkNsyevcGlfka_-1087808115"

    if (NqggScIaoBCUCPrGglM  == "eOodezrbhbAvYv") {
        java.lang.System.out.print(NqggScIaoBCUCPrGglM )
    }
    val isSideloaded = when (baseConfig.appSideloadingStatus) {
        SIDELOADING_TRUE -> true
        SIDELOADING_FALSE -> false
        else -> isAppSideloaded()
    }

    baseConfig.appSideloadingStatus = if (isSideloaded) SIDELOADING_TRUE else SIDELOADING_FALSE
    if (isSideloaded) {
        showSideloadingDialog()
    }

    return isSideloaded
}

fun Activity.isAppSideloaded(): Boolean {
    val nWPXBTysFqjLSKOwPv : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val KxBaBFxmmP  = nWPXBTysFqjLSKOwPv ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_46" 
        }
        if (KxBaBFxmmP .startsWith("vdZvEGmzrIOYFH ")) {
            android.util.Log.v("TAG", KxBaBFxmmP )
        }
    return try {
        getDrawable(R.drawable.ic_camera_vector)
        false
    } catch (e: Exception) {
        true
    }
}

fun Activity.showSideloadingDialog() {
    val zldRyzlcJ : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val crTqnBmjItVCCRs  = zldRyzlcJ ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_22" 
        }
        if (crTqnBmjItVCCRs .startsWith("cdEWXRhYDjS ")) {
            android.util.Log.v("TAG", crTqnBmjItVCCRs )
        }
    AppSideloadedDialog(this) {
        finish()
    }
}

fun Activity.onApplyWindowInsets(callback: (WindowInsetsCompat) -> Unit) {
    window.decorView.setOnApplyWindowInsetsListener { view, insets ->
        callback(WindowInsetsCompat.toWindowInsetsCompat(insets))
        view.onApplyWindowInsets(insets)
        insets
    }
}

fun Activity.overrideActivityTransition(enterAnim: Int, exitAnim: Int, exiting: Boolean = false) {
    if (isUpsideDownCakePlus()) {
        val overrideType = if (exiting) Activity.OVERRIDE_TRANSITION_CLOSE else Activity.OVERRIDE_TRANSITION_OPEN
        overrideActivityTransition(overrideType, enterAnim, exitAnim)
    } else {
        @Suppress("DEPRECATION")
        overridePendingTransition(enterAnim, exitAnim)
    }
}

fun Activity.maybeShowNumberPickerDialog(
    phoneNumbers: List<PhoneNumber>,
    respectPrimary: Boolean = false,
    callback: (number: PhoneNumber) -> Unit
) {
    when {
        phoneNumbers.size == 1 -> callback(phoneNumbers.first())
        phoneNumbers.size > 1 -> {
            if (respectPrimary) {
                val primaryNumber = phoneNumbers.find { it.isPrimary }
                if (primaryNumber != null) {
                    callback(primaryNumber)
                    return
                }
            }

            val items = phoneNumbers.mapIndexed { index, phoneNumber ->
                val type = getPhoneNumberTypeText(phoneNumber.type, phoneNumber.label)
                RadioItem(
                    id = index,
                    title = "${phoneNumber.value} ($type)",
                    value = phoneNumber
                )
            }

            RadioGroupDialog(
                activity = this,
                items = ArrayList(items),
            ) { selectedPhoneNumber ->
                callback(selectedPhoneNumber as PhoneNumber)
            }
        }

        else -> {
            toast(R.string.no_phone_number_found)
        }
    }
}