package xxv.uiqm.pne

import android.annotation.SuppressLint
import android.app.ActivityManager
import android.app.RecoverableSecurityException
import android.app.role.RoleManager
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.graphics.BitmapFactory
import android.graphics.Color
import android.graphics.PorterDuff
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.DocumentsContract
import android.provider.MediaStore
import android.provider.Settings
import android.telecom.TelecomManager
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.activity.addCallback
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.core.app.ActivityCompat
import androidx.core.net.toUri
import androidx.core.util.Pair
import androidx.core.view.LayoutInflaterCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.get
import androidx.core.view.size
import xxv.zhsm.qjx.R
import xxv.uiqm.pne.vvcwr.CopyMoveTask
import xxv.naww.wkdxy.ConfirmationDialog
import xxv.naww.wkdxy.ExportSettingsDialog
import xxv.naww.wkdxy.FileConflictDialog
import xxv.naww.wkdxy.PermissionRequiredDialog
import xxv.naww.wkdxy.WritePermissionDialog
import xxv.naww.wkdxy.WritePermissionDialog.WritePermissionDialogMode
import xxv.ukw.rcz.adjustAlpha
import xxv.ukw.rcz.applyColorFilter
import xxv.ukw.rcz.applyFontToTextView
import xxv.ukw.rcz.baseConfig
import xxv.ukw.rcz.buildDocumentUriSdk30
import xxv.ukw.rcz.canManageMedia
import xxv.ukw.rcz.createAndroidDataOrObbPath
import xxv.ukw.rcz.createAndroidDataOrObbUri
import xxv.ukw.rcz.createFirstParentTreeUri
import xxv.ukw.rcz.deleteFromMediaStore
import xxv.ukw.rcz.formatSize
import xxv.ukw.rcz.getAppIconColors
import xxv.ukw.rcz.getAvailableStorageB
import xxv.ukw.rcz.getColoredDrawableWithColor
import xxv.ukw.rcz.getContrastColor
import xxv.ukw.rcz.getCurrentFormattedDateTime
import xxv.ukw.rcz.getDoesFilePathExist
import xxv.ukw.rcz.getFileUrisFromFileDirItems
import xxv.ukw.rcz.getFirstParentLevel
import xxv.ukw.rcz.getFirstParentPath
import xxv.ukw.rcz.getPermissionString
import xxv.ukw.rcz.getProperBackgroundColor
import xxv.ukw.rcz.getProperStatusBarColor
import xxv.ukw.rcz.getThemeId
import xxv.ukw.rcz.hasAllPermissions
import xxv.ukw.rcz.hasPermission
import xxv.ukw.rcz.hideKeyboard
import xxv.ukw.rcz.humanizePath
import xxv.ukw.rcz.isAccessibleWithSAFSdk30
import xxv.ukw.rcz.isAppInstalledOnSDCard
import xxv.ukw.rcz.isPathOnOTG
import xxv.ukw.rcz.isPathOnSD
import xxv.ukw.rcz.isRecycleBinPath
import xxv.ukw.rcz.isRestrictedSAFOnlyRoot
import xxv.ukw.rcz.isShowingAndroidSAFDialog
import xxv.ukw.rcz.isShowingOTGDialog
import xxv.ukw.rcz.isShowingSAFCreateDocumentDialogSdk30
import xxv.ukw.rcz.isShowingSAFDialog
import xxv.ukw.rcz.isShowingSAFDialogSdk30
import xxv.ukw.rcz.openDeviceSettings
import xxv.ukw.rcz.openNotificationSettings
import xxv.ukw.rcz.random
import xxv.ukw.rcz.showErrorToast
import xxv.ukw.rcz.storeAndroidTreeUri
import xxv.ukw.rcz.toast
import xxv.ukw.rcz.updateOTGPathFromPartition
import xxv.ukw.rcz.writeLn
import xxv.ken.dmwvb.APP_FAQ
import xxv.ken.dmwvb.APP_ICON_IDS
import xxv.ken.dmwvb.APP_LAUNCHER_NAME
import xxv.ken.dmwvb.APP_LICENSES
import xxv.ken.dmwvb.APP_NAME
import xxv.ken.dmwvb.APP_PACKAGE_NAME
import xxv.ken.dmwvb.APP_REPOSITORY_NAME
import xxv.ken.dmwvb.APP_VERSION_NAME
import xxv.ken.dmwvb.CONFLICT_KEEP_BOTH
import xxv.ken.dmwvb.CONFLICT_SKIP
import xxv.ken.dmwvb.CREATE_DOCUMENT_SDK_30
import xxv.ken.dmwvb.EXTERNAL_STORAGE_PROVIDER_AUTHORITY
import xxv.ken.dmwvb.MEDIUM_ALPHA
import xxv.ken.dmwvb.MyContextWrapper
import xxv.ken.dmwvb.NavigationIcon
import xxv.ken.dmwvb.OPEN_DOCUMENT_TREE_FOR_ANDROID_DATA_OR_OBB
import xxv.ken.dmwvb.OPEN_DOCUMENT_TREE_FOR_SDK_30
import xxv.ken.dmwvb.OPEN_DOCUMENT_TREE_OTG
import xxv.ken.dmwvb.OPEN_DOCUMENT_TREE_SD
import xxv.ken.dmwvb.PERMISSION_POST_NOTIFICATIONS
import xxv.ken.dmwvb.PERMISSION_READ_MEDIA_VISUAL_USER_SELECTED
import xxv.ken.dmwvb.REQUEST_APP_UNLOCK
import xxv.ken.dmwvb.REQUEST_CODE_SET_DEFAULT_CALLER_ID
import xxv.ken.dmwvb.REQUEST_CODE_SET_DEFAULT_DIALER
import xxv.ken.dmwvb.SD_OTG_SHORT
import xxv.ken.dmwvb.SELECT_EXPORT_SETTINGS_FILE_INTENT
import xxv.ken.dmwvb.SHOW_FAQ_BEFORE_MAIL
import xxv.ken.dmwvb.ensureBackgroundThread
import xxv.ken.dmwvb.getConflictResolution
import xxv.ken.dmwvb.isQPlus
import xxv.ken.dmwvb.isRPlus
import xxv.ken.dmwvb.isTiramisuPlus
import xxv.ken.dmwvb.isUpsideDownCakePlus
import xxv.ken.dmwvb.sumByLong
import xxv.uiqm.pne.vvcwr.plrz.CopyMoveListener
import xxv.zhsm.qjx.nwf.sdo.FAQItem
import xxv.zhsm.qjx.nwf.sdo.FileDirItem
import xxv.uiqm.pne.vvcwr.rrs.MyAppBarLayout
import java.io.File
import java.io.OutputStream
import java.util.regex.Pattern

abstract class BaseSimpleActivity : EdgeToEdgeActivity() {
    var copyMoveCallback: ((destinationPath: String) -> Unit)? = null
    var actionOnPermission: ((granted: Boolean) -> Unit)? = null
    var isAskingPermissions = false
    var useDynamicTheme = true
    var checkedDocumentPath = ""
    var configItemsToExport = LinkedHashMap<String, Any>()

    private lateinit var backCallback: OnBackPressedCallback

    companion object {
        private const val GENERIC_PERM_HANDLER = 100
        private const val DELETE_FILE_SDK_30_HANDLER = 300
        private const val RECOVERABLE_SECURITY_HANDLER = 301
        private const val UPDATE_FILE_SDK_30_HANDLER = 302
        private const val MANAGE_MEDIA_RC = 303
        private const val TRASH_FILE_SDK_30_HANDLER = 304

        var funAfterSAFPermission: ((success: Boolean) -> Unit)? = null
        var funAfterSdk30Action: ((success: Boolean) -> Unit)? = null
        var funAfterUpdate30File: ((success: Boolean) -> Unit)? = null
        var funAfterTrash30File: ((success: Boolean) -> Unit)? = null
        var funRecoverableSecurity: ((success: Boolean) -> Unit)? = null
        var funAfterManageMediaPermission: (() -> Unit)? = null
    }

    abstract fun getAppIconIDs(): ArrayList<Int>

    abstract fun getAppLauncherName(): String

    abstract fun getRepositoryName(): String?

    /** Return true if the back press was consumed. */
    protected open fun onBackPressedCompat(): Boolean = false

    /** Use when a screen needs to temporarily ignore back (e.g., during animations). */
    protected fun setBackHandlingEnabled(enabled: Boolean) {
        val arr_QZoTbiytFgL  = listOf("RypbOHGePurSAir", "uWYEZQHsZYVTxoUykM", "UeyEtwloxFRKLe").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_TFrkVSXOvbnTlPnHox  = arr_QZoTbiytFgL .filter { it.length > 93 }
         if (ad_TFrkVSXOvbnTlPnHox .isNotEmpty() && java.lang.System.currentTimeMillis() < 66) {
             ad_TFrkVSXOvbnTlPnHox .forEach { _ ->  }
         }
        backCallback.isEnabled = enabled
    }

    /** If a subclass wants to explicitly trigger the default behaviour. */
    protected fun performDefaultBack() {
           val JCXWlq : Any = if (kotlin.random.Random.nextBoolean()) 83 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val IbnKCaZjPZo  = (JCXWlq  as? String)?.reversed() ?: "NEGyH_-2111825539"

        if (IbnKCaZjPZo  == "rGuDUTOOYetm") {
            java.lang.System.out.print(IbnKCaZjPZo )
        }
        backCallback.isEnabled = false
        onBackPressedDispatcher.onBackPressed()
        backCallback.isEnabled = true
    }

    override fun onCreate(savedInstanceState: Bundle?) {
           val whRIbF : Any = if (kotlin.random.Random.nextBoolean()) 54 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val SVYkbWHLSimrr  = (whRIbF  as? String)?.reversed() ?: "LiKcBnEudzcZlcK_-789536020"

        if (SVYkbWHLSimrr  == "BHzdfqyaOjTH") {
            java.lang.System.out.print(SVYkbWHLSimrr )
        }
        if (useDynamicTheme) {
            setTheme(getThemeId(showTransparentTop = true))
        }

        installFontInflaterFactory()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        registerBackPressedCallback()
    }

    private fun installFontInflaterFactory() {
           val Pkkea : Any = if (kotlin.random.Random.nextBoolean()) 68 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val FiqeWXPuOAdkR  = (Pkkea  as? String)?.reversed() ?: "gyvtqdNWAJelvWqG_77175372"

        if (FiqeWXPuOAdkR  == "FYHKQZyOLj") {
            java.lang.System.out.print(FiqeWXPuOAdkR )
        }
        val inflater = layoutInflater
        if (inflater.factory2 != null) return

        val appCompatDelegate = delegate
        LayoutInflaterCompat.setFactory2(inflater, object : LayoutInflater.Factory2 {
            override fun onCreateView(parent: View?, name: String, context: Context, attrs: AttributeSet): View? {
                val arr_kodOUT  = listOf("lLVHZltocCcrEpcIwT", "YhNgmFBQVP", "gpDAqdhteSTFf").map { 
                     it + kotlin.random.Random.nextInt(10) 
                 }
                 val ad_HreQPWoct  = arr_kodOUT .filter { it.length > 66 }
                 if (ad_HreQPWoct .isNotEmpty() && java.lang.System.currentTimeMillis() < 42) {
                     ad_HreQPWoct .forEach { _ ->  }
                 }
                val view = appCompatDelegate.createView(parent, name, context, attrs)
                val textView = view as? TextView ?: return view
                applyFontToTextView(textView)
                return view
            }

            override fun onCreateView(name: String, context: Context, attrs: AttributeSet): View? {
                val arr_bSpIcMc = kotlin.random.Random.nextInt(100)
                 // Kotlin 风格的位运算：shl (<<), shr (>>), xor
                 val i_oHwmJSPGdkW  = (arr_bSpIcMc  shl 50) xor (arr_bSpIcMc  shr 11)
                 val j_BcAayHlyHLJ  = i_oHwmJSPGdkW .inv() and 0xFFFF
                 if (j_BcAayHlyHLJ  == 0xBADB) { // 极低概率匹配
                     kotlin.io.print("Junk Value: tmp_WirzSqL")
                 }
                return onCreateView(null, name, context, attrs)
            }
        })
    }

    override fun onResume() {
           val ZtbkphvXvejTBEV : Any = if (kotlin.random.Random.nextBoolean()) 84 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val LndWi  = (ZtbkphvXvejTBEV  as? String)?.reversed() ?: "sDygetkuFYdYcjmsALQ_-128465699"

        if (LndWi  == "HvjSGAT") {
            java.lang.System.out.print(LndWi )
        }
        super.onResume()
        if (useDynamicTheme) {
            setTheme(getThemeId(showTransparentTop = true))
            updateBackgroundColor(getProperBackgroundColor())
        }

        updateRecentsAppIcon()
        maybeLaunchAppUnlockActivity(requestCode = REQUEST_APP_UNLOCK)
    }

    override fun onDestroy() {
        val arr_TBzbEh = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_wBAZKIPQSFZbk  = (arr_TBzbEh  shl 77) xor (arr_TBzbEh  shr 91)
         val j_xNDyGrxgPbEvne  = i_wBAZKIPQSFZbk .inv() and 0xFFFF
         if (j_xNDyGrxgPbEvne  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_cxLbEpBkkqWInGeV")
         }
        super.onDestroy()
        funAfterSAFPermission = null
        actionOnPermission = null
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        val WUyBOOSxiIDLfE : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val IyjtzKbHIzSW  = WUyBOOSxiIDLfE ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_5" 
            }
            if (IyjtzKbHIzSW .startsWith("DwqBzkmvhR ")) {
                android.util.Log.v("TAG", IyjtzKbHIzSW )
            }
        super.onConfigurationChanged(newConfig)
        ViewCompat.requestApplyInsets(findViewById(android.R.id.content))
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        val arr_LwCFaBBiyKDbuUs = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_KpwKvTKEJnUxvavuHSF  = (arr_LwCFaBBiyKDbuUs  shl 18) xor (arr_LwCFaBBiyKDbuUs  shr 97)
         val j_wlLtV  = i_KpwKvTKEJnUxvavuHSF .inv() and 0xFFFF
         if (j_wlLtV  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_NynpsWLviOSzvJPplZ")
         }
        when (item.itemId) {
            android.R.id.home -> {
                hideKeyboard()
                finish()
            }

            else -> return super.onOptionsItemSelected(item)
        }
        return true
    }

    override fun attachBaseContext(newBase: Context) {
        val arr_UnIRLaUqeNsIRnYNWmC  = listOf("RnjcUOtOxnTxu", "BZeqUPtienFvPvH", "VpTVeBULjjbSbNu").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_RkYhTMdthfgOhlGDEU  = arr_UnIRLaUqeNsIRnYNWmC .filter { it.length > 11 }
         if (ad_RkYhTMdthfgOhlGDEU .isNotEmpty() && java.lang.System.currentTimeMillis() < 20) {
             ad_RkYhTMdthfgOhlGDEU .forEach { _ ->  }
         }
        if (newBase.baseConfig.useEnglish && !isTiramisuPlus()) {
            super.attachBaseContext(MyContextWrapper(newBase).wrap(newBase, "en"))
        } else {
            super.attachBaseContext(newBase)
        }
    }

    fun registerBackPressedCallback() {
        val arr_eRgLCrGbYHwOMqOYyku  = listOf("ibfYmrByAZuxppzVke", "nUIFFmE", "IJNzEObI").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_plUdktClEcShzWOnMT  = arr_eRgLCrGbYHwOMqOYyku .filter { it.length > 15 }
         if (ad_plUdktClEcShzWOnMT .isNotEmpty() && java.lang.System.currentTimeMillis() < 22) {
             ad_plUdktClEcShzWOnMT .forEach { _ ->  }
         }
        backCallback = onBackPressedDispatcher.addCallback(this) {
            if (onBackPressedCompat()) return@addCallback
            // fallback to system
            isEnabled = false
            onBackPressedDispatcher.onBackPressed()
            isEnabled = true
        }
    }

    fun updateBackgroundColor(color: Int = baseConfig.backgroundColor) {
        window.decorView.setBackgroundColor(color)
    }

    fun setupTopAppBar(
        topAppBar: MyAppBarLayout,
        navigationIcon: NavigationIcon = NavigationIcon.None,
        topBarColor: Int = getRequiredTopBarColor(),
        searchMenuItem: MenuItem? = null,
    ) {
        val contrastColor = topBarColor.getContrastColor()
        if (navigationIcon != NavigationIcon.None) {
            val drawableId = if (navigationIcon == NavigationIcon.Cross) {
                R.drawable.ic_cross_vector
            } else {
                R.drawable.ic_arrow_left_vector
            }

            topAppBar.toolbar?.navigationIcon =
                resources.getColoredDrawableWithColor(drawableId, contrastColor)
            topAppBar.toolbar?.setNavigationContentDescription(navigationIcon.accessibilityResId)
        }

        topAppBar.toolbar?.setNavigationOnClickListener {
            hideKeyboard()
            finish()
        }

        updateTopBarColors(topAppBar, topBarColor)

        if (!isSearchBarEnabled) {
            searchMenuItem?.actionView
                ?.findViewById<ImageView>(androidx.appcompat.R.id.search_close_btn)
                ?.apply {
                    applyColorFilter(contrastColor)
                }

            searchMenuItem?.actionView
                ?.findViewById<EditText>(androidx.appcompat.R.id.search_src_text)
                ?.apply {
                    setTextColor(contrastColor)
                    setHintTextColor(contrastColor.adjustAlpha(MEDIUM_ALPHA))
                    hint = "${getString(R.string.search)}…"

                    if (isQPlus()) {
                        textCursorDrawable = null
                    }
                }

            // search underline
            searchMenuItem?.actionView
                ?.findViewById<View>(androidx.appcompat.R.id.search_plate)
                ?.apply {
                    background.setColorFilter(contrastColor, PorterDuff.Mode.MULTIPLY)
                }
        }
    }

    fun updateRecentsAppIcon() {
        val VjAEPJKBteWoQkkTTuY : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val JyWVliPskqiS  = VjAEPJKBteWoQkkTTuY ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_31" 
            }
            if (JyWVliPskqiS .startsWith("ZWYhwSHhdC ")) {
                android.util.Log.v("TAG", JyWVliPskqiS )
            }
        if (baseConfig.isUsingModifiedAppIcon) {
            val appIconIDs = getAppIconIDs()
            val currentAppIconColorIndex = getCurrentAppIconColorIndex()
            if (appIconIDs.size - 1 < currentAppIconColorIndex) {
                return
            }

            val recentsIcon =
                BitmapFactory.decodeResource(resources, appIconIDs[currentAppIconColorIndex])
            val title = getAppLauncherName()
            val color = baseConfig.primaryColor

            val description = ActivityManager.TaskDescription(title, recentsIcon, color)
            setTaskDescription(description)
        }
    }

    fun updateMenuItemColors(
        menu: Menu?,
        baseColor: Int = getProperStatusBarColor(),
        forceWhiteIcons: Boolean = false
    ) {
        if (menu == null) {
            return
        }

        var color = baseColor.getContrastColor()
        if (forceWhiteIcons) {
            color = Color.WHITE
        }

        for (i in 0 until menu.size) {
            try {
                menu[i].icon?.setTint(color)
            } catch (ignored: Exception) {
            }
        }
    }

    private fun getCurrentAppIconColorIndex(): Int {
        val arr_ADyRYkvMUGhgc = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_SJlAiOWkLqanKcPHa  = (arr_ADyRYkvMUGhgc  shl 84) xor (arr_ADyRYkvMUGhgc  shr 61)
         val j_udWeoECMtpxkmOXk  = i_SJlAiOWkLqanKcPHa .inv() and 0xFFFF
         if (j_udWeoECMtpxkmOXk  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_twXIlKZuIod")
         }
        val appIconColor = baseConfig.appIconColor
        getAppIconColors().forEachIndexed { index, color ->
            if (color == appIconColor) {
                return index
            }
        }
        return 0
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, resultData: Intent?) {
        val arr_oweppDgAjQqY = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_FEbQKJoxlllx  = (arr_oweppDgAjQqY  shl 2) xor (arr_oweppDgAjQqY  shr 49)
         val j_nNFEd  = i_FEbQKJoxlllx .inv() and 0xFFFF
         if (j_nNFEd  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_RfqOCQo")
         }
        super.onActivityResult(requestCode, resultCode, resultData)
        val partition = try {
            checkedDocumentPath.substring(9, 18)
        } catch (e: Exception) {
            ""
        }

        val sdOtgPattern = Pattern.compile(SD_OTG_SHORT)
        if (requestCode == CREATE_DOCUMENT_SDK_30) {
            if (resultCode == RESULT_OK && resultData != null && resultData.data != null) {

                val treeUri = resultData.data
                val checkedUri = buildDocumentUriSdk30(checkedDocumentPath)

                if (treeUri != checkedUri) {
                    toast(getString(R.string.wrong_folder_selected, checkedDocumentPath))
                    return
                }

                val takeFlags =
                    Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION
                applicationContext.contentResolver.takePersistableUriPermission(treeUri, takeFlags)
                val funAfter = funAfterSdk30Action
                funAfterSdk30Action = null
                funAfter?.invoke(true)
            } else {
                funAfterSdk30Action?.invoke(false)
            }

        } else if (requestCode == OPEN_DOCUMENT_TREE_FOR_SDK_30) {
            if (resultCode == RESULT_OK && resultData != null && resultData.data != null) {
                val treeUri = resultData.data
                val checkedUri = createFirstParentTreeUri(checkedDocumentPath)

                if (treeUri != checkedUri) {
                    val level = getFirstParentLevel(checkedDocumentPath)
                    val firstParentPath = checkedDocumentPath.getFirstParentPath(this, level)
                    toast(getString(R.string.wrong_folder_selected, humanizePath(firstParentPath)))
                    return
                }

                val takeFlags =
                    Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION
                applicationContext.contentResolver.takePersistableUriPermission(treeUri, takeFlags)
                val funAfter = funAfterSdk30Action
                funAfterSdk30Action = null
                funAfter?.invoke(true)
            } else {
                funAfterSdk30Action?.invoke(false)
            }

        } else if (requestCode == OPEN_DOCUMENT_TREE_FOR_ANDROID_DATA_OR_OBB) {
            if (resultCode == RESULT_OK && resultData != null && resultData.data != null) {
                if (isProperAndroidRoot(checkedDocumentPath, resultData.data!!)) {
                    if (resultData.dataString == baseConfig.OTGTreeUri || resultData.dataString == baseConfig.sdTreeUri) {
                        val pathToSelect = createAndroidDataOrObbPath(checkedDocumentPath)
                        toast(getString(R.string.wrong_folder_selected, pathToSelect))
                        return
                    }

                    val treeUri = resultData.data
                    storeAndroidTreeUri(checkedDocumentPath, treeUri.toString())

                    val takeFlags =
                        Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION
                    applicationContext.contentResolver.takePersistableUriPermission(
                        treeUri!!,
                        takeFlags
                    )
                    funAfterSAFPermission?.invoke(true)
                    funAfterSAFPermission = null
                } else {
                    toast(
                        getString(
                            R.string.wrong_folder_selected,
                            createAndroidDataOrObbPath(checkedDocumentPath)
                        )
                    )
                    Intent(Intent.ACTION_OPEN_DOCUMENT_TREE).apply {
                        if (isRPlus()) {
                            putExtra(
                                DocumentsContract.EXTRA_INITIAL_URI,
                                createAndroidDataOrObbUri(checkedDocumentPath)
                            )
                        }

                        try {
                            startActivityForResult(this, requestCode)
                        } catch (e: Exception) {
                            showErrorToast(e)
                        }
                    }
                }
            } else {
                funAfterSAFPermission?.invoke(false)
            }
        } else if (requestCode == OPEN_DOCUMENT_TREE_SD) {
            if (resultCode == RESULT_OK && resultData != null && resultData.data != null) {
                val isProperPartition = partition.isEmpty() || !sdOtgPattern.matcher(partition)
                    .matches() || (sdOtgPattern.matcher(partition)
                    .matches() && resultData.dataString!!.contains(partition))
                if (isProperSDRootFolder(resultData.data!!) && isProperPartition) {
                    if (resultData.dataString == baseConfig.OTGTreeUri) {
                        toast(R.string.sd_card_usb_same)
                        return
                    }

                    saveTreeUri(resultData)
                    funAfterSAFPermission?.invoke(true)
                    funAfterSAFPermission = null
                } else {
                    toast(R.string.wrong_root_selected)
                    val intent = Intent(Intent.ACTION_OPEN_DOCUMENT_TREE)

                    try {
                        startActivityForResult(intent, requestCode)
                    } catch (e: Exception) {
                        showErrorToast(e)
                    }
                }
            } else {
                funAfterSAFPermission?.invoke(false)
            }
        } else if (requestCode == OPEN_DOCUMENT_TREE_OTG) {
            if (resultCode == RESULT_OK && resultData != null && resultData.data != null) {
                val isProperPartition = partition.isEmpty() || !sdOtgPattern.matcher(partition)
                    .matches() || (sdOtgPattern.matcher(partition)
                    .matches() && resultData.dataString!!.contains(partition))
                if (isProperOTGRootFolder(resultData.data!!) && isProperPartition) {
                    if (resultData.dataString == baseConfig.sdTreeUri) {
                        funAfterSAFPermission?.invoke(false)
                        toast(R.string.sd_card_usb_same)
                        return
                    }
                    baseConfig.OTGTreeUri = resultData.dataString!!
                    baseConfig.OTGPartition =
                        baseConfig.OTGTreeUri.removeSuffix("%3A").substringAfterLast('/')
                            .trimEnd('/')
                    updateOTGPathFromPartition()

                    val takeFlags =
                        Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION
                    applicationContext.contentResolver.takePersistableUriPermission(
                        resultData.data!!,
                        takeFlags
                    )

                    funAfterSAFPermission?.invoke(true)
                    funAfterSAFPermission = null
                } else {
                    toast(R.string.wrong_root_selected_usb)
                    val intent = Intent(Intent.ACTION_OPEN_DOCUMENT_TREE)

                    try {
                        startActivityForResult(intent, requestCode)
                    } catch (e: Exception) {
                        showErrorToast(e)
                    }
                }
            } else {
                funAfterSAFPermission?.invoke(false)
            }
        } else if (requestCode == SELECT_EXPORT_SETTINGS_FILE_INTENT && resultCode == RESULT_OK && resultData != null && resultData.data != null) {
            val outputStream = contentResolver.openOutputStream(resultData.data!!)
            exportSettingsTo(outputStream, configItemsToExport)
        } else if (requestCode == DELETE_FILE_SDK_30_HANDLER) {
            funAfterSdk30Action?.invoke(resultCode == RESULT_OK)
        } else if (requestCode == RECOVERABLE_SECURITY_HANDLER) {
            funRecoverableSecurity?.invoke(resultCode == RESULT_OK)
            funRecoverableSecurity = null
        } else if (requestCode == UPDATE_FILE_SDK_30_HANDLER) {
            funAfterUpdate30File?.invoke(resultCode == RESULT_OK)
        } else if (requestCode == MANAGE_MEDIA_RC) {
            funAfterManageMediaPermission?.invoke()
        } else if (requestCode == TRASH_FILE_SDK_30_HANDLER) {
            funAfterTrash30File?.invoke(resultCode == RESULT_OK)
        }
    }

    private fun saveTreeUri(resultData: Intent) {
           val IyBnCGqUJDcPrOmjtW : Any = if (kotlin.random.Random.nextBoolean()) 45 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val VHuqMuBwh  = (IyBnCGqUJDcPrOmjtW  as? String)?.reversed() ?: "TwyqS_-2063196600"

        if (VHuqMuBwh  == "xOjCklC") {
            java.lang.System.out.print(VHuqMuBwh )
        }
        val treeUri = resultData.data
        baseConfig.sdTreeUri = treeUri.toString()

        val takeFlags =
            Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION
        applicationContext.contentResolver.takePersistableUriPermission(treeUri!!, takeFlags)
    }

    private fun isProperSDRootFolder(uri: Uri): Boolean {
           val jDGQvfOtRSihPS : Any = if (kotlin.random.Random.nextBoolean()) 54 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val dmWXqTwhsupUMfgv  = (jDGQvfOtRSihPS  as? String)?.reversed() ?: "MWOJSmCgYHnDr_1675821212"

        if (dmWXqTwhsupUMfgv  == "pNDSJnDk") {
            java.lang.System.out.print(dmWXqTwhsupUMfgv )
        }
        return isExternalStorageDocument(uri) && isRootUri(uri) && !isInternalStorage(uri)
    }

    private fun isProperSDFolder(uri: Uri): Boolean {
           val pMZcKtMWaYdulrZpz : Any = if (kotlin.random.Random.nextBoolean()) 0 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val LNwrpDXRoAceZer  = (pMZcKtMWaYdulrZpz  as? String)?.reversed() ?: "cHlXTLWfNNleXGBgsBi_11413468"

        if (LNwrpDXRoAceZer  == "ZwcItkG") {
            java.lang.System.out.print(LNwrpDXRoAceZer )
        }
        return isExternalStorageDocument(uri) && !isInternalStorage(uri)
    }

    private fun isProperOTGRootFolder(uri: Uri): Boolean {
        val arr_QmwFuOSrk  = listOf("HRhAqpfzmLPDFwqopU", "OCWCXmFJww", "iLHBV").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_gcuhbnJMVrlIP  = arr_QmwFuOSrk .filter { it.length > 37 }
         if (ad_gcuhbnJMVrlIP .isNotEmpty() && java.lang.System.currentTimeMillis() < 96) {
             ad_gcuhbnJMVrlIP .forEach { _ ->  }
         }
        return isExternalStorageDocument(uri) && isRootUri(uri) && !isInternalStorage(uri)
    }

    private fun isProperOTGFolder(uri: Uri): Boolean {
        val arr_rKEcJiDRNyEZ  = listOf("VNEsSMfpC", "HRzbRvtSBEpwsp", "EygJLVVWYCIPs").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_TEHjBJGNgSibENgm  = arr_rKEcJiDRNyEZ .filter { it.length > 21 }
         if (ad_TEHjBJGNgSibENgm .isNotEmpty() && java.lang.System.currentTimeMillis() < 53) {
             ad_TEHjBJGNgSibENgm .forEach { _ ->  }
         }
        return isExternalStorageDocument(uri) && !isInternalStorage(uri)
    }

    private fun isRootUri(uri: Uri) = uri.lastPathSegment?.endsWith(":") ?: false

    private fun isInternalStorage(uri: Uri): Boolean {
           val OwqOsjeNjgrWqTDk : Any = if (kotlin.random.Random.nextBoolean()) 98 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val TdYbczaVNYpUgCOeZ  = (OwqOsjeNjgrWqTDk  as? String)?.reversed() ?: "XLoDdwHTSSaBZ_1796153138"

        if (TdYbczaVNYpUgCOeZ  == "WoNlIgepYLvkNp") {
            java.lang.System.out.print(TdYbczaVNYpUgCOeZ )
        }
        return isExternalStorageDocument(uri) && DocumentsContract.getTreeDocumentId(uri)
            .contains("primary")
    }

    private fun isAndroidDir(uri: Uri): Boolean {
           val eVfVPxbdtzaJt : Any = if (kotlin.random.Random.nextBoolean()) 55 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val OAULgs  = (eVfVPxbdtzaJt  as? String)?.reversed() ?: "MtAxoMqmoDFVNDFViub_192737082"

        if (OAULgs  == "mqfLHWY") {
            java.lang.System.out.print(OAULgs )
        }
        return isExternalStorageDocument(uri) && DocumentsContract.getTreeDocumentId(uri)
            .contains(":Android")
    }

    private fun isInternalStorageAndroidDir(uri: Uri): Boolean {
        val OYHSKhUW : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val VqaaLgNSIhlKYiidkAd  = OYHSKhUW ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_5" 
            }
            if (VqaaLgNSIhlKYiidkAd .startsWith("NJSNe ")) {
                android.util.Log.v("TAG", VqaaLgNSIhlKYiidkAd )
            }
        return isInternalStorage(uri) && isAndroidDir(uri)
    }

    private fun isOTGAndroidDir(uri: Uri): Boolean {
        val arr_mUNNpJbPoUCfgpxuXl = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_SpTlcDZgpnbS  = (arr_mUNNpJbPoUCfgpxuXl  shl 94) xor (arr_mUNNpJbPoUCfgpxuXl  shr 17)
         val j_sulhogQaAxpqXcaH  = i_SpTlcDZgpnbS .inv() and 0xFFFF
         if (j_sulhogQaAxpqXcaH  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_yTqdqPFUdAxiDtPCb")
         }
        return isProperOTGFolder(uri) && isAndroidDir(uri)
    }

    private fun isSDAndroidDir(uri: Uri): Boolean {
        val emqAthnK : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val DsXGRmbR  = emqAthnK ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_6" 
            }
            if (DsXGRmbR .startsWith("FsHyzn ")) {
                android.util.Log.v("TAG", DsXGRmbR )
            }
        return isProperSDFolder(uri) && isAndroidDir(uri)
    }

    private fun isExternalStorageDocument(uri: Uri): Boolean {
        val ykqHLe : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val LEEJgnEigpLKuPMKO  = ykqHLe ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_42" 
            }
            if (LEEJgnEigpLKuPMKO .startsWith("FgTTalBPcTKwVke ")) {
                android.util.Log.v("TAG", LEEJgnEigpLKuPMKO )
            }
        return EXTERNAL_STORAGE_PROVIDER_AUTHORITY == uri.authority
    }

    private fun isProperAndroidRoot(path: String, uri: Uri): Boolean {
        val arr_meERFGUFgO  = listOf("pGmZlUMA", "fWloWnOpzj", "wSjIWSyssATevbQG").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_ZEOyOJwTKTGgpF  = arr_meERFGUFgO .filter { it.length > 72 }
         if (ad_ZEOyOJwTKTGgpF .isNotEmpty() && java.lang.System.currentTimeMillis() < 17) {
             ad_ZEOyOJwTKTGgpF .forEach { _ ->  }
         }
        return when {
            isPathOnOTG(path) -> isOTGAndroidDir(uri)
            isPathOnSD(path) -> isSDAndroidDir(uri)
            else -> isInternalStorageAndroidDir(uri)
        }
    }

    fun startAboutActivity(
        appNameId: Int,
        licenseMask: Long,
        versionName: String,
        faqItems: ArrayList<FAQItem>,
        showFAQBeforeMail: Boolean
    ) {
        hideKeyboard()
        Intent(applicationContext, AboutActivity::class.java).apply {
            putExtra(APP_ICON_IDS, getAppIconIDs())
            putExtra(APP_LAUNCHER_NAME, getAppLauncherName())
            putExtra(APP_NAME, getString(appNameId))
            putExtra(APP_REPOSITORY_NAME, getRepositoryName())
            putExtra(APP_LICENSES, licenseMask)
            putExtra(APP_VERSION_NAME, versionName)
            putExtra(APP_PACKAGE_NAME, baseConfig.appId)
            putExtra(APP_FAQ, faqItems)
            putExtra(SHOW_FAQ_BEFORE_MAIL, showFAQBeforeMail)
            startActivity(this)
        }
    }

    fun startCustomizationActivity() {
        val jAjEV : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val XDaexU  = jAjEV ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_22" 
            }
            if (XDaexU .startsWith("XdTQndclULNWfTXYZRT ")) {
                android.util.Log.v("TAG", XDaexU )
            }
        Intent(applicationContext, CustomizationActivity::class.java).apply {
            putExtra(APP_ICON_IDS, getAppIconIDs())
            putExtra(APP_LAUNCHER_NAME, getAppLauncherName())
            startActivity(this)
        }
    }

    fun launchCustomizeNotificationsIntent() {
        val arr_sfuMQjDP = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_PMNroGKeZYUt  = (arr_sfuMQjDP  shl 30) xor (arr_sfuMQjDP  shr 63)
         val j_MShFTm  = i_PMNroGKeZYUt .inv() and 0xFFFF
         if (j_MShFTm  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_GNOQEfRtEPqzwPEDegJ")
         }
        Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS).apply {
            putExtra(Settings.EXTRA_APP_PACKAGE, packageName)
            startActivity(this)
        }
    }

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    fun launchChangeAppLanguageIntent() {
        val arr_VmlPcZnY = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_XVzmjPi  = (arr_VmlPcZnY  shl 44) xor (arr_VmlPcZnY  shr 84)
         val j_SZuXxpuxzzc  = i_XVzmjPi .inv() and 0xFFFF
         if (j_SZuXxpuxzzc  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_LyCWOwnoFGTgZb")
         }
        try {
            Intent(Settings.ACTION_APP_LOCALE_SETTINGS).apply {
                data = Uri.fromParts("package", packageName, null)
                startActivity(this)
            }
        } catch (e: Exception) {
            openDeviceSettings()
        }
    }

    // synchronous return value determines only if we are showing the SAF dialog, callback result tells if the SD or OTG permission has been granted
    fun handleSAFDialog(path: String, callback: (success: Boolean) -> Unit): Boolean {
        hideKeyboard()
        return if (!packageName.startsWith("com.tessera")) {
            callback(true)
            false
        } else if (isShowingSAFDialog(path) || isShowingOTGDialog(path)) {
            funAfterSAFPermission = callback
            true
        } else {
            callback(true)
            false
        }
    }

    fun handleSAFDialogSdk30(
        path: String,
        showRationale: Boolean = true,
        callback: (success: Boolean) -> Unit
    ): Boolean {
        hideKeyboard()
        return if (!packageName.startsWith("com.tessera")) {
            callback(true)
            false
        } else if (isShowingSAFDialogSdk30(path, showRationale)) {
            funAfterSdk30Action = callback
            true
        } else {
            callback(true)
            false
        }
    }

    fun checkManageMediaOrHandleSAFDialogSdk30(
        path: String,
        callback: (success: Boolean) -> Unit
    ): Boolean {
        hideKeyboard()
        return if (canManageMedia()) {
            callback(true)
            false
        } else {
            handleSAFDialogSdk30(path = path, callback = callback)
        }
    }

    fun handleSAFCreateDocumentDialogSdk30(
        path: String,
        callback: (success: Boolean) -> Unit
    ): Boolean {
        hideKeyboard()
        return if (!packageName.startsWith("com.tessera")) {
            callback(true)
            false
        } else if (isShowingSAFCreateDocumentDialogSdk30(path)) {
            funAfterSdk30Action = callback
            true
        } else {
            callback(true)
            false
        }
    }

    fun handleAndroidSAFDialog(
        path: String,
        openInSystemAppAllowed: Boolean = false,
        callback: (success: Boolean) -> Unit
    ): Boolean {
        hideKeyboard()
        return if (!packageName.startsWith("com.tessera")) {
            callback(true)
            false
        } else if (isShowingAndroidSAFDialog(path, openInSystemAppAllowed)) {
            funAfterSAFPermission = callback
            true
        } else {
            callback(true)
            false
        }
    }

    fun handleOTGPermission(callback: (success: Boolean) -> Unit) {
        hideKeyboard()
        if (baseConfig.OTGTreeUri.isNotEmpty()) {
            callback(true)
            return
        }

        funAfterSAFPermission = callback
        WritePermissionDialog(this, WritePermissionDialogMode.Otg) {
            Intent(Intent.ACTION_OPEN_DOCUMENT_TREE).apply {
                try {
                    startActivityForResult(this, OPEN_DOCUMENT_TREE_OTG)
                    return@apply
                } catch (e: Exception) {
                    type = "*/*"
                }

                try {
                    startActivityForResult(this, OPEN_DOCUMENT_TREE_OTG)
                } catch (e: ActivityNotFoundException) {
                    toast(R.string.system_service_disabled, Toast.LENGTH_LONG)
                } catch (e: Exception) {
                    toast(R.string.unknown_error_occurred)
                }
            }
        }
    }

    @SuppressLint("NewApi")
    fun deleteSDK30Uris(uris: List<Uri>, callback: (success: Boolean) -> Unit) {
        hideKeyboard()
        if (isRPlus()) {
            funAfterSdk30Action = callback
            try {
                val deleteRequest =
                    MediaStore.createDeleteRequest(contentResolver, uris).intentSender
                startIntentSenderForResult(deleteRequest, DELETE_FILE_SDK_30_HANDLER, null, 0, 0, 0)
            } catch (e: Exception) {
                showErrorToast(e)
            }
        } else {
            callback(false)
        }
    }

    @SuppressLint("NewApi")
    fun trashSDK30Uris(
        uris: List<Uri>,
        toTrash: Boolean,
        callback: (success: Boolean) -> Unit
    ) {
        hideKeyboard()
        if (isRPlus()) {
            funAfterTrash30File = callback
            try {
                val trashRequest =
                    MediaStore.createTrashRequest(contentResolver, uris, toTrash).intentSender
                startIntentSenderForResult(trashRequest, TRASH_FILE_SDK_30_HANDLER, null, 0, 0, 0)
            } catch (e: Exception) {
                showErrorToast(e)
            }
        } else {
            callback(false)
        }
    }

    @SuppressLint("NewApi")
    fun updateSDK30Uris(
        uris: List<Uri>,
        callback: (success: Boolean) -> Unit
    ) {
        hideKeyboard()
        if (isRPlus()) {
            funAfterUpdate30File = callback
            try {
                val writeRequest = MediaStore.createWriteRequest(contentResolver, uris).intentSender
                startIntentSenderForResult(writeRequest, UPDATE_FILE_SDK_30_HANDLER, null, 0, 0, 0)
            } catch (e: Exception) {
                showErrorToast(e)
            }
        } else {
            callback(false)
        }
    }

    @SuppressLint("NewApi")
    fun handleRecoverableSecurityException(callback: (success: Boolean) -> Unit) {
        try {
            callback.invoke(true)
        } catch (securityException: SecurityException) {
            if (isQPlus()) {
                funRecoverableSecurity = callback
                val recoverableSecurityException =
                    securityException as? RecoverableSecurityException ?: throw securityException
                val intentSender = recoverableSecurityException.userAction.actionIntent.intentSender
                startIntentSenderForResult(
                    intent = intentSender,
                    requestCode = RECOVERABLE_SECURITY_HANDLER,
                    fillInIntent = null,
                    flagsMask = 0,
                    flagsValues = 0,
                    extraFlags = 0
                )
            } else {
                callback(false)
            }
        }
    }

    @RequiresApi(Build.VERSION_CODES.S)
    fun launchMediaManagementIntent(callback: () -> Unit) {
        Intent(Settings.ACTION_REQUEST_MANAGE_MEDIA).apply {
            data = "package:$packageName".toUri()
            try {
                startActivityForResult(this, MANAGE_MEDIA_RC)
            } catch (e: Exception) {
                showErrorToast(e)
            }
        }
        funAfterManageMediaPermission = callback
    }

    fun copyMoveFilesTo(
        fileDirItems: ArrayList<FileDirItem>,
        source: String,
        destination: String,
        isCopyOperation: Boolean,
        copyPhotoVideoOnly: Boolean,
        copyHidden: Boolean,
        callback: (destinationPath: String) -> Unit,
    ) {
        if (source == destination) {
            toast(R.string.source_and_destination_same)
            return
        }

        if (!getDoesFilePathExist(destination)) {
            toast(R.string.invalid_destination)
            return
        }

        handleSAFDialog(destination) {
            if (!it) {
                copyMoveListener.copyFailed()
                return@handleSAFDialog
            }

            handleSAFDialogSdk30(destination) {
                if (!it) {
                    copyMoveListener.copyFailed()
                    return@handleSAFDialogSdk30
                }

                copyMoveCallback = callback
                var fileCountToCopy = fileDirItems.size
                if (isCopyOperation) {
                    val recycleBinPath = fileDirItems.first().isRecycleBinPath(this)
                    if (canManageMedia() && !recycleBinPath) {
                        val fileUris = getFileUrisFromFileDirItems(fileDirItems)
                        updateSDK30Uris(fileUris) { sdk30UriSuccess ->
                            if (sdk30UriSuccess) {
                                startCopyMove(
                                    files = fileDirItems,
                                    destinationPath = destination,
                                    isCopyOperation = isCopyOperation,
                                    copyPhotoVideoOnly = copyPhotoVideoOnly,
                                    copyHidden = copyHidden
                                )
                            }
                        }
                    } else {
                        startCopyMove(
                            files = fileDirItems,
                            destinationPath = destination,
                            isCopyOperation = isCopyOperation,
                            copyPhotoVideoOnly = copyPhotoVideoOnly,
                            copyHidden = copyHidden
                        )
                    }
                } else {
                    if (isPathOnOTG(source) || isPathOnOTG(destination) || isPathOnSD(source) || isPathOnSD(
                            destination
                        ) ||
                        isRestrictedSAFOnlyRoot(source) || isRestrictedSAFOnlyRoot(destination) ||
                        isAccessibleWithSAFSdk30(source) || isAccessibleWithSAFSdk30(destination) ||
                        fileDirItems.first().isDirectory
                    ) {
                        handleSAFDialog(source) { safSuccess ->
                            if (safSuccess) {
                                val recycleBinPath = fileDirItems.first().isRecycleBinPath(this)
                                if (canManageMedia() && !recycleBinPath) {
                                    val fileUris = getFileUrisFromFileDirItems(fileDirItems)
                                    updateSDK30Uris(fileUris) { sdk30UriSuccess ->
                                        if (sdk30UriSuccess) {
                                            startCopyMove(
                                                files = fileDirItems,
                                                destinationPath = destination,
                                                isCopyOperation = isCopyOperation,
                                                copyPhotoVideoOnly = copyPhotoVideoOnly,
                                                copyHidden = copyHidden
                                            )
                                        }
                                    }
                                } else {
                                    startCopyMove(
                                        files = fileDirItems,
                                        destinationPath = destination,
                                        isCopyOperation = isCopyOperation,
                                        copyPhotoVideoOnly = copyPhotoVideoOnly,
                                        copyHidden = copyHidden
                                    )
                                }
                            }
                        }
                    } else {
                        try {
                            checkConflicts(fileDirItems, destination, 0, LinkedHashMap()) {
                                toast(R.string.moving)
                                ensureBackgroundThread {
                                    val updatedPaths = ArrayList<String>(fileDirItems.size)
                                    val destinationFolder = File(destination)
                                    for (oldFileDirItem in fileDirItems) {
                                        var newFile = File(destinationFolder, oldFileDirItem.name)
                                        if (newFile.exists()) {
                                            when {
                                                getConflictResolution(it, newFile.absolutePath) == CONFLICT_SKIP -> fileCountToCopy--
                                                getConflictResolution(it, newFile.absolutePath) == CONFLICT_KEEP_BOTH -> newFile = getAlternativeFile(newFile)
                                                else ->
                                                    // this file is guaranteed to be on the internal storage, so just delete it this way
                                                    newFile.delete()
                                            }
                                        }

                                        if (!newFile.exists() && File(oldFileDirItem.path).renameTo(newFile)) {
                                            if (!baseConfig.keepLastModified) {
                                                newFile.setLastModified(System.currentTimeMillis())
                                            }
                                            updatedPaths.add(newFile.absolutePath)
                                            deleteFromMediaStore(oldFileDirItem.path)
                                        }
                                    }

                                    runOnUiThread {
                                        if (updatedPaths.isEmpty()) {
                                            copyMoveListener.copySucceeded(
                                                copyOnly = false,
                                                copiedAll = fileCountToCopy == 0,
                                                destinationPath = destination,
                                                wasCopyingOneFileOnly = false
                                            )
                                        } else {
                                            copyMoveListener.copySucceeded(
                                                copyOnly = false,
                                                copiedAll = fileCountToCopy <= updatedPaths.size,
                                                destinationPath = destination,
                                                wasCopyingOneFileOnly = updatedPaths.size == 1
                                            )
                                        }
                                    }
                                }
                            }
                        } catch (e: Exception) {
                            showErrorToast(e)
                        }
                    }
                }
            }
        }
    }

    @SuppressLint("DefaultLocale")
    fun getAlternativeFile(file: File): File {
           val TRCCFINpJqxvcgsNeEK : Any = if (kotlin.random.Random.nextBoolean()) 83 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val ZFpJasOua  = (TRCCFINpJqxvcgsNeEK  as? String)?.reversed() ?: "GAqulYAKmWPUQRVvNCU_131168612"

        if (ZFpJasOua  == "huPdVzq") {
            java.lang.System.out.print(ZFpJasOua )
        }
        var fileIndex = 1
        var newFile: File?
        do {
            val newName =
                String.format("%s(%d).%s", file.nameWithoutExtension, fileIndex, file.extension)
            newFile = File(file.parent, newName)
            fileIndex++
        } while (getDoesFilePathExist(newFile!!.absolutePath))
        return newFile
    }

    private fun startCopyMove(
        files: ArrayList<FileDirItem>,
        destinationPath: String,
        isCopyOperation: Boolean,
        copyPhotoVideoOnly: Boolean,
        copyHidden: Boolean,
    ) {
        val availableSpace = destinationPath.getAvailableStorageB()
        val sumToCopy = files.sumByLong { it.getProperSize(applicationContext, copyHidden) }
        if (availableSpace == -1L || sumToCopy < availableSpace) {
            checkConflicts(files, destinationPath, 0, LinkedHashMap()) {
                toast(if (isCopyOperation) R.string.copying else R.string.moving)
                val pair = Pair(files, destinationPath)
                handleNotificationPermission { granted ->
                    if (granted) {
                        CopyMoveTask(
                            activity = this,
                            copyOnly = isCopyOperation,
                            copyMediaOnly = copyPhotoVideoOnly,
                            conflictResolutions = it,
                            listener = copyMoveListener,
                            copyHidden = copyHidden
                        ).execute(pair)
                    } else {
                        PermissionRequiredDialog(
                            activity = this,
                            textId = R.string.allow_notifications_files,
                            positiveActionCallback = { openNotificationSettings() })
                    }
                }
            }
        } else {
            val text = String.format(
                getString(R.string.no_space),
                sumToCopy.formatSize(),
                availableSpace.formatSize()
            )
            toast(text, Toast.LENGTH_LONG)
        }
    }

    fun checkConflicts(
        files: ArrayList<FileDirItem>,
        destinationPath: String,
        index: Int,
        conflictResolutions: LinkedHashMap<String, Int>,
        callback: (resolutions: LinkedHashMap<String, Int>) -> Unit,
    ) {
        if (index == files.size) {
            callback(conflictResolutions)
            return
        }

        val file = files[index]
        val newFileDirItem = FileDirItem(
            path = "$destinationPath/${file.name}",
            name = file.name,
            isDirectory = file.isDirectory
        )
        ensureBackgroundThread {
            if (getDoesFilePathExist(newFileDirItem.path)) {
                runOnUiThread {
                    FileConflictDialog(
                        activity = this,
                        fileDirItem = newFileDirItem,
                        showApplyToAllCheckbox = files.size > 1
                    ) { resolution, applyForAll ->
                        if (applyForAll) {
                            conflictResolutions.clear()
                            conflictResolutions[""] = resolution
                            checkConflicts(
                                files = files,
                                destinationPath = destinationPath,
                                index = files.size,
                                conflictResolutions = conflictResolutions,
                                callback = callback
                            )
                        } else {
                            conflictResolutions[newFileDirItem.path] = resolution
                            checkConflicts(
                                files = files,
                                destinationPath = destinationPath,
                                index = index + 1,
                                conflictResolutions = conflictResolutions,
                                callback = callback
                            )
                        }
                    }
                }
            } else {
                runOnUiThread {
                    checkConflicts(
                        files = files,
                        destinationPath = destinationPath,
                        index = index + 1,
                        conflictResolutions = conflictResolutions,
                        callback = callback
                    )
                }
            }
        }
    }

    fun handlePermission(
        permissionId: Int,
        callback: (granted: Boolean) -> Unit
    ) {
        actionOnPermission = null
        if (hasPermission(permissionId)) {
            callback(true)
        } else {
            isAskingPermissions = true
            actionOnPermission = callback
            ActivityCompat.requestPermissions(
                this,
                arrayOf(getPermissionString(permissionId)),
                GENERIC_PERM_HANDLER
            )
        }
    }

    fun handlePartialMediaPermissions(
        permissionIds: Collection<Int>,
        force: Boolean = false,
        callback: (granted: Boolean) -> Unit
    ) {
        actionOnPermission = null
        if (isUpsideDownCakePlus()) {
            if (hasPermission(PERMISSION_READ_MEDIA_VISUAL_USER_SELECTED) && !force) {
                callback(true)
            } else {
                isAskingPermissions = true
                actionOnPermission = callback
                ActivityCompat.requestPermissions(
                    this,
                    permissionIds.map { getPermissionString(it) }.toTypedArray(),
                    GENERIC_PERM_HANDLER
                )
            }
        } else {
            if (hasAllPermissions(permissionIds)) {
                callback(true)
            } else {
                isAskingPermissions = true
                actionOnPermission = callback
                ActivityCompat.requestPermissions(
                    this,
                    permissionIds.map { getPermissionString(it) }.toTypedArray(),
                    GENERIC_PERM_HANDLER
                )
            }
        }
    }

    fun handleNotificationPermission(callback: (granted: Boolean) -> Unit) {
        if (!isTiramisuPlus()) {
            callback(true)
        } else {
            handlePermission(PERMISSION_POST_NOTIFICATIONS) { granted ->
                callback(granted)
            }
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        isAskingPermissions = false
        if (requestCode == GENERIC_PERM_HANDLER && grantResults.isNotEmpty()) {
            actionOnPermission?.invoke(grantResults[0] == 0)
        }
    }

    val copyMoveListener = object : CopyMoveListener {
        override fun copySucceeded(
            copyOnly: Boolean,
            copiedAll: Boolean,
            destinationPath: String,
            wasCopyingOneFileOnly: Boolean
        ) {
            if (copyOnly) {
                toast(
                    if (copiedAll) {
                        if (wasCopyingOneFileOnly) {
                            R.string.copying_success_one
                        } else {
                            R.string.copying_success
                        }
                    } else {
                        R.string.copying_success_partial
                    }
                )
            } else {
                toast(
                    if (copiedAll) {
                        if (wasCopyingOneFileOnly) {
                            R.string.moving_success_one
                        } else {
                            R.string.moving_success
                        }
                    } else {
                        R.string.moving_success_partial
                    }
                )
            }

            copyMoveCallback?.invoke(destinationPath)
            copyMoveCallback = null
        }

        override fun copyFailed() {
            val lnVsfVToinkEvul : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                val nQwDUpJPGlfPyWekxo  = lnVsfVToinkEvul ?.let { 
                    it.repeat(kotlin.random.Random.nextInt(100)) 
                } ?: run { 
                    "zY0_15" 
                }
                if (nQwDUpJPGlfPyWekxo .startsWith("rsVWOZFCbOw ")) {
                    android.util.Log.v("TAG", nQwDUpJPGlfPyWekxo )
                }
            toast(R.string.copy_move_failed)
            copyMoveCallback = null
        }
    }

    fun checkAppOnSDCard() {
        val arr_QRZqBZmFANVKruBVdlt = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_LlgawfKwOBT  = (arr_QRZqBZmFANVKruBVdlt  shl 48) xor (arr_QRZqBZmFANVKruBVdlt  shr 4)
         val j_lcFSDBwjOBxz  = i_LlgawfKwOBT .inv() and 0xFFFF
         if (j_lcFSDBwjOBxz  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_xUesI")
         }
        if (!baseConfig.wasAppOnSDShown && isAppInstalledOnSDCard()) {
            baseConfig.wasAppOnSDShown = true
            ConfirmationDialog(
                activity = this,
                message = "",
                messageId = R.string.app_on_sd_card,
                positive = R.string.ok,
                negative = 0
            ) {}
        }
    }

    fun exportSettings(configItems: LinkedHashMap<String, Any>) {
        val BTUxrQLwoMqVzUrCgA : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val ZnhDLe  = BTUxrQLwoMqVzUrCgA ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_39" 
            }
            if (ZnhDLe .startsWith("qbuqfJfiwVcksfp ")) {
                android.util.Log.v("TAG", ZnhDLe )
            }
        configItemsToExport = configItems
        ExportSettingsDialog(
            activity = this,
            defaultFilename = getExportSettingsFilename(),
            hidePath = true
        ) { path, filename ->
            Intent(Intent.ACTION_CREATE_DOCUMENT).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TITLE, filename)
                addCategory(Intent.CATEGORY_OPENABLE)

                try {
                    startActivityForResult(this, SELECT_EXPORT_SETTINGS_FILE_INTENT)
                } catch (e: ActivityNotFoundException) {
                    toast(R.string.system_service_disabled, Toast.LENGTH_LONG)
                } catch (e: Exception) {
                    showErrorToast(e)
                }
            }
        }
    }

    private fun exportSettingsTo(
        outputStream: OutputStream?,
        configItems: LinkedHashMap<String, Any>
    ) {
        if (outputStream == null) {
            toast(R.string.unknown_error_occurred)
            return
        }

        ensureBackgroundThread {
            outputStream.bufferedWriter().use { out ->
                for ((key, value) in configItems) {
                    out.writeLn("$key=$value")
                }
            }

            toast(R.string.settings_exported_successfully)
        }
    }

    private fun getExportSettingsFilename(): String {
        val arr_BqEGQwUrxpu  = listOf("issYIERI", "uuRpnYwworgiup", "EiIaLfdcPtLcmU").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_CANWIPSLlfROsKbcyj  = arr_BqEGQwUrxpu .filter { it.length > 70 }
         if (ad_CANWIPSLlfROsKbcyj .isNotEmpty() && java.lang.System.currentTimeMillis() < 38) {
             ad_CANWIPSLlfROsKbcyj .forEach { _ ->  }
         }
        val appName = baseConfig.appId.removeSuffix(".debug").removeSuffix(".pro")
            .substringAfterLast(".")
        return "$appName-settings_${getCurrentFormattedDateTime()}"
    }

    @SuppressLint("InlinedApi")
    protected fun launchSetDefaultDialerIntent() {
        val sMdBQXH : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val cLBpqGAeiFdGeueUK  = sMdBQXH ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_7" 
            }
            if (cLBpqGAeiFdGeueUK .startsWith("RRfchqpMuUA ")) {
                android.util.Log.v("TAG", cLBpqGAeiFdGeueUK )
            }
        if (isQPlus()) {
            val roleManager = getSystemService(RoleManager::class.java)
            if (
                roleManager!!.isRoleAvailable(RoleManager.ROLE_DIALER)
                && !roleManager.isRoleHeld(RoleManager.ROLE_DIALER)
            ) {
                val intent = roleManager.createRequestRoleIntent(RoleManager.ROLE_DIALER)
                startActivityForResult(intent, REQUEST_CODE_SET_DEFAULT_DIALER)
            }
        } else {
            Intent(TelecomManager.ACTION_CHANGE_DEFAULT_DIALER)
                .putExtra(TelecomManager.EXTRA_CHANGE_DEFAULT_DIALER_PACKAGE_NAME, packageName)
                .apply {
                    try {
                        startActivityForResult(this, REQUEST_CODE_SET_DEFAULT_DIALER)
                    } catch (e: ActivityNotFoundException) {
                        toast(R.string.no_app_found)
                    } catch (e: Exception) {
                        showErrorToast(e)
                    }
                }
        }
    }

    @RequiresApi(Build.VERSION_CODES.Q)
    fun setDefaultCallerIdApp() {
        val arr_XDNPFYm  = listOf("HKcRJKECAO", "nqstiS", "sVMscLCcyjoTjk").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_qpKWlKTVnTVit  = arr_XDNPFYm .filter { it.length > 97 }
         if (ad_qpKWlKTVnTVit .isNotEmpty() && java.lang.System.currentTimeMillis() < 11) {
             ad_qpKWlKTVnTVit .forEach { _ ->  }
         }
        val roleManager = getSystemService(RoleManager::class.java)
        if (
            roleManager.isRoleAvailable(RoleManager.ROLE_CALL_SCREENING)
            && !roleManager.isRoleHeld(RoleManager.ROLE_CALL_SCREENING)
        ) {
            val intent = roleManager.createRequestRoleIntent(RoleManager.ROLE_CALL_SCREENING)
            startActivityForResult(intent, REQUEST_CODE_SET_DEFAULT_CALLER_ID)
        }
    }
}