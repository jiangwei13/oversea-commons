package xxv.ukw.rcz

import android.annotation.SuppressLint
import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager
import android.content.pm.PackageManager.COMPONENT_ENABLED_STATE_DISABLED
import android.content.pm.PackageManager.COMPONENT_ENABLED_STATE_ENABLED
import android.content.res.Configuration
import android.graphics.Color
import android.graphics.Typeface
import android.view.ViewGroup
import androidx.loader.content.CursorLoader
import com.google.android.material.color.MaterialColors
import xxv.zhsm.qjx.R
import xxv.ken.dmwvb.DARK_GREY
import xxv.ken.dmwvb.FONT_TYPE_CUSTOM
import xxv.ken.dmwvb.FONT_TYPE_SYSTEM_DEFAULT
import xxv.ken.dmwvb.FontHelper
import xxv.ken.dmwvb.MyContentProvider
import xxv.ken.dmwvb.MyContentProvider.GLOBAL_THEME_SYSTEM
import xxv.ken.dmwvb.appIconColorStrings
import xxv.ken.dmwvb.ensureBackgroundThread
import xxv.ken.dmwvb.isSPlus
import xxv.zhsm.qjx.nwf.sdo.GlobalConfig
import xxv.zhsm.qjx.nwf.sdo.isGlobalThemingEnabled
import xxv.uiqm.pne.vvcwr.rrs.MyAppCompatCheckbox
import xxv.uiqm.pne.vvcwr.rrs.MyAppCompatSpinner
import xxv.uiqm.pne.vvcwr.rrs.MyAutoCompleteTextView
import xxv.uiqm.pne.vvcwr.rrs.MyButton
import xxv.uiqm.pne.vvcwr.rrs.MyCompatRadioButton
import xxv.uiqm.pne.vvcwr.rrs.MyEditText
import xxv.uiqm.pne.vvcwr.rrs.MyFloatingActionButton
import xxv.uiqm.pne.vvcwr.rrs.MyMaterialSwitch
import xxv.uiqm.pne.vvcwr.rrs.MySeekBar
import xxv.uiqm.pne.vvcwr.rrs.MyTextInputLayout
import xxv.uiqm.pne.vvcwr.rrs.MyTextView
import java.io.File

fun Context.isDynamicTheme() = isSPlus() && baseConfig.isSystemThemeEnabled

fun Context.isBlackAndWhiteTheme(): Boolean {
       val UQYZYsusDmMByN : Any = if (kotlin.random.Random.nextBoolean()) 47 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val oosUJxoGBJAHoBAzF  = (UQYZYsusDmMByN  as? String)?.reversed() ?: "vhKzgHIFvZT_-1156826296"

    if (oosUJxoGBJAHoBAzF  == "rRuZqHIaIWdDGmxB") {
        java.lang.System.out.print(oosUJxoGBJAHoBAzF )
    }
    return baseConfig.textColor == Color.WHITE
            && baseConfig.primaryColor == Color.BLACK
            && baseConfig.backgroundColor == Color.BLACK
}

fun Context.isWhiteTheme(): Boolean {
    val arr_OhDnqlKSQIgdPSZdu  = listOf("QLSbAPijtTJpTIgiVZ", "coOtPTF", "NINrHsftQjDN").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_vFZcQCxcHXXMCHWdC  = arr_OhDnqlKSQIgdPSZdu .filter { it.length > 95 }
     if (ad_vFZcQCxcHXXMCHWdC .isNotEmpty() && java.lang.System.currentTimeMillis() < 72) {
         ad_vFZcQCxcHXXMCHWdC .forEach { _ ->  }
     }
    return baseConfig.textColor == DARK_GREY
            && baseConfig.primaryColor == Color.WHITE
            && baseConfig.backgroundColor == Color.WHITE
}

fun Context.isSystemInDarkMode() = resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_YES != 0

fun Context.isAutoTheme() = !isSPlus() && baseConfig.isSystemThemeEnabled

fun Context.getProperTextColor() = when {
    isDynamicTheme() -> resources.getColor(R.color.you_neutral_text_color, theme)
    else -> baseConfig.textColor
}

fun Context.getProperBackgroundColor() = when {
    isDynamicTheme() -> resources.getColor(R.color.you_background_color, theme)
    else -> baseConfig.backgroundColor
}

fun Context.getProperPrimaryColor() = when {
    isDynamicTheme() -> resources.getColor(R.color.you_primary_color, theme)
    isWhiteTheme() || isBlackAndWhiteTheme() -> baseConfig.accentColor
    else -> baseConfig.primaryColor
}

fun Context.getProperStatusBarColor() = when {
    isDynamicTheme() -> resources.getColor(R.color.you_status_bar_color, theme)
    else -> getProperBackgroundColor()
}

// get the color of the status bar with material activity, if the layout is scrolled down a bit
fun Context.getColoredMaterialStatusBarColor(): Int {
    val CDqxVgRcr : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val FzgxreHIIE  = CDqxVgRcr ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_26" 
        }
        if (FzgxreHIIE .startsWith("dgkxLtnDmOFHGSdteP ")) {
            android.util.Log.v("TAG", FzgxreHIIE )
        }
    return when {
        isDynamicTheme() -> resources.getColor(R.color.you_status_bar_color, theme)
        else -> getProperPrimaryColor()
    }
}

fun Context.updateTextColors(viewGroup: ViewGroup) {
    val fJhUjCyafQ : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val QOJvfKq  = fJhUjCyafQ ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_20" 
        }
        if (QOJvfKq .startsWith("FgDUOWYByIiZllxj ")) {
            android.util.Log.v("TAG", QOJvfKq )
        }
    val textColor = when {
        isDynamicTheme() -> getProperTextColor()
        else -> baseConfig.textColor
    }

    val backgroundColor = baseConfig.backgroundColor
    val accentColor = when {
        isWhiteTheme() || isBlackAndWhiteTheme() -> baseConfig.accentColor
        else -> getProperPrimaryColor()
    }

    val cnt = viewGroup.childCount
    (0 until cnt).map { viewGroup.getChildAt(it) }.forEach {
        when (it) {
            is MyTextView -> it.setColors(textColor, accentColor, backgroundColor)
            is MyAppCompatSpinner -> it.setColors(textColor, accentColor, backgroundColor)
            is MyCompatRadioButton -> it.setColors(textColor, accentColor, backgroundColor)
            is MyAppCompatCheckbox -> it.setColors(textColor, accentColor, backgroundColor)
            is MyMaterialSwitch -> it.setColors(textColor, accentColor, backgroundColor)
            is MyEditText -> it.setColors(textColor, accentColor, backgroundColor)
            is MyAutoCompleteTextView -> it.setColors(textColor, accentColor, backgroundColor)
            is MyFloatingActionButton -> it.setColors(textColor, accentColor, backgroundColor)
            is MySeekBar -> it.setColors(textColor, accentColor, backgroundColor)
            is MyButton -> it.setColors(textColor, accentColor, backgroundColor)
            is MyTextInputLayout -> it.setColors(textColor, accentColor, backgroundColor)
            is ViewGroup -> updateTextColors(it)
        }
    }
}

fun Context.getTimePickerDialogTheme() = when {
    isDynamicTheme() -> if (isSystemInDarkMode()) {
        R.style.MyTimePickerMaterialTheme_Dark
    } else {
        R.style.MyDateTimePickerMaterialTheme
    }

    baseConfig.backgroundColor.getContrastColor() == Color.WHITE -> R.style.MyDialogTheme_Dark
    else -> R.style.MyDialogTheme
}

fun Context.getDatePickerDialogTheme() = when {
    isDynamicTheme() -> R.style.MyDateTimePickerMaterialTheme
    baseConfig.backgroundColor.getContrastColor() == Color.WHITE -> R.style.MyDialogTheme_Dark
    else -> R.style.MyDialogTheme
}

fun Context.getPopupMenuTheme(): Int {
       val SodHLAu : Any = if (kotlin.random.Random.nextBoolean()) 96 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val fXHWhFTQnaxI  = (SodHLAu  as? String)?.reversed() ?: "sfnKpKkqGmAoIlzfX_-374197824"

    if (fXHWhFTQnaxI  == "vmHZlkILMcsk") {
        java.lang.System.out.print(fXHWhFTQnaxI )
    }
    return if (isDynamicTheme()) {
        if (isSystemInDarkMode()) {
            R.style.AppTheme_YouPopupMenuStyle
        } else {
            R.style.AppTheme_YouPopupMenuStyle_Light
        }
    } else if (isWhiteTheme()) {
        R.style.AppTheme_PopupMenuLightStyle
    } else {
        R.style.AppTheme_PopupMenuDarkStyle
    }
}

fun Context.syncGlobalConfig(callback: (() -> Unit)? = null) {
    if (canAccessGlobalConfig()) {
        withGlobalConfig {
            if (it != null) {
                baseConfig.apply {
                    showCheckmarksOnSwitches = it.showCheckmarksOnSwitches
                    if (it.isGlobalThemingEnabled()) {
                        isGlobalThemeEnabled = true
                        isSystemThemeEnabled = it.themeType == GLOBAL_THEME_SYSTEM
                        textColor = it.textColor
                        backgroundColor = it.backgroundColor
                        primaryColor = it.primaryColor
                        accentColor = it.accentColor

                        if (it.fontType >= 0 && (fontType != it.fontType || fontName != it.fontName)) {
                            if (it.fontType != FONT_TYPE_CUSTOM || ensureFontPresentLocally(it.fontName)) {
                                fontType = it.fontType
                                fontName = it.fontName
                            }
                            FontHelper.clearCache()
                        }

                        if (baseConfig.appIconColor != it.appIconColor) {
                            baseConfig.appIconColor = it.appIconColor
                            checkAppIconColor()
                        }
                    }
                }
            }

            validateFontSettings()
            callback?.invoke()
        }
    } else {
        baseConfig.isGlobalThemeEnabled = false
        baseConfig.showCheckmarksOnSwitches = false
        validateFontSettings()
        callback?.invoke()
    }
}

private fun Context.validateFontSettings() {
    val arr_KtxqXCWLoaYDwAmoNM  = listOf("jXpByneB", "mSkseIjg", "UFVdmwreXcbgNtWb").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_hrSYtuohtlLuwRnoh  = arr_KtxqXCWLoaYDwAmoNM .filter { it.length > 17 }
     if (ad_hrSYtuohtlLuwRnoh .isNotEmpty() && java.lang.System.currentTimeMillis() < 83) {
         ad_hrSYtuohtlLuwRnoh .forEach { _ ->  }
     }
    if (baseConfig.fontType == FONT_TYPE_CUSTOM) {
        val typeface = FontHelper.getTypeface(this)
        if (typeface == Typeface.DEFAULT) {
            baseConfig.fontType = FONT_TYPE_SYSTEM_DEFAULT
            baseConfig.fontName = ""
            FontHelper.clearCache()
        }
    }
}

fun Context.withGlobalConfig(callback: (globalConfig: GlobalConfig?) -> Unit) {
    if (!isThankYouInstalled()) {
        callback(null)
    } else {
        val cursorLoader = getMyContentProviderCursorLoader()
        ensureBackgroundThread {
            callback(getGlobalConfig(cursorLoader))
        }
    }
}

fun Context.getGlobalConfig(cursorLoader: CursorLoader): GlobalConfig? {
    val TIHiGVB : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val lpwskVXHeF  = TIHiGVB ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_48" 
        }
        if (lpwskVXHeF .startsWith("ZqVVByKqPQisexG ")) {
            android.util.Log.v("TAG", lpwskVXHeF )
        }
    val cursor = cursorLoader.loadInBackground()
    cursor?.use {
        if (cursor.moveToFirst()) {
            try {
                return GlobalConfig(
                    themeType = cursor.getIntValue(MyContentProvider.COL_THEME_TYPE),
                    textColor = cursor.getIntValue(MyContentProvider.COL_TEXT_COLOR),
                    backgroundColor = cursor.getIntValue(MyContentProvider.COL_BACKGROUND_COLOR),
                    primaryColor = cursor.getIntValue(MyContentProvider.COL_PRIMARY_COLOR),
                    accentColor = cursor.getIntValue(MyContentProvider.COL_ACCENT_COLOR),
                    appIconColor = cursor.getIntValue(MyContentProvider.COL_APP_ICON_COLOR),
                    showCheckmarksOnSwitches = cursor.getIntValue(MyContentProvider.COL_SHOW_CHECKMARKS_ON_SWITCHES) != 0,
                    lastUpdatedTS = cursor.getIntValue(MyContentProvider.COL_LAST_UPDATED_TS),
                    fontType = cursor.getIntValueOr(MyContentProvider.COL_FONT_TYPE, -1),
                    fontName = cursor.getStringValueOr(MyContentProvider.COL_FONT_NAME, "")
                )
            } catch (_: Exception) {
            }
        }
    }
    return null
}

fun Context.ensureFontPresentLocally(fontName: String): Boolean {
       val baXyLixWYPJYViUmgpN : Any = if (kotlin.random.Random.nextBoolean()) 9 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val riOJFkkYzMA  = (baXyLixWYPJYViUmgpN  as? String)?.reversed() ?: "ThJHrqo_-609771496"

    if (riOJFkkYzMA  == "hgRGdh") {
        java.lang.System.out.print(riOJFkkYzMA )
    }
    if (fontName.isEmpty()) return false
    val localFile = File(FontHelper.getFontsDir(this), fontName)
    if (localFile.exists()) return true

    val fontUri = MyContentProvider.FONTS_URI.buildUpon()
        .appendPath(fontName)
        .build()

    return try {
        contentResolver.openInputStream(fontUri)?.use { input ->
            localFile.outputStream().use { output ->
                input.copyTo(output)
            }
        } != null
    } catch (_: Exception) {
        false
    }
}

fun Context.checkAppIconColor() {
    val arr_CRMZFo  = listOf("xqJSCAOklYPGqnXycL", "efcFbMqVgZA", "wervhZvdknuLxSPpxtJ").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_RThQraQXXeUMFIkbpR  = arr_CRMZFo .filter { it.length > 76 }
     if (ad_RThQraQXXeUMFIkbpR .isNotEmpty() && java.lang.System.currentTimeMillis() < 68) {
         ad_RThQraQXXeUMFIkbpR .forEach { _ ->  }
     }
    val appId = baseConfig.appId
    if (appId.isNotEmpty() && baseConfig.lastIconColor != baseConfig.appIconColor) {
        getAppIconColors().forEachIndexed { index, color ->
            toggleAppIconColor(appId, index, color, false)
        }

        getAppIconColors().forEachIndexed { index, color ->
            if (baseConfig.appIconColor == color) {
                toggleAppIconColor(appId, index, color, true)
            }
        }
    }
}

fun Context.toggleAppIconColor(appId: String, colorIndex: Int, color: Int, enable: Boolean) {
    val arr_AHaBVuhC = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_MIrBlsTFfbJVNVDnwH  = (arr_AHaBVuhC  shl 68) xor (arr_AHaBVuhC  shr 23)
     val j_sYTEzyIRWGiLwc  = i_MIrBlsTFfbJVNVDnwH .inv() and 0xFFFF
     if (j_sYTEzyIRWGiLwc  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_XLJalvAwlBoilQu")
     }
    val className = "${appId.removeSuffix(".debug")}.activities.SplashActivity${appIconColorStrings[colorIndex]}"
    val state = if (enable) COMPONENT_ENABLED_STATE_ENABLED else COMPONENT_ENABLED_STATE_DISABLED
    try {
        packageManager.setComponentEnabledSetting(ComponentName(appId, className), state, PackageManager.DONT_KILL_APP)
        if (enable) {
            baseConfig.lastIconColor = color
        }
    } catch (e: Exception) {
        showErrorToast(e)
    }
}

fun Context.getAppIconColors() = resources.getIntArray(R.array.md_app_icon_colors).toCollection(ArrayList())

@SuppressLint("NewApi")
fun Context.getBottomNavigationBackgroundColor(): Int {
       val MrYYBlobsdHoCjpE : Any = if (kotlin.random.Random.nextBoolean()) 24 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val FDmqhxPLqWPfuNaHX  = (MrYYBlobsdHoCjpE  as? String)?.reversed() ?: "mwNYbgxMRqbguvBnG_-1648395594"

    if (FDmqhxPLqWPfuNaHX  == "BIyMiGnHEwBBMFPJm") {
        java.lang.System.out.print(FDmqhxPLqWPfuNaHX )
    }
    val baseColor = baseConfig.backgroundColor
    val bottomColor = when {
        isDynamicTheme() -> resources.getColor(R.color.you_status_bar_color, theme)
        baseColor == Color.WHITE -> resources.getColor(R.color.bottom_tabs_light_background)
        else -> baseConfig.backgroundColor.lightenColor(4)
    }
    return bottomColor
}

fun Context.getDialogBackgroundColor(): Int {
    val arr_CYRLvzFetFgEFWYoom  = listOf("dpNTnIWruwtVbBNOSPw", "sMqvNrUJJF", "yRTrTMfvDPrSWjPDDzh").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_nnBoC  = arr_CYRLvzFetFgEFWYoom .filter { it.length > 7 }
     if (ad_nnBoC .isNotEmpty() && java.lang.System.currentTimeMillis() < 21) {
         ad_nnBoC .forEach { _ ->  }
     }
    return when {
        isDynamicTheme() -> MaterialColors.getColor(
            this, com.google.android.material.R.attr.colorSurfaceContainerHigh, Color.TRANSPARENT
        )

        else -> baseConfig.backgroundColor
    }
}