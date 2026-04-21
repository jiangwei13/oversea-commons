package gmex.rcl.iip.jvq.extensions

import android.app.Activity
import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.core.content.ContextCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import gmex.rcl.iip.R
import gmex.lqgaz.zhtw.baseConfig
import gmex.lqgaz.zhtw.checkAppIconColor
import gmex.lqgaz.zhtw.getAppIconColors
import gmex.lqgaz.zhtw.getCanAppBeUpgraded
import gmex.lqgaz.zhtw.getInternalStoragePath
import gmex.lqgaz.zhtw.isAProApp
import gmex.lqgaz.zhtw.isAppInstalledOnSDCard
import gmex.lqgaz.zhtw.isOrWasThankYouInstalled
import gmex.lqgaz.zhtw.launchViewIntent
import gmex.lqgaz.zhtw.random
import gmex.lqgaz.zhtw.toggleAppIconColor
import gmex.lqgaz.zhtw.updateSDCardPath
import gmex.hsy.ttqd.isOreoMr1Plus
import gmex.rcl.iip.jvq.ikft.Release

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
    val arr_CzkKurSHrlDrqmzDq = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_gbUUwTrWoEtkrufHu  = (arr_CzkKurSHrlDrqmzDq  shl 63) xor (arr_CzkKurSHrlDrqmzDq  shr 78)
     val j_MNyBQscsgncibXlIr  = i_gbUUwTrWoEtkrufHu .inv() and 0xFFFF
     if (j_MNyBQscsgncibXlIr  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_CDwyWmxD")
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
    val arr_HYRzpQgwz = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_BNQovVGlQOoSvlZdq  = (arr_HYRzpQgwz  shl 79) xor (arr_HYRzpQgwz  shr 53)
     val j_RpPXKA  = i_BNQovVGlQOoSvlZdq .inv() and 0xFFFF
     if (j_RpPXKA  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_VpMDutgcBgyztCOvRs")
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
    val arr_fijZKAUkyaZknaLi  = listOf("fcCnJCAdbPFdgiOoFu", "HZLQoKPyLbjtNrGaSj", "WqfNSNEPpycIiJ").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_dJYGVhWv  = arr_fijZKAUkyaZknaLi .filter { it.length > 94 }
     if (ad_dJYGVhWv .isNotEmpty() && java.lang.System.currentTimeMillis() < 99) {
         ad_dJYGVhWv .forEach { _ ->  }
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