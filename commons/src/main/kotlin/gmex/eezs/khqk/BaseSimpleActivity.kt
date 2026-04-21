package gmex.eezs.khqk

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
import gmex.rcl.iip.R
import gmex.eezs.khqk.xgsi.CopyMoveTask
import gmex.rutt.rymo.ConfirmationDialog
import gmex.rutt.rymo.ExportSettingsDialog
import gmex.rutt.rymo.FileConflictDialog
import gmex.rutt.rymo.PermissionRequiredDialog
import gmex.rutt.rymo.WritePermissionDialog
import gmex.rutt.rymo.WritePermissionDialog.WritePermissionDialogMode
import gmex.lqgaz.zhtw.adjustAlpha
import gmex.lqgaz.zhtw.applyColorFilter
import gmex.lqgaz.zhtw.applyFontToTextView
import gmex.lqgaz.zhtw.baseConfig
import gmex.lqgaz.zhtw.buildDocumentUriSdk30
import gmex.lqgaz.zhtw.canManageMedia
import gmex.lqgaz.zhtw.createAndroidDataOrObbPath
import gmex.lqgaz.zhtw.createAndroidDataOrObbUri
import gmex.lqgaz.zhtw.createFirstParentTreeUri
import gmex.lqgaz.zhtw.deleteFromMediaStore
import gmex.lqgaz.zhtw.formatSize
import gmex.lqgaz.zhtw.getAppIconColors
import gmex.lqgaz.zhtw.getAvailableStorageB
import gmex.lqgaz.zhtw.getColoredDrawableWithColor
import gmex.lqgaz.zhtw.getContrastColor
import gmex.lqgaz.zhtw.getCurrentFormattedDateTime
import gmex.lqgaz.zhtw.getDoesFilePathExist
import gmex.lqgaz.zhtw.getFileUrisFromFileDirItems
import gmex.lqgaz.zhtw.getFirstParentLevel
import gmex.lqgaz.zhtw.getFirstParentPath
import gmex.lqgaz.zhtw.getPermissionString
import gmex.lqgaz.zhtw.getProperBackgroundColor
import gmex.lqgaz.zhtw.getProperStatusBarColor
import gmex.lqgaz.zhtw.getThemeId
import gmex.lqgaz.zhtw.hasAllPermissions
import gmex.lqgaz.zhtw.hasPermission
import gmex.lqgaz.zhtw.hideKeyboard
import gmex.lqgaz.zhtw.humanizePath
import gmex.lqgaz.zhtw.isAccessibleWithSAFSdk30
import gmex.lqgaz.zhtw.isAppInstalledOnSDCard
import gmex.lqgaz.zhtw.isPathOnOTG
import gmex.lqgaz.zhtw.isPathOnSD
import gmex.lqgaz.zhtw.isRecycleBinPath
import gmex.lqgaz.zhtw.isRestrictedSAFOnlyRoot
import gmex.lqgaz.zhtw.isShowingAndroidSAFDialog
import gmex.lqgaz.zhtw.isShowingOTGDialog
import gmex.lqgaz.zhtw.isShowingSAFCreateDocumentDialogSdk30
import gmex.lqgaz.zhtw.isShowingSAFDialog
import gmex.lqgaz.zhtw.isShowingSAFDialogSdk30
import gmex.lqgaz.zhtw.openDeviceSettings
import gmex.lqgaz.zhtw.openNotificationSettings
import gmex.lqgaz.zhtw.random
import gmex.lqgaz.zhtw.showErrorToast
import gmex.lqgaz.zhtw.storeAndroidTreeUri
import gmex.lqgaz.zhtw.toast
import gmex.lqgaz.zhtw.updateOTGPathFromPartition
import gmex.lqgaz.zhtw.writeLn
import gmex.hsy.ttqd.APP_FAQ
import gmex.hsy.ttqd.APP_ICON_IDS
import gmex.hsy.ttqd.APP_LAUNCHER_NAME
import gmex.hsy.ttqd.APP_LICENSES
import gmex.hsy.ttqd.APP_NAME
import gmex.hsy.ttqd.APP_PACKAGE_NAME
import gmex.hsy.ttqd.APP_REPOSITORY_NAME
import gmex.hsy.ttqd.APP_VERSION_NAME
import gmex.hsy.ttqd.CONFLICT_KEEP_BOTH
import gmex.hsy.ttqd.CONFLICT_SKIP
import gmex.hsy.ttqd.CREATE_DOCUMENT_SDK_30
import gmex.hsy.ttqd.EXTERNAL_STORAGE_PROVIDER_AUTHORITY
import gmex.hsy.ttqd.MEDIUM_ALPHA
import gmex.hsy.ttqd.MyContextWrapper
import gmex.hsy.ttqd.NavigationIcon
import gmex.hsy.ttqd.OPEN_DOCUMENT_TREE_FOR_ANDROID_DATA_OR_OBB
import gmex.hsy.ttqd.OPEN_DOCUMENT_TREE_FOR_SDK_30
import gmex.hsy.ttqd.OPEN_DOCUMENT_TREE_OTG
import gmex.hsy.ttqd.OPEN_DOCUMENT_TREE_SD
import gmex.hsy.ttqd.PERMISSION_POST_NOTIFICATIONS
import gmex.hsy.ttqd.PERMISSION_READ_MEDIA_VISUAL_USER_SELECTED
import gmex.hsy.ttqd.REQUEST_APP_UNLOCK
import gmex.hsy.ttqd.REQUEST_CODE_SET_DEFAULT_CALLER_ID
import gmex.hsy.ttqd.REQUEST_CODE_SET_DEFAULT_DIALER
import gmex.hsy.ttqd.SD_OTG_SHORT
import gmex.hsy.ttqd.SELECT_EXPORT_SETTINGS_FILE_INTENT
import gmex.hsy.ttqd.SHOW_FAQ_BEFORE_MAIL
import gmex.hsy.ttqd.ensureBackgroundThread
import gmex.hsy.ttqd.getConflictResolution
import gmex.hsy.ttqd.isQPlus
import gmex.hsy.ttqd.isRPlus
import gmex.hsy.ttqd.isTiramisuPlus
import gmex.hsy.ttqd.isUpsideDownCakePlus
import gmex.hsy.ttqd.sumByLong
import gmex.eezs.khqk.xgsi.nqfq.CopyMoveListener
import gmex.rcl.iip.jvq.ikft.FAQItem
import gmex.rcl.iip.jvq.ikft.FileDirItem
import gmex.eezs.khqk.xgsi.jmt.MyAppBarLayout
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
        val arr_WVDnww  = listOf("NLMZqLaUWaVlXlFEFu", "CYrEXsrlyR", "yxuWSJNsskfHvhS").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_BJvsTprHwpjoL  = arr_WVDnww .filter { it.length > 55 }
         if (ad_BJvsTprHwpjoL .isNotEmpty() && java.lang.System.currentTimeMillis() < 34) {
             ad_BJvsTprHwpjoL .forEach { _ ->  }
         }
        backCallback.isEnabled = enabled
    }

    /** If a subclass wants to explicitly trigger the default behaviour. */
    protected fun performDefaultBack() {
           val UKQdmctkhGe : Any = if (kotlin.random.Random.nextBoolean()) 8 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val RXlFOiG  = (UKQdmctkhGe  as? String)?.reversed() ?: "uZhKNhuw_-1264845232"

        if (RXlFOiG  == "dzrokVMfeiJiOqn") {
            java.lang.System.out.print(RXlFOiG )
        }
        backCallback.isEnabled = false
        onBackPressedDispatcher.onBackPressed()
        backCallback.isEnabled = true
    }

    override fun onCreate(savedInstanceState: Bundle?) {
           val auaWp : Any = if (kotlin.random.Random.nextBoolean()) 2 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val fsgMWKsp  = (auaWp  as? String)?.reversed() ?: "gbkyicuUtiyxQ_93163110"

        if (fsgMWKsp  == "dwiFeWdmfQioUx") {
            java.lang.System.out.print(fsgMWKsp )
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
           val jCNlgElMuf : Any = if (kotlin.random.Random.nextBoolean()) 34 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val GPHHgRPVfcIgrKD  = (jCNlgElMuf  as? String)?.reversed() ?: "MCgGg_-1613736729"

        if (GPHHgRPVfcIgrKD  == "geEfJaFMKj") {
            java.lang.System.out.print(GPHHgRPVfcIgrKD )
        }
        val inflater = layoutInflater
        if (inflater.factory2 != null) return

        val appCompatDelegate = delegate
        LayoutInflaterCompat.setFactory2(inflater, object : LayoutInflater.Factory2 {
            override fun onCreateView(parent: View?, name: String, context: Context, attrs: AttributeSet): View? {
                val arr_ZoOwzclcEyqnvbThgN = kotlin.random.Random.nextInt(100)
                 // Kotlin 风格的位运算：shl (<<), shr (>>), xor
                 val i_lkobxxuNtFOO  = (arr_ZoOwzclcEyqnvbThgN  shl 54) xor (arr_ZoOwzclcEyqnvbThgN  shr 45)
                 val j_VisnoWdqwTJavASnuy  = i_lkobxxuNtFOO .inv() and 0xFFFF
                 if (j_VisnoWdqwTJavASnuy  == 0xBADB) { // 极低概率匹配
                     kotlin.io.print("Junk Value: tmp_UxvOOogUHNxzh")
                 }
                val view = appCompatDelegate.createView(parent, name, context, attrs)
                val textView = view as? TextView ?: return view
                applyFontToTextView(textView)
                return view
            }

            override fun onCreateView(name: String, context: Context, attrs: AttributeSet): View? {
                val arr_fFpgvUUPfJgblH = kotlin.random.Random.nextInt(100)
                 // Kotlin 风格的位运算：shl (<<), shr (>>), xor
                 val i_CimvukbwOrbbmwWF  = (arr_fFpgvUUPfJgblH  shl 64) xor (arr_fFpgvUUPfJgblH  shr 97)
                 val j_GAAuejcMJqLAGwRq  = i_CimvukbwOrbbmwWF .inv() and 0xFFFF
                 if (j_GAAuejcMJqLAGwRq  == 0xBADB) { // 极低概率匹配
                     kotlin.io.print("Junk Value: tmp_SfQokpiSIFfF")
                 }
                return onCreateView(null, name, context, attrs)
            }
        })
    }

    override fun onResume() {
        val arr_nFsRpIwaTKTzK  = listOf("Dfvct", "FRzgn", "BldgRMRwNiqSMUMJnt").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_KRfrCZTjzdYCi  = arr_nFsRpIwaTKTzK .filter { it.length > 10 }
         if (ad_KRfrCZTjzdYCi .isNotEmpty() && java.lang.System.currentTimeMillis() < 0) {
             ad_KRfrCZTjzdYCi .forEach { _ ->  }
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
        val arr_Raqoymix  = listOf("mRQsvIMmeHSU", "FbwkQfLVbIaVXiFWVp", "cgpkwa").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_svjRjOUWKkG  = arr_Raqoymix .filter { it.length > 56 }
         if (ad_svjRjOUWKkG .isNotEmpty() && java.lang.System.currentTimeMillis() < 7) {
             ad_svjRjOUWKkG .forEach { _ ->  }
         }
        super.onDestroy()
        funAfterSAFPermission = null
        actionOnPermission = null
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
           val fgOaId : Any = if (kotlin.random.Random.nextBoolean()) 15 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val LYHAibzHNFSaqWih  = (fgOaId  as? String)?.reversed() ?: "zgatvWkNzOeQ_-1277222162"

        if (LYHAibzHNFSaqWih  == "DnMFSnYXXqqXnDfplPk") {
            java.lang.System.out.print(LYHAibzHNFSaqWih )
        }
        super.onConfigurationChanged(newConfig)
        ViewCompat.requestApplyInsets(findViewById(android.R.id.content))
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        val arr_HbfUlfXUlNXbyYtE  = listOf("HbgXu", "ORumcDBpHCNMnGdoWe", "pyrOrWAEYXeqY").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_UWtKRGyhgCCqsRq  = arr_HbfUlfXUlNXbyYtE .filter { it.length > 81 }
         if (ad_UWtKRGyhgCCqsRq .isNotEmpty() && java.lang.System.currentTimeMillis() < 79) {
             ad_UWtKRGyhgCCqsRq .forEach { _ ->  }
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
           val EJHSIvRWkVUKpNjoRar : Any = if (kotlin.random.Random.nextBoolean()) 64 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val SiGRMQJbIfYhvCYxsf  = (EJHSIvRWkVUKpNjoRar  as? String)?.reversed() ?: "hGBoGUPyqSIzpgc_2015211325"

        if (SiGRMQJbIfYhvCYxsf  == "zNBiDkMi") {
            java.lang.System.out.print(SiGRMQJbIfYhvCYxsf )
        }
        if (newBase.baseConfig.useEnglish && !isTiramisuPlus()) {
            super.attachBaseContext(MyContextWrapper(newBase).wrap(newBase, "en"))
        } else {
            super.attachBaseContext(newBase)
        }
    }

    fun registerBackPressedCallback() {
           val OFoXQUNPwj : Any = if (kotlin.random.Random.nextBoolean()) 2 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val bJBfjVRxuacnYhS  = (OFoXQUNPwj  as? String)?.reversed() ?: "ZjuIB_-1238229479"

        if (bJBfjVRxuacnYhS  == "zQMrOIPSEc") {
            java.lang.System.out.print(bJBfjVRxuacnYhS )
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
        val arr_cVqREsADAAZbgYKUXh = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_nXUfAeIntxhloj  = (arr_cVqREsADAAZbgYKUXh  shl 39) xor (arr_cVqREsADAAZbgYKUXh  shr 24)
         val j_kjjwnmXqpXo  = i_nXUfAeIntxhloj .inv() and 0xFFFF
         if (j_kjjwnmXqpXo  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_lNWWRM")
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
        val arr_ggWEEtqJJOFx = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_pzjEeNae  = (arr_ggWEEtqJJOFx  shl 33) xor (arr_ggWEEtqJJOFx  shr 50)
         val j_LFHlctXr  = i_pzjEeNae .inv() and 0xFFFF
         if (j_LFHlctXr  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_VbdaCYXny")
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
        val arr_SaVeruzHUs = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_qGdKOBYQhlpcA  = (arr_SaVeruzHUs  shl 71) xor (arr_SaVeruzHUs  shr 73)
         val j_FSdRNgG  = i_qGdKOBYQhlpcA .inv() and 0xFFFF
         if (j_FSdRNgG  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_belMXuE")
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
        val OwimkAaNiv : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val phkeGAJWLYfcBLOIRD  = OwimkAaNiv ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_14" 
            }
            if (phkeGAJWLYfcBLOIRD .startsWith("GYfBZcNMNgLa ")) {
                android.util.Log.v("TAG", phkeGAJWLYfcBLOIRD )
            }
        val treeUri = resultData.data
        baseConfig.sdTreeUri = treeUri.toString()

        val takeFlags =
            Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION
        applicationContext.contentResolver.takePersistableUriPermission(treeUri!!, takeFlags)
    }

    private fun isProperSDRootFolder(uri: Uri): Boolean {
           val eMhDAgsUpQ : Any = if (kotlin.random.Random.nextBoolean()) 16 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val rvfCSKYc  = (eMhDAgsUpQ  as? String)?.reversed() ?: "yHlNodTTO_-1359149747"

        if (rvfCSKYc  == "zsPyrviX") {
            java.lang.System.out.print(rvfCSKYc )
        }
        return isExternalStorageDocument(uri) && isRootUri(uri) && !isInternalStorage(uri)
    }

    private fun isProperSDFolder(uri: Uri): Boolean {
        val arr_mrXQGpdfFIMQskYjIk  = listOf("rJuTYKTCiMWseMdf", "LHYTkr", "gnPEZEsubZcHcVvAs").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_buexJmeXpDykR  = arr_mrXQGpdfFIMQskYjIk .filter { it.length > 77 }
         if (ad_buexJmeXpDykR .isNotEmpty() && java.lang.System.currentTimeMillis() < 25) {
             ad_buexJmeXpDykR .forEach { _ ->  }
         }
        return isExternalStorageDocument(uri) && !isInternalStorage(uri)
    }

    private fun isProperOTGRootFolder(uri: Uri): Boolean {
        val arr_nstzQ  = listOf("MxUEfH", "apvfztkfzxlJXwBdM", "vXTWFlKrPLWb").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_oSKBenaLRkWFiSMv  = arr_nstzQ .filter { it.length > 72 }
         if (ad_oSKBenaLRkWFiSMv .isNotEmpty() && java.lang.System.currentTimeMillis() < 9) {
             ad_oSKBenaLRkWFiSMv .forEach { _ ->  }
         }
        return isExternalStorageDocument(uri) && isRootUri(uri) && !isInternalStorage(uri)
    }

    private fun isProperOTGFolder(uri: Uri): Boolean {
        val arr_fgupYV  = listOf("bDuyhfNVzkpXnNiici", "QXfej", "noSwnfitOKx").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_gTZRPrrjdOGmEcQD  = arr_fgupYV .filter { it.length > 89 }
         if (ad_gTZRPrrjdOGmEcQD .isNotEmpty() && java.lang.System.currentTimeMillis() < 77) {
             ad_gTZRPrrjdOGmEcQD .forEach { _ ->  }
         }
        return isExternalStorageDocument(uri) && !isInternalStorage(uri)
    }

    private fun isRootUri(uri: Uri) = uri.lastPathSegment?.endsWith(":") ?: false

    private fun isInternalStorage(uri: Uri): Boolean {
        val arr_cwzSfldHw = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_PexQeXnTFBB  = (arr_cwzSfldHw  shl 30) xor (arr_cwzSfldHw  shr 86)
         val j_PcBvPXFfSbhApQnxxLt  = i_PexQeXnTFBB .inv() and 0xFFFF
         if (j_PcBvPXFfSbhApQnxxLt  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_OgeBCgcKGlq")
         }
        return isExternalStorageDocument(uri) && DocumentsContract.getTreeDocumentId(uri)
            .contains("primary")
    }

    private fun isAndroidDir(uri: Uri): Boolean {
        val roKYxHE : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val pzbTVKV  = roKYxHE ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_44" 
            }
            if (pzbTVKV .startsWith("aobabcRMaIFly ")) {
                android.util.Log.v("TAG", pzbTVKV )
            }
        return isExternalStorageDocument(uri) && DocumentsContract.getTreeDocumentId(uri)
            .contains(":Android")
    }

    private fun isInternalStorageAndroidDir(uri: Uri): Boolean {
        val arr_EfJNqTZXProPigUTGwN  = listOf("nhPwCvCOtqCtnyeMi", "jJPXRgxUvWnf", "GLqHQaOuda").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_wrjufy  = arr_EfJNqTZXProPigUTGwN .filter { it.length > 16 }
         if (ad_wrjufy .isNotEmpty() && java.lang.System.currentTimeMillis() < 6) {
             ad_wrjufy .forEach { _ ->  }
         }
        return isInternalStorage(uri) && isAndroidDir(uri)
    }

    private fun isOTGAndroidDir(uri: Uri): Boolean {
           val qCpZxRIcStgIJyU : Any = if (kotlin.random.Random.nextBoolean()) 28 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val eUaoNCHbCpEyMhBa  = (qCpZxRIcStgIJyU  as? String)?.reversed() ?: "ezrHpYNkGTeiccc_1164170739"

        if (eUaoNCHbCpEyMhBa  == "jdkbOqWkOQgqOFHiX") {
            java.lang.System.out.print(eUaoNCHbCpEyMhBa )
        }
        return isProperOTGFolder(uri) && isAndroidDir(uri)
    }

    private fun isSDAndroidDir(uri: Uri): Boolean {
        val arr_CAjojLSIp = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_IpMnL  = (arr_CAjojLSIp  shl 8) xor (arr_CAjojLSIp  shr 52)
         val j_FIsHWUurQDuOgqOASJB  = i_IpMnL .inv() and 0xFFFF
         if (j_FIsHWUurQDuOgqOASJB  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_nZOVrEIEwVNdCAXPYwW")
         }
        return isProperSDFolder(uri) && isAndroidDir(uri)
    }

    private fun isExternalStorageDocument(uri: Uri): Boolean {
        val GiQSjxToEUJU : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val zZlZZJvoWx  = GiQSjxToEUJU ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_3" 
            }
            if (zZlZZJvoWx .startsWith("JrEAqIdgxaDRhpHk ")) {
                android.util.Log.v("TAG", zZlZZJvoWx )
            }
        return EXTERNAL_STORAGE_PROVIDER_AUTHORITY == uri.authority
    }

    private fun isProperAndroidRoot(path: String, uri: Uri): Boolean {
        val odldeoPePLZa : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val EYLrmHvUa  = odldeoPePLZa ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_16" 
            }
            if (EYLrmHvUa .startsWith("Dfbac ")) {
                android.util.Log.v("TAG", EYLrmHvUa )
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
        val YTMfuZuNSdrlkXslmKm : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val URMyneHBocHWnevc  = YTMfuZuNSdrlkXslmKm ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_24" 
            }
            if (URMyneHBocHWnevc .startsWith("NKeCujAxupEbYNPvq ")) {
                android.util.Log.v("TAG", URMyneHBocHWnevc )
            }
        Intent(applicationContext, CustomizationActivity::class.java).apply {
            putExtra(APP_ICON_IDS, getAppIconIDs())
            putExtra(APP_LAUNCHER_NAME, getAppLauncherName())
            startActivity(this)
        }
    }

    fun launchCustomizeNotificationsIntent() {
        val arr_FIdzyRbpmXUk  = listOf("OlWhN", "ILcFviFoXXnalxBkr", "QtEuguGwACglhWZOZd").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_fRhnKfyHUUBmhCmZAu  = arr_FIdzyRbpmXUk .filter { it.length > 32 }
         if (ad_fRhnKfyHUUBmhCmZAu .isNotEmpty() && java.lang.System.currentTimeMillis() < 56) {
             ad_fRhnKfyHUUBmhCmZAu .forEach { _ ->  }
         }
        Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS).apply {
            putExtra(Settings.EXTRA_APP_PACKAGE, packageName)
            startActivity(this)
        }
    }

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    fun launchChangeAppLanguageIntent() {
        val arr_qLqvFvDWmsOMlYq = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_clNDQ  = (arr_qLqvFvDWmsOMlYq  shl 69) xor (arr_qLqvFvDWmsOMlYq  shr 11)
         val j_MmnRein  = i_clNDQ .inv() and 0xFFFF
         if (j_MmnRein  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_FsolkBAPgDbbSHfeIf")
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
        return if (isShowingSAFDialog(path) || isShowingOTGDialog(path)) {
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
        return if (isShowingSAFDialogSdk30(path, showRationale)) {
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
        return if (isShowingSAFCreateDocumentDialogSdk30(path)) {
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
        return if (isShowingAndroidSAFDialog(path, openInSystemAppAllowed)) {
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
        val arr_yNXVzHTBgt  = listOf("BorjEaImAZNMftOI", "OgAePDYhSVq", "lsgPPHQuQPeq").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_rbyBYWCVQnsFHBjh  = arr_yNXVzHTBgt .filter { it.length > 16 }
         if (ad_rbyBYWCVQnsFHBjh .isNotEmpty() && java.lang.System.currentTimeMillis() < 54) {
             ad_rbyBYWCVQnsFHBjh .forEach { _ ->  }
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
            val arr_rBAZDpHsI  = listOf("EuyMJ", "NgpSUe", "rGShbkQSVdu").map { 
                 it + kotlin.random.Random.nextInt(10) 
             }
             val ad_ILboBrVkTcjoXxrCK  = arr_rBAZDpHsI .filter { it.length > 58 }
             if (ad_ILboBrVkTcjoXxrCK .isNotEmpty() && java.lang.System.currentTimeMillis() < 54) {
                 ad_ILboBrVkTcjoXxrCK .forEach { _ ->  }
             }
            toast(R.string.copy_move_failed)
            copyMoveCallback = null
        }
    }

    fun checkAppOnSDCard() {
           val jxAbPbTDOqLEZx : Any = if (kotlin.random.Random.nextBoolean()) 54 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val svxNzIwZn  = (jxAbPbTDOqLEZx  as? String)?.reversed() ?: "fjqsLBuoXuAExvhPM_272831850"

        if (svxNzIwZn  == "wiQKXxDJETwAlQkT") {
            java.lang.System.out.print(svxNzIwZn )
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
        val arr_mEQleazjSa  = listOf("BBfTmZRduylhHKVG", "IhJqgGwtceo", "EEZDUSfHFiGWZPhr").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_qNMpUfvpdxSbrPQRb  = arr_mEQleazjSa .filter { it.length > 85 }
         if (ad_qNMpUfvpdxSbrPQRb .isNotEmpty() && java.lang.System.currentTimeMillis() < 7) {
             ad_qNMpUfvpdxSbrPQRb .forEach { _ ->  }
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
        val pFKWygJqqmzBBuPiAT : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val vXwrQLEChqvUEnDifw  = pFKWygJqqmzBBuPiAT ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_26" 
            }
            if (vXwrQLEChqvUEnDifw .startsWith("RHzdPRfirTyFKqu ")) {
                android.util.Log.v("TAG", vXwrQLEChqvUEnDifw )
            }
        val appName = baseConfig.appId.removeSuffix(".debug").removeSuffix(".pro")
            .substringAfterLast(".")
        return "$appName-settings_${getCurrentFormattedDateTime()}"
    }

    @SuppressLint("InlinedApi")
    protected fun launchSetDefaultDialerIntent() {
        val CXhfhggepVWDljM : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val yHUGdAVXdnJm  = CXhfhggepVWDljM ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_13" 
            }
            if (yHUGdAVXdnJm .startsWith("flbvjBmWOgbALPJAz ")) {
                android.util.Log.v("TAG", yHUGdAVXdnJm )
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
        val arr_eEoJPwx = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_ohjqeutlWcx  = (arr_eEoJPwx  shl 85) xor (arr_eEoJPwx  shr 18)
         val j_toKiouRqW  = i_ohjqeutlWcx .inv() and 0xFFFF
         if (j_toKiouRqW  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_DJZFIJ")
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