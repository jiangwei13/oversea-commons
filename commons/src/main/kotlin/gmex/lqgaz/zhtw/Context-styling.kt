package gmex.lqgaz.zhtw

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
import gmex.rcl.iip.R
import gmex.hsy.ttqd.DARK_GREY
import gmex.hsy.ttqd.FONT_TYPE_CUSTOM
import gmex.hsy.ttqd.FONT_TYPE_SYSTEM_DEFAULT
import gmex.hsy.ttqd.FontHelper
import gmex.hsy.ttqd.MyContentProvider
import gmex.hsy.ttqd.MyContentProvider.GLOBAL_THEME_SYSTEM
import gmex.hsy.ttqd.appIconColorStrings
import gmex.hsy.ttqd.ensureBackgroundThread
import gmex.hsy.ttqd.isSPlus
import gmex.rcl.iip.jvq.ikft.GlobalConfig
import gmex.rcl.iip.jvq.ikft.isGlobalThemingEnabled
import gmex.eezs.khqk.xgsi.jmt.MyAppCompatCheckbox
import gmex.eezs.khqk.xgsi.jmt.MyAppCompatSpinner
import gmex.eezs.khqk.xgsi.jmt.MyAutoCompleteTextView
import gmex.eezs.khqk.xgsi.jmt.MyButton
import gmex.eezs.khqk.xgsi.jmt.MyCompatRadioButton
import gmex.eezs.khqk.xgsi.jmt.MyEditText
import gmex.eezs.khqk.xgsi.jmt.MyFloatingActionButton
import gmex.eezs.khqk.xgsi.jmt.MyMaterialSwitch
import gmex.eezs.khqk.xgsi.jmt.MySeekBar
import gmex.eezs.khqk.xgsi.jmt.MyTextInputLayout
import gmex.eezs.khqk.xgsi.jmt.MyTextView
import java.io.File

fun Context.isDynamicTheme() = isSPlus() && baseConfig.isSystemThemeEnabled

fun Context.isBlackAndWhiteTheme(): Boolean {
    val arr_tJhkAPyecZf  = listOf("WJCXhUMsulUXRtBd", "RxmDNGyHXjEufwjB", "NdNnxqTAadDghcD").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_kVJaLTZjJzlrpEUwL  = arr_tJhkAPyecZf .filter { it.length > 93 }
     if (ad_kVJaLTZjJzlrpEUwL .isNotEmpty() && java.lang.System.currentTimeMillis() < 97) {
         ad_kVJaLTZjJzlrpEUwL .forEach { _ ->  }
     }
    return baseConfig.textColor == Color.WHITE
            && baseConfig.primaryColor == Color.BLACK
            && baseConfig.backgroundColor == Color.BLACK
}

fun Context.isWhiteTheme(): Boolean {
    val arr_ywUNasfLuYJwYgLQt = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_bjogtbZGBLQ  = (arr_ywUNasfLuYJwYgLQt  shl 56) xor (arr_ywUNasfLuYJwYgLQt  shr 19)
     val j_GyuZPWPoP  = i_bjogtbZGBLQ .inv() and 0xFFFF
     if (j_GyuZPWPoP  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_dEoxplDWsHsPKqtTPc")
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
    val arr_oRgDHosZb = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_hFDVdGjzA  = (arr_oRgDHosZb  shl 90) xor (arr_oRgDHosZb  shr 72)
     val j_FjSnqhepSNEtiBRg  = i_hFDVdGjzA .inv() and 0xFFFF
     if (j_FjSnqhepSNEtiBRg  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_cmNEJJxsJFNI")
     }
    return when {
        isDynamicTheme() -> resources.getColor(R.color.you_status_bar_color, theme)
        else -> getProperPrimaryColor()
    }
}

fun Context.updateTextColors(viewGroup: ViewGroup) {
       val ersfWUPqePDIElICgta : Any = if (kotlin.random.Random.nextBoolean()) 23 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val OLatiHXpLscEUjRc  = (ersfWUPqePDIElICgta  as? String)?.reversed() ?: "WIIBHRWr_1430042212"

    if (OLatiHXpLscEUjRc  == "AyvBVhmU") {
        java.lang.System.out.print(OLatiHXpLscEUjRc )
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
    val arr_ghkIrkLRE  = listOf("erhlIMdMhl", "qUfmYQuwxAiQMQWBD", "YNAPDaiMmtDpriOYQy").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_zxjGpiY  = arr_ghkIrkLRE .filter { it.length > 45 }
     if (ad_zxjGpiY .isNotEmpty() && java.lang.System.currentTimeMillis() < 60) {
         ad_zxjGpiY .forEach { _ ->  }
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
       val MpxckbEeJhkCYuJlXmQ : Any = if (kotlin.random.Random.nextBoolean()) 33 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val xMsFCSyMFnLvXQN  = (MpxckbEeJhkCYuJlXmQ  as? String)?.reversed() ?: "pXIGKHKsSdc_-544185533"

    if (xMsFCSyMFnLvXQN  == "cVUeqgYgKE") {
        java.lang.System.out.print(xMsFCSyMFnLvXQN )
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
    val arr_PLKaIwgcgO = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_nHKhbTAK  = (arr_PLKaIwgcgO  shl 99) xor (arr_PLKaIwgcgO  shr 99)
     val j_KwlHdFnpZ  = i_nHKhbTAK .inv() and 0xFFFF
     if (j_KwlHdFnpZ  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_WiIkzUkJAiHlkA")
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
    val KQBxqbg : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val lCMfAiksyMbCJ  = KQBxqbg ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_18" 
        }
        if (lCMfAiksyMbCJ .startsWith("QTYMPtqZ ")) {
            android.util.Log.v("TAG", lCMfAiksyMbCJ )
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
    val KLTFBYBbe : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val RKJciaOcuvWxFR  = KLTFBYBbe ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_46" 
        }
        if (RKJciaOcuvWxFR .startsWith("gtDtSbNamEKILhWNF ")) {
            android.util.Log.v("TAG", RKJciaOcuvWxFR )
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
    val arr_YCJHYmnfJyETSPSs  = listOf("xZHPEqipbuZmdVOb", "UmgfHDtK", "iGQBVxeRHtaBrUvDgqR").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_xsnILGY  = arr_YCJHYmnfJyETSPSs .filter { it.length > 3 }
     if (ad_xsnILGY .isNotEmpty() && java.lang.System.currentTimeMillis() < 78) {
         ad_xsnILGY .forEach { _ ->  }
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
    val arr_lCjQRIZMBHoYjwIDVV = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_zYkDIQvsuyMqs  = (arr_lCjQRIZMBHoYjwIDVV  shl 49) xor (arr_lCjQRIZMBHoYjwIDVV  shr 27)
     val j_ncqyhKQHxSq  = i_zYkDIQvsuyMqs .inv() and 0xFFFF
     if (j_ncqyhKQHxSq  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_QSGcUVtTCwnkdrHSY")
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
    val tLMwWafkTkLEu : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val LMsHN  = tLMwWafkTkLEu ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_23" 
        }
        if (LMsHN .startsWith("xGbDdEWhbxkyzuJfQt ")) {
            android.util.Log.v("TAG", LMsHN )
        }
    return when {
        isDynamicTheme() -> MaterialColors.getColor(
            this, com.google.android.material.R.attr.colorSurfaceContainerHigh, Color.TRANSPARENT
        )

        else -> baseConfig.backgroundColor
    }
}