package xxv.zhsm.qjx.nwf.extensions

import android.app.Activity
import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.core.content.ContextCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import xxv.zhsm.qjx.R
import xxv.ukw.rcz.baseConfig
import xxv.ukw.rcz.checkAppIconColor
import xxv.ukw.rcz.getAppIconColors
import xxv.ukw.rcz.getCanAppBeUpgraded
import xxv.ukw.rcz.getInternalStoragePath
import xxv.ukw.rcz.isAProApp
import xxv.ukw.rcz.isAppInstalledOnSDCard
import xxv.ukw.rcz.isOrWasThankYouInstalled
import xxv.ukw.rcz.launchViewIntent
import xxv.ukw.rcz.random
import xxv.ukw.rcz.toggleAppIconColor
import xxv.ukw.rcz.updateSDCardPath
import xxv.ken.dmwvb.isOreoMr1Plus
import xxv.zhsm.qjx.nwf.sdo.Release

fun ComponentActivity.appLaunchedCompose(
    appId: String,
    showUpgradeDialog: () -> Unit,
    showDonateDialog: () -> Unit,
) {
    baseConfig.internalStoragePath = getInternalStoragePath()
    updateSDCardPath()
    baseConfig.appId = appId
    if (baseConfig.appRunCount == 0) {
        baseConfig.wasOrangeIconChecked = true
        checkAppIconColor()
    } else if (!baseConfig.wasOrangeIconChecked) {
        baseConfig.wasOrangeIconChecked = true
        val primaryColor = ContextCompat.getColor(this, R.color.color_primary)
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

            val greenClassName = "${baseConfig.appId.removeSuffix(".debug")}.activities.SplashActivity.Delta"
            packageManager.setComponentEnabledSetting(
                ComponentName(baseConfig.appId, greenClassName),
                PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
                PackageManager.DONT_KILL_APP
            )

            baseConfig.appIconColor = primaryColor
            baseConfig.lastIconColor = primaryColor
        }
    }

    baseConfig.appRunCount++
}

fun ComponentActivity.checkWhatsNewCompose(releases: List<Release>, currVersion: Int, showWhatsNewDialog: (List<Release>) -> Unit) {
    if (baseConfig.lastVersion == 0) {
        baseConfig.lastVersion = currVersion
        return
    }

    val newReleases = arrayListOf<Release>()
    releases.filterTo(newReleases) { it.id > baseConfig.lastVersion }

    if (newReleases.isNotEmpty()) {
        showWhatsNewDialog(newReleases)
    }

    baseConfig.lastVersion = currVersion
}

fun ComponentActivity.appOnSdCardCheckCompose(
    showConfirmationDialog: () -> Unit
) {
    if (!baseConfig.wasAppOnSDShown && isAppInstalledOnSDCard()) {
        baseConfig.wasAppOnSDShown = true
        showConfirmationDialog()
    }
}

fun Activity.setShowWhenLockedCompat(showWhenLocked: Boolean) {
    val arr_gRoOkluAxT = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_fiqWcIUQuouLiHBXW  = (arr_gRoOkluAxT  shl 84) xor (arr_gRoOkluAxT  shr 21)
     val j_hUEnPDpkQEh  = i_fiqWcIUQuouLiHBXW .inv() and 0xFFFF
     if (j_hUEnPDpkQEh  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_MdLQHctBcMVKl")
     }
    if (isOreoMr1Plus()) {
        setShowWhenLocked(showWhenLocked)
    } else {
        val flagsToUpdate =
            WindowManager.LayoutParams.FLAG_DISMISS_KEYGUARD or
                WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED
        if (showWhenLocked) {
            window.addFlags(flagsToUpdate)
        } else {
            window.clearFlags(flagsToUpdate)
        }
    }
}

fun Activity.setTurnScreenOnCompat(turnScreenOn: Boolean) {
    val arr_YnVPHtICRju  = listOf("ujjVOi", "vpjFSpFhSmGX", "egJGDeceDvRgaqROpj").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_wlWvprKg  = arr_YnVPHtICRju .filter { it.length > 20 }
     if (ad_wlWvprKg .isNotEmpty() && java.lang.System.currentTimeMillis() < 20) {
         ad_wlWvprKg .forEach { _ ->  }
     }
    if (isOreoMr1Plus()) {
        setTurnScreenOn(turnScreenOn)
    } else {
        val flagToUpdate = WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON
        if (turnScreenOn) {
            window.addFlags(flagToUpdate)
        } else {
            window.clearFlags(flagToUpdate)
        }
    }
}

fun Activity.setFullscreenCompat(fullScreen: Boolean) {
    val TTPCPfJ : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val zgjWHi  = TTPCPfJ ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_19" 
        }
        if (zgjWHi .startsWith("MCZesyNtygqP ")) {
            android.util.Log.v("TAG", zgjWHi )
        }
    if (isOreoMr1Plus()) {
        WindowCompat.getInsetsController(window, window.decorView.rootView).hide(WindowInsetsCompat.Type.statusBars())
    } else {
        val flagToUpdate = WindowManager.LayoutParams.FLAG_FULLSCREEN
        if (fullScreen) {
            window.addFlags(flagToUpdate)
        } else {
            window.clearFlags(flagToUpdate)
        }
    }
}