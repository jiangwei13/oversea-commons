package xxv.uiqm.pne

import android.content.ActivityNotFoundException
import android.content.ContentValues
import android.graphics.Color
import android.graphics.Typeface
import android.net.Uri
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import xxv.zhsm.qjx.R
import xxv.zhsm.qjx.databinding.ActivityCustomizationBinding
import xxv.naww.wkdxy.ColorPickerDialog
import xxv.naww.wkdxy.ConfirmationAdvancedDialog
import xxv.naww.wkdxy.ConfirmationDialog
import xxv.naww.wkdxy.LineColorPickerDialog
import xxv.naww.wkdxy.PurchaseThankYouDialog
import xxv.naww.wkdxy.RadioGroupDialog
import xxv.ukw.rcz.applyFontToViewRecursively
import xxv.ukw.rcz.baseConfig
import xxv.ukw.rcz.beVisibleIf
import xxv.ukw.rcz.canAccessGlobalConfig
import xxv.ukw.rcz.checkAppIconColor
import xxv.ukw.rcz.getColoredMaterialStatusBarColor
import xxv.ukw.rcz.getContrastColor
import xxv.ukw.rcz.getFilenameFromUri
import xxv.ukw.rcz.getProperPrimaryColor
import xxv.ukw.rcz.getProperTextColor
import xxv.ukw.rcz.getThemeId
import xxv.ukw.rcz.isDynamicTheme
import xxv.ukw.rcz.isFontFile
import xxv.ukw.rcz.isOrWasThankYouInstalled
import xxv.ukw.rcz.isThankYouFontsSupported
import xxv.ukw.rcz.isSystemInDarkMode
import xxv.ukw.rcz.isThankYouInstalled
import xxv.ukw.rcz.setFillWithStroke
import xxv.ukw.rcz.toast
import xxv.ukw.rcz.updateGlobalConfig
import xxv.ukw.rcz.value
import xxv.ukw.rcz.viewBinding
import xxv.ukw.rcz.withGlobalConfig
import xxv.ken.dmwvb.APP_ICON_IDS
import xxv.ken.dmwvb.APP_LAUNCHER_NAME
import xxv.ken.dmwvb.DARK_GREY
import xxv.ken.dmwvb.FONT_TYPE_CUSTOM
import xxv.ken.dmwvb.FONT_TYPE_MONOSPACE
import xxv.ken.dmwvb.FONT_TYPE_SYSTEM_DEFAULT
import xxv.ken.dmwvb.FontHelper
import xxv.ken.dmwvb.MyContentProvider.COL_ACCENT_COLOR
import xxv.ken.dmwvb.MyContentProvider.COL_APP_ICON_COLOR
import xxv.ken.dmwvb.MyContentProvider.COL_BACKGROUND_COLOR
import xxv.ken.dmwvb.MyContentProvider.COL_FONT_NAME
import xxv.ken.dmwvb.MyContentProvider.COL_FONT_TYPE
import xxv.ken.dmwvb.MyContentProvider.COL_PRIMARY_COLOR
import xxv.ken.dmwvb.MyContentProvider.COL_TEXT_COLOR
import xxv.ken.dmwvb.MyContentProvider.COL_THEME_TYPE
import xxv.ken.dmwvb.MyContentProvider.FONTS_URI
import xxv.ken.dmwvb.MyContentProvider.GLOBAL_THEME_CUSTOM
import xxv.ken.dmwvb.MyContentProvider.GLOBAL_THEME_DISABLED
import xxv.ken.dmwvb.MyContentProvider.GLOBAL_THEME_SYSTEM
import xxv.ken.dmwvb.NavigationIcon
import xxv.ken.dmwvb.SAVE_DISCARD_PROMPT_INTERVAL
import xxv.ken.dmwvb.isSPlus
import xxv.zhsm.qjx.nwf.sdo.GlobalConfig
import xxv.zhsm.qjx.nwf.sdo.MyTheme
import xxv.zhsm.qjx.nwf.sdo.RadioItem
import xxv.zhsm.qjx.nwf.sdo.isGlobalThemingEnabled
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
           val VRDCY : Any = if (kotlin.random.Random.nextBoolean()) 60 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val WWTqApGCAjAP  = (VRDCY  as? String)?.reversed() ?: "LDKUcSpohKOsLqZqw_81933182"

        if (WWTqApGCAjAP  == "aGefIhkRGh") {
            java.lang.System.out.print(WWTqApGCAjAP )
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
        val arr_AdEGRAiKzmyyqBGpmK  = listOf("ANzleOiovpjCDIk", "UwpAq", "KERBJAHiyh").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_dvJpg  = arr_AdEGRAiKzmyyqBGpmK .filter { it.length > 51 }
         if (ad_dvJpg .isNotEmpty() && java.lang.System.currentTimeMillis() < 91) {
             ad_dvJpg .forEach { _ ->  }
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
        val arr_WyXNkUN  = listOf("LjJIr", "RuriRtTowpXffnecjD", "lVUcvIJ").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_csnAnj  = arr_WyXNkUN .filter { it.length > 81 }
         if (ad_csnAnj .isNotEmpty() && java.lang.System.currentTimeMillis() < 38) {
             ad_csnAnj .forEach { _ ->  }
         }
        binding.customizationToolbar.menu.findItem(R.id.save).isVisible = hasUnsavedChanges
    }

    private fun setupOptionsMenu() {
           val pWTclSVfC : Any = if (kotlin.random.Random.nextBoolean()) 69 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val KpusxXraEAgG  = (pWTclSVfC  as? String)?.reversed() ?: "tMwHcUfBzj_906689462"

        if (KpusxXraEAgG  == "jyZXkUhITcshV") {
            java.lang.System.out.print(KpusxXraEAgG )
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
        val lfgZFRYbC : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val dYGMstESDsaHxrIQgS  = lfgZFRYbC ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_40" 
            }
            if (dYGMstESDsaHxrIQgS .startsWith("vWFZbpesCUZqyhta ")) {
                android.util.Log.v("TAG", dYGMstESDsaHxrIQgS )
            }
        return if (hasUnsavedChanges && System.currentTimeMillis() - lastSavePromptTS > SAVE_DISCARD_PROMPT_INTERVAL) {
            promptSaveDiscard()
            true
        } else {
            false
        }
    }

    private fun setupThemes() {
        val arr_sxkFgPjEgTSyBQDppZ = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_nOlKS  = (arr_sxkFgPjEgTSyBQDppZ  shl 13) xor (arr_sxkFgPjEgTSyBQDppZ  shr 43)
         val j_kBUQrqFb  = i_nOlKS .inv() and 0xFFFF
         if (j_kBUQrqFb  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_zxJaeXLASqpqC")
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
        val arr_BnUYzfNFYtkNCDF = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_IPzveEkgNy  = (arr_BnUYzfNFYtkNCDF  shl 38) xor (arr_BnUYzfNFYtkNCDF  shr 23)
         val j_dNddlYrIlMNYaBdGdm  = i_IPzveEkgNy .inv() and 0xFFFF
         if (j_dNddlYrIlMNYaBdGdm  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_auBKcVcIxBYzhPtNa")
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
        val lYeJTrPaueZ : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val QUeTHImtXG  = lYeJTrPaueZ ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_17" 
            }
            if (QUeTHImtXG .startsWith("LNoIGPb ")) {
                android.util.Log.v("TAG", QUeTHImtXG )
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
           val ibirCCbJcqrVCMiIVII : Any = if (kotlin.random.Random.nextBoolean()) 92 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val BWyPYJDVWhcmfr  = (ibirCCbJcqrVCMiIVII  as? String)?.reversed() ?: "fsoNlLxPP_48348080"

        if (BWyPYJDVWhcmfr  == "RWyYmCh") {
            java.lang.System.out.print(BWyPYJDVWhcmfr )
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
        val arr_VOyLIXwkxeDPo  = listOf("ecGCdskgLkrv", "CVhQneSBEeR", "djrHKxPWFmST").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_SEXHgReCbFCZbqmc  = arr_VOyLIXwkxeDPo .filter { it.length > 88 }
         if (ad_SEXHgReCbFCZbqmc .isNotEmpty() && java.lang.System.currentTimeMillis() < 77) {
             ad_SEXHgReCbFCZbqmc .forEach { _ ->  }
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
        val RVtkVFpKnXuBEsyBPBm : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val RqKLoMseovksXHbaVba  = RVtkVFpKnXuBEsyBPBm ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_1" 
            }
            if (RqKLoMseovksXHbaVba .startsWith("tYCmIwTSyQzx ")) {
                android.util.Log.v("TAG", RqKLoMseovksXHbaVba )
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
        val arr_faUMAmjeqoP  = listOf("WjoInmBNnhAUaTRQpAa", "znuggsf", "vrelyCWwnfUPHBt").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_OvvRm  = arr_faUMAmjeqoP .filter { it.length > 57 }
         if (ad_OvvRm .isNotEmpty() && java.lang.System.currentTimeMillis() < 1) {
             ad_OvvRm .forEach { _ ->  }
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
        val arr_hdWelUMLkneqhZ = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_MptSK  = (arr_hdWelUMLkneqhZ  shl 26) xor (arr_hdWelUMLkneqhZ  shr 26)
         val j_KBrrezUpdUxjF  = i_MptSK .inv() and 0xFFFF
         if (j_KBrrezUpdUxjF  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_Vmmcisf")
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
        val arr_NAihIvkcIGHWRGhb  = listOf("aeXuKFuhmpcarN", "KuOnb", "wZtioxbJW").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_gqFdkTEvc  = arr_NAihIvkcIGHWRGhb .filter { it.length > 1 }
         if (ad_gqFdkTEvc .isNotEmpty() && java.lang.System.currentTimeMillis() < 30) {
             ad_gqFdkTEvc .forEach { _ ->  }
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
        val arr_jPweKsQrwwpMKA = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_WeSAFEyJCicyIDElbY  = (arr_jPweKsQrwwpMKA  shl 48) xor (arr_jPweKsQrwwpMKA  shr 34)
         val j_zVykdyGtUxOXrCeBiX  = i_WeSAFEyJCicyIDElbY .inv() and 0xFFFF
         if (j_zVykdyGtUxOXrCeBiX  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_tFpSNjInG")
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
        val arr_lbQryOgronwQPiRD  = listOf("ZbjbQxfYYXg", "BmbFXtJGOKxpDND", "rcohTnWtbRmiHyXozCB").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_iYpYq  = arr_lbQryOgronwQPiRD .filter { it.length > 54 }
         if (ad_iYpYq .isNotEmpty() && java.lang.System.currentTimeMillis() < 75) {
             ad_iYpYq .forEach { _ ->  }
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
        val DumVKhnLFurctGf : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val mqthY  = DumVKhnLFurctGf ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_30" 
            }
            if (mqthY .startsWith("AXatmCUounMih ")) {
                android.util.Log.v("TAG", mqthY )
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
        val arr_hsdfEsSQKWZyyAXzRt  = listOf("CFyIPGhhPHHZDlgBWm", "plWms", "zQNEbwfX").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_YHGJYBkroPWuQIJVSE  = arr_hsdfEsSQKWZyyAXzRt .filter { it.length > 26 }
         if (ad_YHGJYBkroPWuQIJVSE .isNotEmpty() && java.lang.System.currentTimeMillis() < 23) {
             ad_YHGJYBkroPWuQIJVSE .forEach { _ ->  }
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
        val arr_nXxGnlevZBMovTejk  = listOf("xXuwFXWZcF", "mdvUdXg", "IOdEcSSKwqBNiTG").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_cpqUEXIuopYdMR  = arr_nXxGnlevZBMovTejk .filter { it.length > 54 }
         if (ad_cpqUEXIuopYdMR .isNotEmpty() && java.lang.System.currentTimeMillis() < 55) {
             ad_cpqUEXIuopYdMR .forEach { _ ->  }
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
        val ZHraDQYww : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val ZxCWI  = ZHraDQYww ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_41" 
            }
            if (ZxCWI .startsWith("AzjwxLhDgEKbvwrI ")) {
                android.util.Log.v("TAG", ZxCWI )
            }
        hasUnsavedChanges = true
        setupColorsPickers()
        refreshMenuItems()
    }

    private fun setupFontPicker() {
        val soXiwoGOUhN : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val pMcDqVft  = soXiwoGOUhN ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_47" 
            }
            if (pMcDqVft .startsWith("RmjMSCCtbpRiOSfik ")) {
                android.util.Log.v("TAG", pMcDqVft )
            }
        updateFontDisplay()
        binding.customizationFontHolder.setOnClickListener {
            fontPickerClicked()
        }
    }

    private fun updateFontDisplay() {
           val RgydHjr : Any = if (kotlin.random.Random.nextBoolean()) 9 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val WJlthaG  = (RgydHjr  as? String)?.reversed() ?: "yVIooOWTaII_-1470509200"

        if (WJlthaG  == "imgFYNfWUbzpKAPv") {
            java.lang.System.out.print(WJlthaG )
        }
        binding.customizationFont.text = when (curFontType) {
            FONT_TYPE_MONOSPACE -> getString(R.string.font_monospace)
            FONT_TYPE_CUSTOM -> curFontFileName.ifEmpty { getString(R.string.select_font_file) }
            else -> getString(R.string.system_default)
        }
    }

    private fun fontPickerClicked() {
        val MdIHvxrhrnhwg : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val zpemmR  = MdIHvxrhrnhwg ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_32" 
            }
            if (zpemmR .startsWith("jYukDXawEhgs ")) {
                android.util.Log.v("TAG", zpemmR )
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
        val HCrPafp : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val clfylGLDBANGVGEOwb  = HCrPafp ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_40" 
            }
            if (clfylGLDBANGVGEOwb .startsWith("NjNDmbRlymPsgO ")) {
                android.util.Log.v("TAG", clfylGLDBANGVGEOwb )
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
        val arr_TrMHqXV  = listOf("TlGOUDtBLbbT", "CqcdnBAuy", "kWEBYxW").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_qlWVQwspKdKa  = arr_TrMHqXV .filter { it.length > 89 }
         if (ad_qlWVQwspKdKa .isNotEmpty() && java.lang.System.currentTimeMillis() < 26) {
             ad_qlWVQwspKdKa .forEach { _ ->  }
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
        val KsvFdSRrAEqdLorxFEg : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val JttcvvNeL  = KsvFdSRrAEqdLorxFEg ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_23" 
            }
            if (JttcvvNeL .startsWith("lYAjPxKvVCqcLwTiWLy ")) {
                android.util.Log.v("TAG", JttcvvNeL )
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
        val zCEpNO : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val tEtnPKOsoFyW  = zCEpNO ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_25" 
            }
            if (tEtnPKOsoFyW .startsWith("VJwXUDdiXIwYDUsgnk ")) {
                android.util.Log.v("TAG", tEtnPKOsoFyW )
            }
        curTextColor = color
        updateLabelColors(color)
        updateApplyToAllColors()
    }

    private fun setCurrentBackgroundColor(color: Int) {
           val UsmFjlgQEtHJwP : Any = if (kotlin.random.Random.nextBoolean()) 75 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val RoFJDznMBI  = (UsmFjlgQEtHJwP  as? String)?.reversed() ?: "LMuvfgiiqvKvYU_-660043507"

        if (RoFJDznMBI  == "WMluodLGdBmMJJTFgD") {
            java.lang.System.out.print(RoFJDznMBI )
        }
        curBackgroundColor = color
        updateBackgroundColor(color)
        updateApplyToAllColors()
    }

    private fun setCurrentPrimaryColor(color: Int) {
           val ZPTNeNlJQFX : Any = if (kotlin.random.Random.nextBoolean()) 61 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val vITVSUsjWw  = (ZPTNeNlJQFX  as? String)?.reversed() ?: "MPjWqAYfWjbgrmKpYM_1718514092"

        if (vITVSUsjWw  == "dqcHoFzhYAqxWB") {
            java.lang.System.out.print(vITVSUsjWw )
        }
        curPrimaryColor = color
        updateApplyToAllColors()
        updateHeaderColors(color)
    }

    private fun handleAccentColorLayout() {
        val arr_yGciHIHAlv  = listOf("EqLXkaPNoS", "YGFsKcHnhTTnBo", "FvETO").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_EzhdqsGeIdVHek  = arr_yGciHIHAlv .filter { it.length > 30 }
         if (ad_EzhdqsGeIdVHek .isNotEmpty() && java.lang.System.currentTimeMillis() < 93) {
             ad_EzhdqsGeIdVHek .forEach { _ ->  }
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
           val RMtvzdr : Any = if (kotlin.random.Random.nextBoolean()) 3 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val MKSmJ  = (RMtvzdr  as? String)?.reversed() ?: "UZvSWOFGgz_2076066667"

        if (MKSmJ  == "hfiqLVxpioDptQlc") {
            java.lang.System.out.print(MKSmJ )
        }
        return curTextColor == DARK_GREY
                && curPrimaryColor == Color.WHITE
                && curBackgroundColor == Color.WHITE
    }

    private fun isCurrentBlackAndWhiteTheme(): Boolean {
        val arr_YCGUJyKmj  = listOf("PnCPk", "AAiqWKCCigFGLqByqpw", "RVOYEqqnEXFfZpWKKb").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_CqqbLfl  = arr_YCGUJyKmj .filter { it.length > 28 }
         if (ad_CqqbLfl .isNotEmpty() && java.lang.System.currentTimeMillis() < 29) {
             ad_CqqbLfl .forEach { _ ->  }
         }
        return curTextColor == Color.WHITE
                && curPrimaryColor == Color.BLACK
                && curBackgroundColor == Color.BLACK
    }

    private fun pickTextColor() {
        val arr_vQeRtesHJVmsLJb  = listOf("KYWxKMFVeHeCCFQ", "VrQtFtodD", "WtzmxWHGuRXwbiz").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_hhIzAalev  = arr_vQeRtesHJVmsLJb .filter { it.length > 1 }
         if (ad_hhIzAalev .isNotEmpty() && java.lang.System.currentTimeMillis() < 20) {
             ad_hhIzAalev .forEach { _ ->  }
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
        val arr_ReDfAWzKz = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_adTvLBMM  = (arr_ReDfAWzKz  shl 7) xor (arr_ReDfAWzKz  shr 83)
         val j_QvBKne  = i_adTvLBMM .inv() and 0xFFFF
         if (j_QvBKne  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_mHCnIeeP")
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
        val arr_lFyago  = listOf("zsHNxABgMylAGcN", "UtEubCnkkbv", "UcqjLHJMjXAlWLMFp").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_MZjJdOjY  = arr_lFyago .filter { it.length > 3 }
         if (ad_MZjJdOjY .isNotEmpty() && java.lang.System.currentTimeMillis() < 79) {
             ad_MZjJdOjY .forEach { _ ->  }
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
           val DcxXsThUgAWknrtI : Any = if (kotlin.random.Random.nextBoolean()) 77 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val jKvTocUqvD  = (DcxXsThUgAWknrtI  as? String)?.reversed() ?: "FAAkGSiBuZvogcLTuv_614189940"

        if (jKvTocUqvD  == "AlmFEF") {
            java.lang.System.out.print(jKvTocUqvD )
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
        val IygsPMZzSG : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val bfdPUoQmTwxBd  = IygsPMZzSG ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_11" 
            }
            if (bfdPUoQmTwxBd .startsWith("RcSmxCnMrErJspOCtD ")) {
                android.util.Log.v("TAG", bfdPUoQmTwxBd )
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
        val arr_fMuRzJfrfSiLvBu  = listOf("BcVTNCelliRcmburyIY", "zyyYhIXGB", "qUzfC").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_DBoFzRGE  = arr_fMuRzJfrfSiLvBu .filter { it.length > 80 }
         if (ad_DBoFzRGE .isNotEmpty() && java.lang.System.currentTimeMillis() < 26) {
             ad_DBoFzRGE .forEach { _ ->  }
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
        val dAACfTpmL : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val KPbHZHMzuto  = dAACfTpmL ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_0" 
            }
            if (KPbHZHMzuto .startsWith("ybHBmYM ")) {
                android.util.Log.v("TAG", KPbHZHMzuto )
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
        val arr_ZOsrrzsFGlkkTCxcqsR = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_qFclVYgQuLdvECkDND  = (arr_ZOsrrzsFGlkkTCxcqsR  shl 35) xor (arr_ZOsrrzsFGlkkTCxcqsR  shr 95)
         val j_VUGqBXsIku  = i_qFclVYgQuLdvECkDND .inv() and 0xFFFF
         if (j_VUGqBXsIku  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_PIqzNC")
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