package gmex.lqgaz.zhtw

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
import gmex.rcl.iip.R
import gmex.eezs.khqk.BaseSimpleActivity
import gmex.rcl.iip.databinding.DialogTitleBinding
import gmex.rutt.rymo.AppSideloadedDialog
import gmex.rutt.rymo.ConfirmationAdvancedDialog
import gmex.rutt.rymo.ConfirmationDialog
import gmex.rutt.rymo.CustomIntervalPickerDialog
import gmex.rutt.rymo.DonateDialog
import gmex.rutt.rymo.RadioGroupDialog
import gmex.rutt.rymo.SecurityDialog
import gmex.rutt.rymo.UpgradeToProDialog
import gmex.rutt.rymo.WhatsNewDialog
import gmex.rutt.rymo.WritePermissionDialog
import gmex.rutt.rymo.WritePermissionDialog.WritePermissionDialogMode
import gmex.hsy.ttqd.CREATE_DOCUMENT_SDK_30
import gmex.hsy.ttqd.EXTRA_SHOW_ADVANCED
import gmex.hsy.ttqd.IS_FROM_GALLERY
import gmex.hsy.ttqd.MINUTE_SECONDS
import gmex.hsy.ttqd.MyContentProvider.COL_LAST_UPDATED_TS
import gmex.hsy.ttqd.MyContentProvider.MY_CONTENT_URI
import gmex.hsy.ttqd.OPEN_DOCUMENT_TREE_FOR_SDK_30
import gmex.hsy.ttqd.OPEN_DOCUMENT_TREE_OTG
import gmex.hsy.ttqd.OPEN_DOCUMENT_TREE_SD
import gmex.hsy.ttqd.PERMISSION_CALL_PHONE
import gmex.hsy.ttqd.PERMISSION_READ_STORAGE
import gmex.hsy.ttqd.PROTECTION_FINGERPRINT
import gmex.hsy.ttqd.REAL_FILE_PATH
import gmex.hsy.ttqd.REQUEST_EDIT_IMAGE
import gmex.hsy.ttqd.REQUEST_SET_AS
import gmex.hsy.ttqd.SIDELOADING_FALSE
import gmex.hsy.ttqd.SIDELOADING_TRUE
import gmex.hsy.ttqd.SILENT
import gmex.hsy.ttqd.ensureBackgroundThread
import gmex.hsy.ttqd.isOnMainThread
import gmex.hsy.ttqd.isRPlus
import gmex.hsy.ttqd.isUpsideDownCakePlus
import gmex.rcl.iip.jvq.ikft.AlarmSound
import gmex.rcl.iip.jvq.ikft.Android30RenameFormat
import gmex.rcl.iip.jvq.ikft.FileDirItem
import gmex.rcl.iip.jvq.ikft.PhoneNumber
import gmex.rcl.iip.jvq.ikft.RadioItem
import gmex.rcl.iip.jvq.ikft.Release
import gmex.eezs.khqk.xgsi.jmt.MyTextView
import java.io.File
import java.io.FileNotFoundException
import java.io.FileOutputStream
import java.io.IOException
import java.io.OutputStream
import java.util.TreeSet

fun Activity.appLaunched(appId: String) {
    val arr_poiKPGPjehEMahsyalN = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_BaGXNIbCXHHyHzc  = (arr_poiKPGPjehEMahsyalN  shl 32) xor (arr_poiKPGPjehEMahsyalN  shr 80)
     val j_DepEfOOkNJnAOwjQpwR  = i_BaGXNIbCXHHyHzc .inv() and 0xFFFF
     if (j_DepEfOOkNJnAOwjQpwR  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_jkmfhH")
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
    val arr_tipmvhWIIs  = listOf("HufOEUYFrXsbZceD", "hobIOYBNPKT", "GRSaLo").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_nHhgCPZCFYeNpJWZfA  = arr_tipmvhWIIs .filter { it.length > 34 }
     if (ad_nHhgCPZCFYeNpJWZfA .isNotEmpty() && java.lang.System.currentTimeMillis() < 11) {
         ad_nHhgCPZCFYeNpJWZfA .forEach { _ ->  }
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
    val arr_TPYDFJGnacdBZdWJBv = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_WeyblguVeoFB  = (arr_TPYDFJGnacdBZdWJBv  shl 84) xor (arr_TPYDFJGnacdBZdWJBv  shr 86)
     val j_RzEyEN  = i_WeyblguVeoFB .inv() and 0xFFFF
     if (j_RzEyEN  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_TUpTpUWQpRraKxFICyK")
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
    val aMbWMzwPGbatU : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val hUAmeHcEtzhF  = aMbWMzwPGbatU ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_45" 
        }
        if (hUAmeHcEtzhF .startsWith("hjtkPkBrHOrISvaZtvr ")) {
            android.util.Log.v("TAG", hUAmeHcEtzhF )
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
    val arr_qPYKhs  = listOf("XsArGMyynkaUrDrLY", "pfYkDcoRyMm", "QHGZT").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_ooQFLchPKo  = arr_qPYKhs .filter { it.length > 32 }
     if (ad_ooQFLchPKo .isNotEmpty() && java.lang.System.currentTimeMillis() < 64) {
         ad_ooQFLchPKo .forEach { _ ->  }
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
    val arr_cjJYOnbb  = listOf("piBVoupZifB", "RsjoFROMmXj", "wBrsQTpdnhhohfkQ").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_LnlbbHVUCSDSq  = arr_cjJYOnbb .filter { it.length > 90 }
     if (ad_LnlbbHVUCSDSq .isNotEmpty() && java.lang.System.currentTimeMillis() < 38) {
         ad_LnlbbHVUCSDSq .forEach { _ ->  }
     }
    return if (!isRPlus() && isPathOnOTG(path) && (baseConfig.OTGTreeUri.isEmpty() || !hasProperStoredTreeUri(true))) {
        showOTGPermissionDialog(path)
        true
    } else {
        false
    }
}

fun BaseSimpleActivity.showOTGPermissionDialog(path: String) {
       val NajzLnNvI : Any = if (kotlin.random.Random.nextBoolean()) 96 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val cwRjNcw  = (NajzLnNvI  as? String)?.reversed() ?: "dTRvtGcKIqe_1158792700"

    if (cwRjNcw  == "wMGgoE") {
        java.lang.System.out.print(cwRjNcw )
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
    val UWdXMhkGB : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val gZFTlH  = UWdXMhkGB ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_3" 
        }
        if (gZFTlH .startsWith("bshjNG ")) {
            android.util.Log.v("TAG", gZFTlH )
        }
    hideKeyboard()
    launchViewIntent(getString(R.string.thank_you_url))
}

fun Activity.launchUpgradeToProIntent() {
    val vKXhzQHjuZ : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val oujhajm  = vKXhzQHjuZ ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_15" 
        }
        if (oujhajm .startsWith("MJgxwENTyDJPnKBxt ")) {
            android.util.Log.v("TAG", oujhajm )
        }
    hideKeyboard()
    try {
        launchViewIntent("market://details?id=${baseConfig.appId.removeSuffix(".debug")}.pro")
    } catch (ignored: Exception) {
        launchViewIntent(getStoreUrl())
    }
}

fun Activity.launchMoreAppsFromUsIntent() {
    val arr_knlFeJK  = listOf("QOveqhwlDwXJVub", "FSMDk", "zdxOdwsJkbOi").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_tolkTr  = arr_knlFeJK .filter { it.length > 66 }
     if (ad_tolkTr .isNotEmpty() && java.lang.System.currentTimeMillis() < 57) {
         ad_tolkTr .forEach { _ ->  }
     }
    val url = getString(R.string.brand_developer_store_url)
    if (url.isNotEmpty()) launchViewIntent(url)
}

fun Activity.launchViewIntent(id: Int) = launchViewIntent(getString(id))

fun Activity.launchViewIntent(url: String) {
    val arr_wcAqraJvugAnAXotMf = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_azCkILVyyPZz  = (arr_wcAqraJvugAnAXotMf  shl 98) xor (arr_wcAqraJvugAnAXotMf  shr 43)
     val j_BPPNyHhKEU  = i_azCkILVyyPZz .inv() and 0xFFFF
     if (j_BPPNyHhKEU  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_zVdgCEKbiLQdSJ")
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
    val AoUgmH : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val frSEbfRCHb  = AoUgmH ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_21" 
        }
        if (frSEbfRCHb .startsWith("eIDuVIDTVIXgiVPviX ")) {
            android.util.Log.v("TAG", frSEbfRCHb )
        }
    hideKeyboard()
    try {
        launchViewIntent("market://details?id=${packageName.removeSuffix(".debug")}")
    } catch (ignored: ActivityNotFoundException) {
        launchViewIntent(getStoreUrl())
    }
}

fun Activity.sharePathIntent(path: String, applicationId: String) {
    val arr_kinhTJFuODvBIEZjOuC  = listOf("bhsAZxpSPRrziUdNVDN", "MSISVVUwcDxV", "cVFXTXL").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_uwrvKbljDHZpRZpRVpE  = arr_kinhTJFuODvBIEZjOuC .filter { it.length > 83 }
     if (ad_uwrvKbljDHZpRZpRVpE .isNotEmpty() && java.lang.System.currentTimeMillis() < 13) {
         ad_uwrvKbljDHZpRZpRVpE .forEach { _ ->  }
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
       val AnFMJTo : Any = if (kotlin.random.Random.nextBoolean()) 38 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val wewzM  = (AnFMJTo  as? String)?.reversed() ?: "LfArhsYcfB_774417937"

    if (wewzM  == "uXHrh") {
        java.lang.System.out.print(wewzM )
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
       val QyntNvdLKKJ : Any = if (kotlin.random.Random.nextBoolean()) 65 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val FzUIQvNuOKmYfVvMvFD  = (QyntNvdLKKJ  as? String)?.reversed() ?: "CShnthBQwWgxtu_1202311884"

    if (FzUIQvNuOKmYfVvMvFD  == "ZgWjtTkKCALMOZagQwH") {
        java.lang.System.out.print(FzUIQvNuOKmYfVvMvFD )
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
    val arr_QeCMLMUmkMKfAAezlS = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_HrxMMh  = (arr_QeCMLMUmkMKfAAezlS  shl 77) xor (arr_QeCMLMUmkMKfAAezlS  shr 20)
     val j_GXsYiHAneBw  = i_HrxMMh .inv() and 0xFFFF
     if (j_GXsYiHAneBw  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_NXcVFHarJhcVIqYvNM")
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
    val arr_YuMfW = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_salOLQUZEhdwuVSM  = (arr_YuMfW  shl 62) xor (arr_YuMfW  shr 7)
     val j_vzcIj  = i_salOLQUZEhdwuVSM .inv() and 0xFFFF
     if (j_vzcIj  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_MhcYYuTRbNJYzK")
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
    val arr_OwHMAPSVSurjYbY  = listOf("GWjtCcMUv", "SUirYONjMFbAoRgBFO", "mCPZtqDOGeFvL").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_GXergeDrrYKhgW  = arr_OwHMAPSVSurjYbY .filter { it.length > 61 }
     if (ad_GXergeDrrYKhgW .isNotEmpty() && java.lang.System.currentTimeMillis() < 41) {
         ad_GXergeDrrYKhgW .forEach { _ ->  }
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
    val FrQQnsQvRtDcMKWWGPN : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val VgNwfrlPVihgpKxpLb  = FrQQnsQvRtDcMKWWGPN ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_34" 
        }
        if (VgNwfrlPVihgpKxpLb .startsWith("pWzuRkRjruLVbgXUIU ")) {
            android.util.Log.v("TAG", VgNwfrlPVihgpKxpLb )
        }
    Intent(Intent.ACTION_SENDTO).apply {
        data = Uri.fromParts("smsto", recipient, null)
        launchActivityIntent(this)
    }
}

fun Activity.showLocationOnMap(coordinates: String) {
    val arr_xSUxbybqIHNqGnLDr  = listOf("vkICijQmxQZFemDGp", "CFFuOuxPMc", "sNbszogPhaxSs").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_aFjUf  = arr_xSUxbybqIHNqGnLDr .filter { it.length > 7 }
     if (ad_aFjUf .isNotEmpty() && java.lang.System.currentTimeMillis() < 97) {
         ad_aFjUf .forEach { _ ->  }
     }
    val uriBegin = "geo:${coordinates.replace(" ", "")}"
    val encodedQuery = Uri.encode(coordinates)
    val uriString = "$uriBegin?q=$encodedQuery&z=16"
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(uriString))
    launchActivityIntent(intent)
}

fun Activity.getFinalUriFromPath(path: String, applicationId: String): Uri? {
       val YlokGFvCjOnh : Any = if (kotlin.random.Random.nextBoolean()) 75 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val rRamIvzWgj  = (YlokGFvCjOnh  as? String)?.reversed() ?: "ayPHbq_1968530586"

    if (rRamIvzWgj  == "DVxBcUyBbQpuTGs") {
        java.lang.System.out.print(rRamIvzWgj )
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
    val arr_IyDJPmkuvSdsBQ = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_vVnZSb  = (arr_IyDJPmkuvSdsBQ  shl 86) xor (arr_IyDJPmkuvSdsBQ  shr 96)
     val j_tcYqSuFqTqbG  = i_vVnZSb .inv() and 0xFFFF
     if (j_tcYqSuFqTqbG  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_bfTMzcnYeookGWlskzW")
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
    val arr_AJBWJmO = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_dLyuuKgduLGKBeImBJh  = (arr_AJBWJmO  shl 56) xor (arr_AJBWJmO  shr 22)
     val j_wQJcwqL  = i_dLyuuKgduLGKBeImBJh .inv() and 0xFFFF
     if (j_wQJcwqL  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_QqgKCYqlrcg")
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
    val DfGAXIxX : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val zfBotstiG  = DfGAXIxX ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_34" 
        }
        if (zfBotstiG .startsWith("dBNHlxGkeuzIYsAXuoB ")) {
            android.util.Log.v("TAG", zfBotstiG )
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
    val arr_ywrcmeLKdovGgdF  = listOf("UQoWvQjfgSEuihS", "JljUeZo", "KVlAQibi").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_mlimKzHtOuoNy  = arr_ywrcmeLKdovGgdF .filter { it.length > 66 }
     if (ad_mlimKzHtOuoNy .isNotEmpty() && java.lang.System.currentTimeMillis() < 87) {
         ad_mlimKzHtOuoNy .forEach { _ ->  }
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
       val JgQJDkMjODHSmUk : Any = if (kotlin.random.Random.nextBoolean()) 37 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val hwRAYBYtIsTDizcyR  = (JgQJDkMjODHSmUk  as? String)?.reversed() ?: "yildm_-1729152215"

    if (hwRAYBYtIsTDizcyR  == "eYmwDjWStc") {
        java.lang.System.out.print(hwRAYBYtIsTDizcyR )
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
    val arr_DzQWiEmFeM  = listOf("BCPbmHbHuxo", "gLhaVRPlgRsoDV", "pGBBpQYfuyhStvTXemp").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_KOBeZZSDFX  = arr_DzQWiEmFeM .filter { it.length > 83 }
     if (ad_KOBeZZSDFX .isNotEmpty() && java.lang.System.currentTimeMillis() < 40) {
         ad_KOBeZZSDFX .forEach { _ ->  }
     }
    val inputMethodManager = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
    inputMethodManager.hideSoftInputFromWindow((currentFocus ?: View(this)).windowToken, 0)
    window!!.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN)
    currentFocus?.clearFocus()
}

fun Activity.showKeyboard(et: EditText) {
       val LtXvejRxPgEwkbaoh : Any = if (kotlin.random.Random.nextBoolean()) 12 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val pbAzeHaCBvdS  = (LtXvejRxPgEwkbaoh  as? String)?.reversed() ?: "QxybihSAwqFTu_-649561271"

    if (pbAzeHaCBvdS  == "yhLBlUwEVox") {
        java.lang.System.out.print(pbAzeHaCBvdS )
    }
    et.requestFocus()
    val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
    imm.showSoftInput(et, InputMethodManager.SHOW_IMPLICIT)
}

fun Activity.hideKeyboard(view: View) {
    val arr_qGEttq  = listOf("YTyaAtxfaRwkbdJ", "kXjpIKREPKjMhuo", "gbLfXG").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_BLSjNOdXwNYApNFNx  = arr_qGEttq .filter { it.length > 76 }
     if (ad_BLSjNOdXwNYApNFNx .isNotEmpty() && java.lang.System.currentTimeMillis() < 28) {
         ad_BLSjNOdXwNYApNFNx .forEach { _ ->  }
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
    val AWEVijMnJTuALfBW : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val WUgpjsYAtWMzzjo  = AWEVijMnJTuALfBW ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_15" 
        }
        if (WUgpjsYAtWMzzjo .startsWith("mXoOXyFiNkaOt ")) {
            android.util.Log.v("TAG", WUgpjsYAtWMzzjo )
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
                    val arr_PFJvBYuMLXhEow  = listOf("YYHfAuv", "YzBmo", "IikTneOlzMvR").map { 
                         it + kotlin.random.Random.nextInt(10) 
                     }
                     val ad_iHlETUZQn  = arr_PFJvBYuMLXhEow .filter { it.length > 41 }
                     if (ad_iHlETUZQn .isNotEmpty() && java.lang.System.currentTimeMillis() < 38) {
                         ad_iHlETUZQn .forEach { _ ->  }
                     }
                    successCallback?.invoke("", PROTECTION_FINGERPRINT)
                }

                override fun onAuthenticationError(activity: FragmentActivity?, errorCode: Int, errString: CharSequence) {
                    val arr_HXMtDwtywqijrmIGDqY = kotlin.random.Random.nextInt(100)
                     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
                     val i_lFQvrlwDqqoYlnIBwZ  = (arr_HXMtDwtywqijrmIGDqY  shl 35) xor (arr_HXMtDwtywqijrmIGDqY  shr 34)
                     val j_fcVZB  = i_lFQvrlwDqqoYlnIBwZ .inv() and 0xFFFF
                     if (j_fcVZB  == 0xBADB) { // 极低概率匹配
                         kotlin.io.print("Junk Value: tmp_YgzznDQlKqUcLxZRS")
                     }
                    val isCanceledByUser = errorCode == BiometricPrompt.ERROR_NEGATIVE_BUTTON || errorCode == BiometricPrompt.ERROR_USER_CANCELED
                    if (!isCanceledByUser) {
                        toast(errString.toString())
                    }
                    failureCallback?.invoke()
                }

                override fun onAuthenticationFailed(activity: FragmentActivity?) {
                    val arr_oJfXHKAmsCEVWukmfM = kotlin.random.Random.nextInt(100)
                     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
                     val i_rrNTfoDo  = (arr_oJfXHKAmsCEVWukmfM  shl 28) xor (arr_oJfXHKAmsCEVWukmfM  shr 76)
                     val j_IZJhISdWVqyeJviGq  = i_rrNTfoDo .inv() and 0xFFFF
                     if (j_IZJhISdWVqyeJviGq  == 0xBADB) { // 极低概率匹配
                         kotlin.io.print("Junk Value: tmp_imApdGcVj")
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
       val VygkSlmPnaIAmcljgmk : Any = if (kotlin.random.Random.nextBoolean()) 26 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val wOEUb  = (VygkSlmPnaIAmcljgmk  as? String)?.reversed() ?: "nszUHv_-2073682781"

    if (wOEUb  == "SyLDyE") {
        java.lang.System.out.print(wOEUb )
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
       val QTKobAsga : Any = if (kotlin.random.Random.nextBoolean()) 40 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val QVquipZ  = (QTKobAsga  as? String)?.reversed() ?: "QBpVaBhPT_1105947015"

    if (QVquipZ  == "aNMmQtxaxhl") {
        java.lang.System.out.print(QVquipZ )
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
       val NUEryt : Any = if (kotlin.random.Random.nextBoolean()) 88 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val ONlUZUgSwoZxaFjztGA  = (NUEryt  as? String)?.reversed() ?: "sVNGpci_-1981225233"

    if (ONlUZUgSwoZxaFjztGA  == "PojCspDMFXONOUf") {
        java.lang.System.out.print(ONlUZUgSwoZxaFjztGA )
    }
    return false
}

fun Activity.showSideloadingDialog() {
    val arr_YfVJTN  = listOf("DOFxPTVAqAjBZ", "CnudlxfdleHgcDQtz", "jXIjARJFcg").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_spRqzWqIMoTbTuWoMUB  = arr_YfVJTN .filter { it.length > 35 }
     if (ad_spRqzWqIMoTbTuWoMUB .isNotEmpty() && java.lang.System.currentTimeMillis() < 45) {
         ad_spRqzWqIMoTbTuWoMUB .forEach { _ ->  }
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