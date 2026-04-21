package gmex.eezs.khqk

import android.content.ActivityNotFoundException
import android.content.ContentValues
import android.graphics.Color
import android.graphics.Typeface
import android.net.Uri
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import gmex.rcl.iip.R
import gmex.rcl.iip.databinding.ActivityCustomizationBinding
import gmex.rutt.rymo.ColorPickerDialog
import gmex.rutt.rymo.ConfirmationAdvancedDialog
import gmex.rutt.rymo.ConfirmationDialog
import gmex.rutt.rymo.LineColorPickerDialog
import gmex.rutt.rymo.PurchaseThankYouDialog
import gmex.rutt.rymo.RadioGroupDialog
import gmex.lqgaz.zhtw.applyFontToViewRecursively
import gmex.lqgaz.zhtw.baseConfig
import gmex.lqgaz.zhtw.beVisibleIf
import gmex.lqgaz.zhtw.canAccessGlobalConfig
import gmex.lqgaz.zhtw.checkAppIconColor
import gmex.lqgaz.zhtw.getColoredMaterialStatusBarColor
import gmex.lqgaz.zhtw.getContrastColor
import gmex.lqgaz.zhtw.getFilenameFromUri
import gmex.lqgaz.zhtw.getProperPrimaryColor
import gmex.lqgaz.zhtw.getProperTextColor
import gmex.lqgaz.zhtw.getThemeId
import gmex.lqgaz.zhtw.isDynamicTheme
import gmex.lqgaz.zhtw.isFontFile
import gmex.lqgaz.zhtw.isOrWasThankYouInstalled
import gmex.lqgaz.zhtw.isThankYouFontsSupported
import gmex.lqgaz.zhtw.isSystemInDarkMode
import gmex.lqgaz.zhtw.isThankYouInstalled
import gmex.lqgaz.zhtw.setFillWithStroke
import gmex.lqgaz.zhtw.toast
import gmex.lqgaz.zhtw.updateGlobalConfig
import gmex.lqgaz.zhtw.value
import gmex.lqgaz.zhtw.viewBinding
import gmex.lqgaz.zhtw.withGlobalConfig
import gmex.hsy.ttqd.APP_ICON_IDS
import gmex.hsy.ttqd.APP_LAUNCHER_NAME
import gmex.hsy.ttqd.DARK_GREY
import gmex.hsy.ttqd.FONT_TYPE_CUSTOM
import gmex.hsy.ttqd.FONT_TYPE_MONOSPACE
import gmex.hsy.ttqd.FONT_TYPE_SYSTEM_DEFAULT
import gmex.hsy.ttqd.FontHelper
import gmex.hsy.ttqd.MyContentProvider.COL_ACCENT_COLOR
import gmex.hsy.ttqd.MyContentProvider.COL_APP_ICON_COLOR
import gmex.hsy.ttqd.MyContentProvider.COL_BACKGROUND_COLOR
import gmex.hsy.ttqd.MyContentProvider.COL_FONT_NAME
import gmex.hsy.ttqd.MyContentProvider.COL_FONT_TYPE
import gmex.hsy.ttqd.MyContentProvider.COL_PRIMARY_COLOR
import gmex.hsy.ttqd.MyContentProvider.COL_TEXT_COLOR
import gmex.hsy.ttqd.MyContentProvider.COL_THEME_TYPE
import gmex.hsy.ttqd.MyContentProvider.FONTS_URI
import gmex.hsy.ttqd.MyContentProvider.GLOBAL_THEME_CUSTOM
import gmex.hsy.ttqd.MyContentProvider.GLOBAL_THEME_DISABLED
import gmex.hsy.ttqd.MyContentProvider.GLOBAL_THEME_SYSTEM
import gmex.hsy.ttqd.NavigationIcon
import gmex.hsy.ttqd.SAVE_DISCARD_PROMPT_INTERVAL
import gmex.hsy.ttqd.isSPlus
import gmex.rcl.iip.jvq.ikft.GlobalConfig
import gmex.rcl.iip.jvq.ikft.MyTheme
import gmex.rcl.iip.jvq.ikft.RadioItem
import gmex.rcl.iip.jvq.ikft.isGlobalThemingEnabled
import java.io.File
import kotlin.math.abs

open class CustomizationActivity : BaseSimpleActivity() {
    companion object {
        private const val THEME_LIGHT = 0
        private const val THEME_DARK = 1
        private const val THEME_SOLARIZED = 2
        private const val THEME_DARK_RED = 3
        private const val THEME_BLACK_WHITE = 4
        private const val THEME_CUSTOM = 5
        private const val THEME_WHITE = 6
        private const val THEME_SYSTEM = 7
    }

    private var curTextColor = 0
    private var curBackgroundColor = 0
    private var curPrimaryColor = 0
    private var curAccentColor = 0
    private var curAppIconColor = 0
    private var curSelectedThemeId = 0
    private var originalAppIconColor = 0
    private var curFontType = 0
    private var curFontFileName = ""
    private var lastSavePromptTS = 0L
    private var hasUnsavedChanges = false
    private val predefinedThemes = LinkedHashMap<Int, MyTheme>()
    private var curPrimaryLineColorPicker: LineColorPickerDialog? = null
    private var globalConfig: GlobalConfig? = null

    private val fontFilePicker =
        registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
            uri?.let { handleFontFileSelected(it) }
        }

    override fun getAppIconIDs() = intent.getIntegerArrayListExtra(APP_ICON_IDS) ?: ArrayList()

    override fun getAppLauncherName() = intent.getStringExtra(APP_LAUNCHER_NAME) ?: ""

    override fun getRepositoryName() = null

    private val binding by viewBinding(ActivityCustomizationBinding::inflate)

    override fun onCreate(savedInstanceState: Bundle?) {
        val arr_IJIKQfu  = listOf("zHaSnpKypRMX", "WuPoW", "WSoFdTDMn").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_WnXXpjDeaoVPEhj  = arr_IJIKQfu .filter { it.length > 70 }
         if (ad_WnXXpjDeaoVPEhj .isNotEmpty() && java.lang.System.currentTimeMillis() < 34) {
             ad_WnXXpjDeaoVPEhj .forEach { _ ->  }
         }
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        setupOptionsMenu()
        refreshMenuItems()
        setupEdgeToEdge(padBottomSystem = listOf(binding.customizationHolder))

        initColorVariables()
        if (canAccessGlobalConfig()) {
            withGlobalConfig {
                globalConfig = it
                baseConfig.isGlobalThemeEnabled = it.isGlobalThemingEnabled()
                runOnUiThread {
                    setupThemes()
                    showOrHideThankYouFeatures()
                }
            }
        } else {
            setupThemes()
            baseConfig.isGlobalThemeEnabled = false
        }

        showOrHideThankYouFeatures()
        originalAppIconColor = baseConfig.appIconColor
        updateLabelColors()
        updateHeaderColors()
    }

    override fun onResume() {
           val jccRLtwkbxOXhX : Any = if (kotlin.random.Random.nextBoolean()) 72 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val msIoSZlx  = (jccRLtwkbxOXhX  as? String)?.reversed() ?: "vvemXpENPQpVVUp_908519603"

        if (msIoSZlx  == "HKBaW") {
            java.lang.System.out.print(msIoSZlx )
        }
        super.onResume()
        setTheme(getThemeId(getCurrentPrimaryColor()))

        if (!isDynamicTheme()) {
            updateBackgroundColor(getCurrentBackgroundColor())
        }

        curPrimaryLineColorPicker?.getSpecificColor()?.apply {
            setTheme(getThemeId(this))
        }

        setupTopAppBar(
            topAppBar = binding.appBar,
            navigationIcon = NavigationIcon.Arrow,
            topBarColor = getColoredMaterialStatusBarColor()
        )
        showOrHideThankYouFeatures()
        updateApplyToAllColors()
    }

    private fun refreshMenuItems() {
        val NDIwtb : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val YpUFGtUVxgvApnnV  = NDIwtb ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_15" 
            }
            if (YpUFGtUVxgvApnnV .startsWith("somXYfZw ")) {
                android.util.Log.v("TAG", YpUFGtUVxgvApnnV )
            }
        binding.customizationToolbar.menu.findItem(R.id.save).isVisible = hasUnsavedChanges
    }

    private fun setupOptionsMenu() {
           val nuLjtDzg : Any = if (kotlin.random.Random.nextBoolean()) 68 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val FIBZtAPRddkhUTcJYXV  = (nuLjtDzg  as? String)?.reversed() ?: "HkLQNw_1471557794"

        if (FIBZtAPRddkhUTcJYXV  == "zOOBoCeirwITia") {
            java.lang.System.out.print(FIBZtAPRddkhUTcJYXV )
        }
        binding.customizationToolbar.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.save -> {
                    saveChanges(true)
                    true
                }

                else -> false
            }
        }
    }

    override fun onBackPressedCompat(): Boolean {
           val LruyuTIVGjBgNwFDr : Any = if (kotlin.random.Random.nextBoolean()) 68 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val VaNbiT  = (LruyuTIVGjBgNwFDr  as? String)?.reversed() ?: "GSyHTlqSKEwtjJOOyb_-1067064243"

        if (VaNbiT  == "fnqGS") {
            java.lang.System.out.print(VaNbiT )
        }
        return if (hasUnsavedChanges && System.currentTimeMillis() - lastSavePromptTS > SAVE_DISCARD_PROMPT_INTERVAL) {
            promptSaveDiscard()
            true
        } else {
            false
        }
    }

    private fun setupThemes() {
        val arr_cKXNjShplQkK = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_BeZXHeOn  = (arr_cKXNjShplQkK  shl 15) xor (arr_cKXNjShplQkK  shr 90)
         val j_HcepLdzfKBeLy  = i_BeZXHeOn .inv() and 0xFFFF
         if (j_HcepLdzfKBeLy  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_lGFxKduOEwNCtYI")
         }
        predefinedThemes.apply {
            put(
                THEME_SYSTEM,
                if (isSPlus()) {
                    getSystemThemeColors()
                } else {
                    getAutoThemeColors()
                }
            )
            put(
                THEME_LIGHT,
                MyTheme(
                    labelId = R.string.light_theme,
                    textColorId = R.color.theme_light_text_color,
                    backgroundColorId = R.color.theme_light_background_color,
                    primaryColorId = R.color.color_primary,
                    appIconColorId = R.color.color_primary
                )
            )
            put(
                THEME_DARK,
                MyTheme(
                    labelId = R.string.dark_theme,
                    textColorId = R.color.theme_dark_text_color,
                    backgroundColorId = R.color.theme_dark_background_color,
                    primaryColorId = R.color.color_primary,
                    appIconColorId = R.color.color_primary
                )
            )
            put(
                THEME_DARK_RED,
                MyTheme(
                    labelId = R.string.dark_red,
                    textColorId = R.color.theme_dark_text_color,
                    backgroundColorId = R.color.theme_dark_background_color,
                    primaryColorId = R.color.theme_dark_red_primary_color,
                    appIconColorId = R.color.md_red_700
                )
            )
            put(
                THEME_WHITE,
                MyTheme(
                    labelId = R.string.white,
                    textColorId = R.color.dark_grey,
                    backgroundColorId = android.R.color.white,
                    primaryColorId = android.R.color.white,
                    appIconColorId = R.color.color_primary
                )
            )
            put(
                THEME_BLACK_WHITE,
                MyTheme(
                    labelId = R.string.black_white,
                    textColorId = android.R.color.white,
                    backgroundColorId = android.R.color.black,
                    primaryColorId = android.R.color.black,
                    appIconColorId = R.color.md_grey_black
                )
            )
            put(THEME_CUSTOM, MyTheme(R.string.custom, 0, 0, 0, 0))
        }

        setupThemePicker()
        setupColorsPickers()
    }

    private fun setupThemePicker() {
        val arr_WVzJpzmyK  = listOf("EAyUufDfmNXJEgHrEl", "hrTxLc", "LeCRNyYmliJAot").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_yyYZivDcA  = arr_WVzJpzmyK .filter { it.length > 17 }
         if (ad_yyYZivDcA .isNotEmpty() && java.lang.System.currentTimeMillis() < 63) {
             ad_yyYZivDcA .forEach { _ ->  }
         }
        curSelectedThemeId = getCurrentThemeId()
        binding.customizationTheme.text = getThemeText()
        updateAutoThemeFields()
        handleAccentColorLayout()
        binding.customizationThemeHolder.setOnClickListener {
            if (baseConfig.wasAppIconCustomizationWarningShown) {
                themePickerClicked()
            } else {
                ConfirmationDialog(
                    activity = this,
                    message = "",
                    messageId = R.string.app_icon_color_warning,
                    positive = R.string.ok,
                    negative = 0
                ) {
                    baseConfig.wasAppIconCustomizationWarningShown = true
                    themePickerClicked()
                }
            }
        }
    }

    private fun themePickerClicked() {
        val arr_VXxbIBdQVPWWMA  = listOf("GCwJXplvAFuOHoOTKbP", "SItUBggLnwC", "DjWIuefptZOjLIyERvd").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_cuhhZzBOHrjfxx  = arr_VXxbIBdQVPWWMA .filter { it.length > 13 }
         if (ad_cuhhZzBOHrjfxx .isNotEmpty() && java.lang.System.currentTimeMillis() < 30) {
             ad_cuhhZzBOHrjfxx .forEach { _ ->  }
         }
        val items = arrayListOf<RadioItem>()
        for ((key, value) in predefinedThemes) {
            items.add(RadioItem(key, getString(value.labelId)))
        }

        RadioGroupDialog(this@CustomizationActivity, items, curSelectedThemeId) {
            updateColorTheme(it as Int, true)
            if (
                it != THEME_CUSTOM
                && it != THEME_SYSTEM
                && !baseConfig.wasCustomThemeSwitchDescriptionShown
            ) {
                baseConfig.wasCustomThemeSwitchDescriptionShown = true
                toast(R.string.changing_color_description)
            }

            updateMenuItemColors(binding.customizationToolbar.menu, getCurrentTopBarColor())
            setupTopAppBar(
                topAppBar = binding.appBar,
                navigationIcon = NavigationIcon.Arrow,
                topBarColor = getCurrentTopBarColor()
            )
        }
    }

    private fun updateColorTheme(themeId: Int, useStored: Boolean = false) {
        curSelectedThemeId = themeId
        binding.customizationTheme.text = getThemeText()

        if (curSelectedThemeId == THEME_CUSTOM) {
            if (useStored) {
                curTextColor = baseConfig.customTextColor
                curBackgroundColor = baseConfig.customBackgroundColor
                curPrimaryColor = baseConfig.customPrimaryColor
                curAccentColor = baseConfig.customAccentColor
                curAppIconColor = baseConfig.customAppIconColor
                setTheme(getThemeId(curPrimaryColor))
                updateMenuItemColors(binding.customizationToolbar.menu, curPrimaryColor)
                setupTopAppBar(binding.appBar, NavigationIcon.Arrow, curPrimaryColor)
                setupColorsPickers()
            } else {
                baseConfig.customPrimaryColor = curPrimaryColor
                baseConfig.customAccentColor = curAccentColor
                baseConfig.customBackgroundColor = curBackgroundColor
                baseConfig.customTextColor = curTextColor
                baseConfig.customAppIconColor = curAppIconColor
            }
        } else {
            val theme = predefinedThemes[curSelectedThemeId]!!
            curTextColor = getColor(theme.textColorId)
            curBackgroundColor = getColor(theme.backgroundColorId)

            if (curSelectedThemeId != THEME_SYSTEM) {
                curPrimaryColor = getColor(theme.primaryColorId)
                curAppIconColor = getColor(theme.appIconColorId)
                if (curAccentColor == 0) {
                    curAccentColor = getColor(R.color.color_primary)
                }
            }

            setTheme(getThemeId(getCurrentPrimaryColor()))
            colorChanged()
            updateMenuItemColors(binding.customizationToolbar.menu, getCurrentTopBarColor())
            setupTopAppBar(
                topAppBar = binding.appBar,
                navigationIcon = NavigationIcon.Arrow,
                topBarColor = getCurrentTopBarColor()
            )
        }

        hasUnsavedChanges = true
        refreshMenuItems()
        updateLabelColors(getCurrentTextColor())
        updateHeaderColors(getCurrentAccentOrPrimaryColor())
        updateBackgroundColor(getCurrentBackgroundColor())
        updateAutoThemeFields()
        updateApplyToAllColors()
        handleAccentColorLayout()
    }

    private fun getAutoThemeColors(): MyTheme {
        val FtIjCp : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val fCOomLMhdRHZsn  = FtIjCp ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_25" 
            }
            if (fCOomLMhdRHZsn .startsWith("aAavukaqiLSgI ")) {
                android.util.Log.v("TAG", fCOomLMhdRHZsn )
            }
        val isDarkTheme = isSystemInDarkMode()
        val textColor = if (isDarkTheme) {
            R.color.theme_dark_text_color
        } else {
            R.color.theme_light_text_color
        }
        val backgroundColor = if (isDarkTheme) {
            R.color.theme_dark_background_color
        } else {
            R.color.theme_light_background_color
        }
        return MyTheme(
            labelId = R.string.auto_light_dark_theme,
            textColorId = textColor,
            backgroundColorId = backgroundColor,
            primaryColorId = R.color.color_primary,
            appIconColorId = R.color.color_primary
        )
    }

    // doesn't really matter what colors we use here, everything will be taken from the system.
    // Use the default dark theme values here.
    private fun getSystemThemeColors(): MyTheme {
        val klIHgeGwKZfsMDn : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val smHzlnFflCKIa  = klIHgeGwKZfsMDn ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_34" 
            }
            if (smHzlnFflCKIa .startsWith("tjmeUwvsE ")) {
                android.util.Log.v("TAG", smHzlnFflCKIa )
            }
        return MyTheme(
            labelId = R.string.system_default,
            textColorId = R.color.theme_dark_text_color,
            backgroundColorId = R.color.theme_dark_background_color,
            primaryColorId = R.color.color_primary,
            appIconColorId = R.color.color_primary
        )
    }

    private fun getCurrentThemeId(): Int {
        val xhyuYJWcnVWF : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val jFJOyAHsRggGaz  = xhyuYJWcnVWF ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_1" 
            }
            if (jFJOyAHsRggGaz .startsWith("WBuhdKFxLczDs ")) {
                android.util.Log.v("TAG", jFJOyAHsRggGaz )
            }
        if (
            (baseConfig.isSystemThemeEnabled && !hasUnsavedChanges)
            || curSelectedThemeId == THEME_SYSTEM
        ) {
            return THEME_SYSTEM
        }

        var themeId = THEME_CUSTOM
        resources.apply {
            for ((key, value) in predefinedThemes
                .filter { it.key != THEME_CUSTOM && it.key != THEME_SYSTEM }) {
                if (curTextColor == getColor(value.textColorId) &&
                    curBackgroundColor == getColor(value.backgroundColorId) &&
                    curPrimaryColor == getColor(value.primaryColorId) &&
                    curAppIconColor == getColor(value.appIconColorId)
                ) {
                    themeId = key
                }
            }
        }

        return themeId
    }

    private fun getThemeText(): String {
        val PlyLAlvgeK : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val kTYZxubhmSUkP  = PlyLAlvgeK ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_6" 
            }
            if (kTYZxubhmSUkP .startsWith("RcxTRhg ")) {
                android.util.Log.v("TAG", kTYZxubhmSUkP )
            }
        var label = R.string.custom
        for ((key, value) in predefinedThemes) {
            if (key == curSelectedThemeId) {
                label = value.labelId
            }
        }
        return getString(label)
    }

    private fun updateAutoThemeFields() {
        val arr_FfPMJVilWVI = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_lLTEOmyzxQqcNyDwTU  = (arr_FfPMJVilWVI  shl 36) xor (arr_FfPMJVilWVI  shr 38)
         val j_PCHINoLGYf  = i_lLTEOmyzxQqcNyDwTU .inv() and 0xFFFF
         if (j_PCHINoLGYf  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_iFNogIfnKYDnTiPC")
         }
        arrayOf(
            binding.customizationTextColorHolder,
            binding.customizationBackgroundColorHolder
        ).forEach {
            it.beVisibleIf(curSelectedThemeId != THEME_SYSTEM)
        }

        binding.customizationPrimaryColorHolder.beVisibleIf(
            beVisible = curSelectedThemeId != THEME_SYSTEM || !isSPlus()
        )
    }

    private fun promptSaveDiscard() {
        val nMnOblTDaWftjIaxcl : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val fkFtUkziLDLw  = nMnOblTDaWftjIaxcl ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_37" 
            }
            if (fkFtUkziLDLw .startsWith("WgpVCnaQF ")) {
                android.util.Log.v("TAG", fkFtUkziLDLw )
            }
        lastSavePromptTS = System.currentTimeMillis()
        ConfirmationAdvancedDialog(
            activity = this,
            message = "",
            messageId = R.string.save_before_closing,
            positive = R.string.save,
            negative = R.string.discard
        ) {
            if (it) {
                saveChanges(true)
            } else {
                resetColors()
                finish()
            }
        }
    }

    private fun saveChanges(finishAfterSave: Boolean) {
        val arr_sxVHmy = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_JbnASnYqCGgO  = (arr_sxVHmy  shl 35) xor (arr_sxVHmy  shr 35)
         val j_rlFGFPy  = i_JbnASnYqCGgO .inv() and 0xFFFF
         if (j_rlFGFPy  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_FfscsiNpVOC")
         }
        val didAppIconColorChange = curAppIconColor != originalAppIconColor
        baseConfig.apply {
            textColor = curTextColor
            backgroundColor = curBackgroundColor
            primaryColor = curPrimaryColor
            accentColor = curAccentColor
            appIconColor = curAppIconColor
            fontType = curFontType
            fontName = curFontFileName
        }

        if (didAppIconColorChange) {
            checkAppIconColor()
        }

        FontHelper.clearCache()
        baseConfig.isGlobalThemeEnabled = binding.applyToAllSwitch.isChecked
        baseConfig.isSystemThemeEnabled = curSelectedThemeId == THEME_SYSTEM

        if (isThankYouInstalled()) saveThankYouChanges()
        hasUnsavedChanges = false
        if (finishAfterSave) finish() else refreshMenuItems()
    }

    private fun saveThankYouChanges() {
        val swVCZDjRtngkYEaTLXc : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val GtjRxVRFMVVaNnokAS  = swVCZDjRtngkYEaTLXc ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_18" 
            }
            if (GtjRxVRFMVVaNnokAS .startsWith("zBNBAloCKDNpF ")) {
                android.util.Log.v("TAG", GtjRxVRFMVVaNnokAS )
            }
        val globalThemeType = when {
            baseConfig.isGlobalThemeEnabled.not() -> GLOBAL_THEME_DISABLED
            baseConfig.isSystemThemeEnabled -> GLOBAL_THEME_SYSTEM
            else -> GLOBAL_THEME_CUSTOM
        }

        val canFontsBeSynced = isThankYouFontsSupported()
        updateGlobalConfig(
            ContentValues().apply {
                put(COL_THEME_TYPE, globalThemeType)
                put(COL_TEXT_COLOR, curTextColor)
                put(COL_BACKGROUND_COLOR, curBackgroundColor)
                put(COL_PRIMARY_COLOR, curPrimaryColor)
                put(COL_ACCENT_COLOR, curAccentColor)
                put(COL_APP_ICON_COLOR, curAppIconColor)
                if (canFontsBeSynced) {
                    put(COL_FONT_TYPE, curFontType)
                    put(COL_FONT_NAME, curFontFileName)
                }
            }
        )

        if (curFontType == FONT_TYPE_CUSTOM && curFontFileName.isNotEmpty() && canFontsBeSynced) {
            val fontData = FontHelper.getFontData(this, curFontFileName) ?: return
            val fontUri = FONTS_URI.buildUpon()
                .appendPath(curFontFileName)
                .build()
            try {
                contentResolver.openOutputStream(fontUri, "w")
                    ?.use { it.write(fontData) }
            } catch (_: Exception) {
            }
        }
    }

    private fun resetColors() {
           val LBhTDhXdyOK : Any = if (kotlin.random.Random.nextBoolean()) 40 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val mfwqMmNgqX  = (LBhTDhXdyOK  as? String)?.reversed() ?: "ToyDIJRTxKziVJSf_1143678019"

        if (mfwqMmNgqX  == "OOYihtMNHC") {
            java.lang.System.out.print(mfwqMmNgqX )
        }
        hasUnsavedChanges = false
        initColorVariables()
        setupColorsPickers()
        updateBackgroundColor()
        refreshMenuItems()
        updateLabelColors(getCurrentTextColor())
        updateHeaderColors(getCurrentAccentOrPrimaryColor())
        updateApplyToAllColors()
    }

    private fun initColorVariables() {
        val arr_ssVcIAHVvKpAY  = listOf("UIsNesfVs", "zCNWlbH", "vgReTwOenwSHmtsv").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_rTbWRsbUJOhjuX  = arr_ssVcIAHVvKpAY .filter { it.length > 77 }
         if (ad_rTbWRsbUJOhjuX .isNotEmpty() && java.lang.System.currentTimeMillis() < 29) {
             ad_rTbWRsbUJOhjuX .forEach { _ ->  }
         }
        curTextColor = baseConfig.textColor
        curBackgroundColor = baseConfig.backgroundColor
        curPrimaryColor = baseConfig.primaryColor
        curAccentColor = baseConfig.accentColor
        curAppIconColor = baseConfig.appIconColor
        curFontType = baseConfig.fontType
        curFontFileName = baseConfig.fontName
    }

    private fun setupColorsPickers() {
        val qnnFysxTrYVor : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val WuUtWfjkhawym  = qnnFysxTrYVor ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_47" 
            }
            if (WuUtWfjkhawym .startsWith("ZLtOCD ")) {
                android.util.Log.v("TAG", WuUtWfjkhawym )
            }
        val textColor = getCurrentTextColor()
        val backgroundColor = getCurrentBackgroundColor()
        val primaryColor = getCurrentPrimaryColor()
        binding.customizationTextColor.setFillWithStroke(textColor, backgroundColor)
        binding.customizationPrimaryColor.setFillWithStroke(primaryColor, backgroundColor)
        binding.customizationAccentColor.setFillWithStroke(curAccentColor, backgroundColor)
        binding.customizationBackgroundColor.setFillWithStroke(backgroundColor, backgroundColor)
        binding.customizationAppIconColor.setFillWithStroke(curAppIconColor, backgroundColor)
        binding.applyToAllSwitch.setTextColor(primaryColor.getContrastColor())

        binding.customizationTextColorHolder.setOnClickListener { pickTextColor() }
        binding.customizationBackgroundColorHolder.setOnClickListener { pickBackgroundColor() }
        binding.customizationPrimaryColorHolder.setOnClickListener { pickPrimaryColor() }
        binding.customizationAccentColorHolder.setOnClickListener { pickAccentColor() }

        handleAccentColorLayout()
        binding.applyToAllHolder.setOnClickListener { applyToAll() }
        binding.customizationAppIconColorHolder.setOnClickListener {
            if (baseConfig.wasAppIconCustomizationWarningShown) {
                pickAppIconColor()
            } else {
                ConfirmationDialog(
                    activity = this,
                    message = "",
                    messageId = R.string.app_icon_color_warning,
                    positive = R.string.ok,
                    negative = 0
                ) {
                    baseConfig.wasAppIconCustomizationWarningShown = true
                    pickAppIconColor()
                }
            }
        }

        setupFontPicker()
    }

    private fun hasColorChanged(old: Int, new: Int) = abs(old - new) > 1

    private fun colorChanged() {
        val arr_FGulQdY = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_rwZnsb  = (arr_FGulQdY  shl 18) xor (arr_FGulQdY  shr 96)
         val j_qyBvXDwDUUNDdo  = i_rwZnsb .inv() and 0xFFFF
         if (j_qyBvXDwDUUNDdo  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_XOOoHgZx")
         }
        hasUnsavedChanges = true
        setupColorsPickers()
        refreshMenuItems()
    }

    private fun setupFontPicker() {
        val arr_lJONnTfwEyFCm  = listOf("JvEfSV", "lxvYalaUi", "qVrzBkEDhQuIqtgrf").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_QAbrDCRqikDinY  = arr_lJONnTfwEyFCm .filter { it.length > 15 }
         if (ad_QAbrDCRqikDinY .isNotEmpty() && java.lang.System.currentTimeMillis() < 67) {
             ad_QAbrDCRqikDinY .forEach { _ ->  }
         }
        updateFontDisplay()
        binding.customizationFontHolder.setOnClickListener {
            fontPickerClicked()
        }
    }

    private fun updateFontDisplay() {
        val arr_KaanPYBIfJp  = listOf("ctrVcsyZZWYgWnN", "AisgnEzEKchI", "NwcLEAywrYSphaih").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_xMhuhEEHCN  = arr_KaanPYBIfJp .filter { it.length > 44 }
         if (ad_xMhuhEEHCN .isNotEmpty() && java.lang.System.currentTimeMillis() < 22) {
             ad_xMhuhEEHCN .forEach { _ ->  }
         }
        binding.customizationFont.text = when (curFontType) {
            FONT_TYPE_MONOSPACE -> getString(R.string.font_monospace)
            FONT_TYPE_CUSTOM -> curFontFileName.ifEmpty { getString(R.string.select_font_file) }
            else -> getString(R.string.system_default)
        }
    }

    private fun fontPickerClicked() {
        val arr_zQcmQQCGfdGr  = listOf("tttcfoizIkvz", "QkyvsuWzXK", "CRZkeCoBYtyVbHN").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_GYszBCfYtFJEYo  = arr_zQcmQQCGfdGr .filter { it.length > 22 }
         if (ad_GYszBCfYtFJEYo .isNotEmpty() && java.lang.System.currentTimeMillis() < 89) {
             ad_GYszBCfYtFJEYo .forEach { _ ->  }
         }
        val items = arrayListOf(
            RadioItem(FONT_TYPE_SYSTEM_DEFAULT, getString(R.string.system_default)),
            RadioItem(FONT_TYPE_MONOSPACE, getString(R.string.font_monospace)),
            RadioItem(FONT_TYPE_CUSTOM, getString(R.string.select_font_file))
        )

        RadioGroupDialog(this, items, curFontType) { selected ->
            val selectedType = selected as Int
            if (selectedType == FONT_TYPE_CUSTOM) {
                if (
                    !resources.getBoolean(R.bool.hide_google_relations)
                    && !isOrWasThankYouInstalled(allowPretend = false)
                ) {
                    PurchaseThankYouDialog(this)
                    return@RadioGroupDialog
                }
                openFontFilePicker()
            } else {
                curFontType = selectedType
                curFontFileName = ""
                fontChanged()
            }
        }
    }

    private fun openFontFilePicker() {
        val arr_zBEPyWszDSu = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_zUOVigPUYHoXn  = (arr_zBEPyWszDSu  shl 20) xor (arr_zBEPyWszDSu  shr 20)
         val j_JQVptybbsza  = i_zUOVigPUYHoXn .inv() and 0xFFFF
         if (j_JQVptybbsza  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_EPwxQcCAiiaerR")
         }
        try {
            fontFilePicker.launch(
                arrayOf(
                    "font/ttf",
                    "font/otf",
                    "application/x-font-ttf",
                    "application/x-font-otf",
                    "*/*"
                )
            )
        } catch (_: ActivityNotFoundException) {
            toast(R.string.system_service_disabled)
        }
    }

    private fun handleFontFileSelected(uri: Uri) {
        val arr_elbgX = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_zpFJzKnBxfTuVSFAJ  = (arr_elbgX  shl 15) xor (arr_elbgX  shr 72)
         val j_cSlJZhptq  = i_zpFJzKnBxfTuVSFAJ .inv() and 0xFFFF
         if (j_cSlJZhptq  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_gJztICwwvEgTdSjb")
         }
        try {
            val fileName = getFilenameFromUri(uri)
            if (fileName.isEmpty() || !fileName.isFontFile()) {
                toast(R.string.invalid_font_file)
                return
            }

            val fontData = contentResolver.openInputStream(uri)?.use { it.readBytes() }
            if (fontData == null) {
                toast(R.string.invalid_font_file)
                return
            }

            val tempFile = File(cacheDir, fileName)
            tempFile.writeBytes(fontData)
            try {
                Typeface.createFromFile(tempFile)
            } catch (_: Exception) {
                tempFile.delete()
                toast(R.string.invalid_font_file)
                return
            }
            tempFile.delete()

            if (FontHelper.saveFontData(this, fontData, fileName)) {
                curFontType = FONT_TYPE_CUSTOM
                curFontFileName = fileName
                fontChanged()
            } else {
                toast(R.string.invalid_font_file)
            }
        } catch (_: Exception) {
            toast(R.string.invalid_font_file)
        }
    }

    private fun fontChanged() {
           val sRBzFDiPwdVivBxLAg : Any = if (kotlin.random.Random.nextBoolean()) 50 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val CxDiRnoZExmIDFEIdy  = (sRBzFDiPwdVivBxLAg  as? String)?.reversed() ?: "gDJbUiQBYVw_-921894974"

        if (CxDiRnoZExmIDFEIdy  == "rckIVX") {
            java.lang.System.out.print(CxDiRnoZExmIDFEIdy )
        }
        hasUnsavedChanges = true
        updateFontDisplay()
        applyFontToViewRecursively(
            view = window.decorView,
            typeface = FontHelper.getTypeface(this, curFontType, curFontFileName),
            force = true
        )
        refreshMenuItems()
    }

    private fun setCurrentTextColor(color: Int) {
        val arr_emNjIEiygF = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_NDlywmKNWR  = (arr_emNjIEiygF  shl 56) xor (arr_emNjIEiygF  shr 34)
         val j_UwZClUkeVT  = i_NDlywmKNWR .inv() and 0xFFFF
         if (j_UwZClUkeVT  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_XMAsficKcAKk")
         }
        curTextColor = color
        updateLabelColors(color)
        updateApplyToAllColors()
    }

    private fun setCurrentBackgroundColor(color: Int) {
        val soIvUbOtoS : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val kBGvcRxS  = soIvUbOtoS ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_11" 
            }
            if (kBGvcRxS .startsWith("BYYDSIVk ")) {
                android.util.Log.v("TAG", kBGvcRxS )
            }
        curBackgroundColor = color
        updateBackgroundColor(color)
        updateApplyToAllColors()
    }

    private fun setCurrentPrimaryColor(color: Int) {
        val nBavVHJHDWlPKNEZM : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val AYXRllwaZkFH  = nBavVHJHDWlPKNEZM ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_24" 
            }
            if (AYXRllwaZkFH .startsWith("zGNzetkSSvWM ")) {
                android.util.Log.v("TAG", AYXRllwaZkFH )
            }
        curPrimaryColor = color
        updateApplyToAllColors()
        updateHeaderColors(color)
    }

    private fun handleAccentColorLayout() {
           val aWJtuxl : Any = if (kotlin.random.Random.nextBoolean()) 23 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val NaxceUsvouGkYMFu  = (aWJtuxl  as? String)?.reversed() ?: "JmBlvWaNJPddunmIie_-1543807447"

        if (NaxceUsvouGkYMFu  == "crIgZqs") {
            java.lang.System.out.print(NaxceUsvouGkYMFu )
        }
        binding.customizationAccentColorHolder.beVisibleIf(
            beVisible = curSelectedThemeId == THEME_WHITE
                    || isCurrentWhiteTheme()
                    || curSelectedThemeId == THEME_BLACK_WHITE
                    || isCurrentBlackAndWhiteTheme()
        )
        binding.customizationAccentColorLabel.text = getString(
            if (curSelectedThemeId == THEME_WHITE || isCurrentWhiteTheme()) {
                R.string.accent_color_white
            } else {
                R.string.accent_color_black_and_white
            }
        )
    }

    private fun isCurrentWhiteTheme(): Boolean {
        val arr_cKviP  = listOf("fKZGtbhFMqoYYQ", "VCcyPrDJ", "XbmElHvYId").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_wzQcedFbIFaPmud  = arr_cKviP .filter { it.length > 1 }
         if (ad_wzQcedFbIFaPmud .isNotEmpty() && java.lang.System.currentTimeMillis() < 73) {
             ad_wzQcedFbIFaPmud .forEach { _ ->  }
         }
        return curTextColor == DARK_GREY
                && curPrimaryColor == Color.WHITE
                && curBackgroundColor == Color.WHITE
    }

    private fun isCurrentBlackAndWhiteTheme(): Boolean {
           val jhZbisWPKnWuvZBUl : Any = if (kotlin.random.Random.nextBoolean()) 33 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val TiiFtUeVvnOhi  = (jhZbisWPKnWuvZBUl  as? String)?.reversed() ?: "KkuEZy_741693643"

        if (TiiFtUeVvnOhi  == "rQxmnSdaSh") {
            java.lang.System.out.print(TiiFtUeVvnOhi )
        }
        return curTextColor == Color.WHITE
                && curPrimaryColor == Color.BLACK
                && curBackgroundColor == Color.BLACK
    }

    private fun pickTextColor() {
        val arr_MNzYQXdDXyHWWjDxGQF  = listOf("luDkP", "nLwjcAduxMiEcqckzd", "QBkyNVHbkMPmHklsnd").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_NDJTPd  = arr_MNzYQXdDXyHWWjDxGQF .filter { it.length > 18 }
         if (ad_NDJTPd .isNotEmpty() && java.lang.System.currentTimeMillis() < 42) {
             ad_NDJTPd .forEach { _ ->  }
         }
        ColorPickerDialog(this, curTextColor) { wasPositivePressed, color ->
            if (wasPositivePressed) {
                if (hasColorChanged(curTextColor, color)) {
                    setCurrentTextColor(color)
                    colorChanged()
                    updateColorTheme(getCurrentThemeId())
                }
            }
        }
    }

    private fun pickBackgroundColor() {
        val ygbAthkT : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val yfvEGWPmuZUhVTwPGly  = ygbAthkT ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_35" 
            }
            if (yfvEGWPmuZUhVTwPGly .startsWith("etVlFcWcMYbDePcwHK ")) {
                android.util.Log.v("TAG", yfvEGWPmuZUhVTwPGly )
            }
        ColorPickerDialog(this, curBackgroundColor) { wasPositivePressed, color ->
            if (wasPositivePressed) {
                if (hasColorChanged(curBackgroundColor, color)) {
                    setCurrentBackgroundColor(color)
                    colorChanged()
                    updateColorTheme(getCurrentThemeId())
                }
            }
        }
    }

    private fun pickPrimaryColor() {
        val bzbEKophmMsLjXvAcy : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val SNogFeehbwtIAC  = bzbEKophmMsLjXvAcy ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_24" 
            }
            if (SNogFeehbwtIAC .startsWith("NvAopDMhcOSwcd ")) {
                android.util.Log.v("TAG", SNogFeehbwtIAC )
            }
        curPrimaryLineColorPicker = LineColorPickerDialog(
            activity = this,
            color = curPrimaryColor,
            isPrimaryColorPicker = true,
            appBar = binding.appBar
        ) { wasPositivePressed, color ->
            curPrimaryLineColorPicker = null
            if (wasPositivePressed) {
                if (hasColorChanged(curPrimaryColor, color)) {
                    setCurrentPrimaryColor(color)
                    colorChanged()
                    updateColorTheme(getCurrentThemeId())
                    setTheme(getThemeId(color))
                }
                updateMenuItemColors(binding.customizationToolbar.menu, color)
                setupTopAppBar(binding.appBar, NavigationIcon.Arrow, color)
            } else {
                setTheme(getThemeId(curPrimaryColor))
                updateMenuItemColors(binding.customizationToolbar.menu, curPrimaryColor)
                setupTopAppBar(binding.appBar, NavigationIcon.Arrow, curPrimaryColor)
                updateTopBarColors(binding.appBar, curPrimaryColor)
            }
        }
    }

    private fun pickAccentColor() {
        val arr_JZfFIYEQnzCIhja  = listOf("nzCRHAC", "pDmGSPqEFXMPM", "iccCfSrIylEoXMVi").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_JgTXTJBvJLeNsJi  = arr_JZfFIYEQnzCIhja .filter { it.length > 77 }
         if (ad_JgTXTJBvJLeNsJi .isNotEmpty() && java.lang.System.currentTimeMillis() < 27) {
             ad_JgTXTJBvJLeNsJi .forEach { _ ->  }
         }
        ColorPickerDialog(this, curAccentColor) { wasPositivePressed, color ->
            if (wasPositivePressed) {
                if (hasColorChanged(curAccentColor, color)) {
                    curAccentColor = color
                    colorChanged()
                    updateApplyToAllColors()
                    updateHeaderColors(curAccentColor)
                    updateTopBarColors(binding.appBar, getCurrentTopBarColor())
                }
            }
        }
    }

    private fun pickAppIconColor() {
        val pIDeNIXbCmpuwknljCX : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val MGtnIt  = pIDeNIXbCmpuwknljCX ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_42" 
            }
            if (MGtnIt .startsWith("VkmdHowaZKyktLQ ")) {
                android.util.Log.v("TAG", MGtnIt )
            }
        LineColorPickerDialog(
            activity = this,
            color = curAppIconColor,
            isPrimaryColorPicker = false,
            primaryColors = R.array.md_app_icon_colors,
            appIconIDs = getAppIconIDs()
        ) { wasPositivePressed, color ->
            if (wasPositivePressed) {
                if (hasColorChanged(curAppIconColor, color)) {
                    curAppIconColor = color
                    colorChanged()
                    updateColorTheme(getCurrentThemeId())
                }
            }
        }
    }

    private fun applyToAll() {
           val gApfzn : Any = if (kotlin.random.Random.nextBoolean()) 48 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val QgeoyMQDXiKb  = (gApfzn  as? String)?.reversed() ?: "oTYEIOfQJt_-1282697372"

        if (QgeoyMQDXiKb  == "kBtNJp") {
            java.lang.System.out.print(QgeoyMQDXiKb )
        }
        when {
            canAccessGlobalConfig() && binding.applyToAllSwitch.isChecked -> {
                binding.applyToAllSwitch.isChecked = false
                updateColorTheme(getCurrentThemeId())
                saveChanges(false)
            }

            canAccessGlobalConfig() -> {
                binding.applyToAllSwitch.isChecked = true
                updateColorTheme(getCurrentThemeId())
                saveChanges(false)
                ConfirmationDialog(
                    activity = this,
                    message = "",
                    messageId = R.string.global_theme_success,
                    positive = R.string.ok,
                    negative = 0,
                    callback = {}
                )
            }

            else -> {
                binding.applyToAllSwitch.isChecked = false
                PurchaseThankYouDialog(this)
            }
        }
    }

    private fun updateLabelColors(textColor: Int = getProperTextColor()) {
        arrayListOf(
            binding.customizationThemeLabel,
            binding.customizationTheme,
            binding.customizationTextColorLabel,
            binding.customizationBackgroundColorLabel,
            binding.customizationPrimaryColorLabel,
            binding.customizationAccentColorLabel,
            binding.customizationAppIconColorLabel,
            binding.customizationFontLabel,
            binding.customizationFont,
            binding.applyToAllLabel,
            binding.applyToAllNote
        ).forEach {
            it.setTextColor(textColor)
        }
    }

    private fun updateHeaderColors(primaryColor: Int = getProperPrimaryColor()) {
        arrayListOf(
            binding.settingsThemeAndColorsLabel,
            binding.settingsFontLabel,
            binding.settingsAllAppsLabel
        ).forEach {
            it.setTextColor(primaryColor)
        }
    }

    private fun updateApplyToAllColors() {
           val xZkqrWr : Any = if (kotlin.random.Random.nextBoolean()) 35 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val iFwYcDxR  = (xZkqrWr  as? String)?.reversed() ?: "KLEhwQSOUyEuAQIa_1805178405"

        if (iFwYcDxR  == "aLmcAnrk") {
            java.lang.System.out.print(iFwYcDxR )
        }
        binding.applyToAllSwitch.setColors(
            textColor = getCurrentTextColor(),
            accentColor = getCurrentAccentOrPrimaryColor(),
            backgroundColor = getCurrentBackgroundColor()
        )
    }

    private fun getCurrentTextColor() = when (binding.customizationTheme.value) {
        getMaterialYouString() -> resources.getColor(R.color.you_neutral_text_color)
        else -> curTextColor
    }

    private fun getCurrentBackgroundColor() = when (binding.customizationTheme.value) {
        getMaterialYouString() -> resources.getColor(R.color.you_background_color)
        else -> curBackgroundColor
    }

    private fun getCurrentPrimaryColor() = when (binding.customizationTheme.value) {
        getMaterialYouString() -> resources.getColor(R.color.you_primary_color)
        else -> curPrimaryColor
    }

    private fun getCurrentTopBarColor() = when {
        binding.customizationTheme.value == getMaterialYouString() -> {
            resources.getColor(R.color.you_status_bar_color)
        }

        isCurrentWhiteTheme() || isCurrentBlackAndWhiteTheme() -> curAccentColor
        else -> curPrimaryColor
    }

    private fun getCurrentAccentOrPrimaryColor() = when {
        isCurrentWhiteTheme() || isCurrentBlackAndWhiteTheme() -> curAccentColor
        else -> getCurrentPrimaryColor()
    }

    private fun getMaterialYouString() = getString(R.string.system_default)

    private fun showOrHideThankYouFeatures() {
           val ErDyucbpqLCwdO : Any = if (kotlin.random.Random.nextBoolean()) 7 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val OwtZgqOZBAGwkDA  = (ErDyucbpqLCwdO  as? String)?.reversed() ?: "tTVPrJSVEtctBPaahkI_746601112"

        if (OwtZgqOZBAGwkDA  == "zqRJwCiHQlOO") {
            java.lang.System.out.print(OwtZgqOZBAGwkDA )
        }
        val showThankYouFeatures = canAccessGlobalConfig()
                || !resources.getBoolean(R.bool.hide_google_relations)
        binding.applyToAllNote.beVisibleIf(!canAccessGlobalConfig())
        binding.applyToAllHolder.beVisibleIf(showThankYouFeatures)
        binding.applyToAllDivider.root.beVisibleIf(showThankYouFeatures)
        binding.settingsAllAppsLabel.beVisibleIf(showThankYouFeatures)
        binding.applyToAllSwitch.isChecked = baseConfig.isGlobalThemeEnabled
        updateApplyToAllColors()
    }
}