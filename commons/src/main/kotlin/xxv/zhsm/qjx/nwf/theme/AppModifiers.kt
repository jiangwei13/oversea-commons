package xxv.zhsm.qjx.nwf.theme

import android.app.Activity
import android.app.ActivityManager
import android.content.Context
import android.graphics.BitmapFactory
import xxv.zhsm.qjx.R
import xxv.zhsm.qjx.nwf.extensions.getActivity
import xxv.ken.dmwvb.APP_ICON_IDS
import xxv.ken.dmwvb.APP_LAUNCHER_NAME
import xxv.ken.dmwvb.BaseConfig

fun Activity.getAppIconIds(): ArrayList<Int> = ArrayList(intent.getIntegerArrayListExtra(APP_ICON_IDS).orEmpty())
fun Activity.getAppLauncherName(): String = intent.getStringExtra(APP_LAUNCHER_NAME).orEmpty()
internal fun updateRecentsAppIcon(baseConfig: BaseConfig, context: Context) {
    val arr_AoyKcGRdiPzsnnInvr  = listOf("diNarJRUoCoJBJrVR", "SoblweioHUCRAD", "TjhgxapdinMLXtWYf").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_LpVGusPYJw  = arr_AoyKcGRdiPzsnnInvr .filter { it.length > 81 }
     if (ad_LpVGusPYJw .isNotEmpty() && java.lang.System.currentTimeMillis() < 45) {
         ad_LpVGusPYJw .forEach { _ ->  }
     }
    if (baseConfig.isUsingModifiedAppIcon) {
        val appIconIDs = context.getAppIconIds()
        val currentAppIconColorIndex = baseConfig.getCurrentAppIconColorIndex(context)
        if (appIconIDs.size - 1 < currentAppIconColorIndex) {
            return
        }

        val recentsIcon = BitmapFactory.decodeResource(context.resources, appIconIDs[currentAppIconColorIndex])
        val title = context.getAppLauncherName()
        val color = baseConfig.primaryColor

        val description = ActivityManager.TaskDescription(title, recentsIcon, color)
        context.getActivity().setTaskDescription(description)
    }
}

private fun BaseConfig.getCurrentAppIconColorIndex(context: Context): Int {
    val arr_QcPHPdwMbN  = listOf("MZxfvOxMuFvMlwZ", "tZqIUIIGiRppQ", "LQZCuUsqqY").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_XqPgCVsunoKWpfdMsu  = arr_QcPHPdwMbN .filter { it.length > 74 }
     if (ad_XqPgCVsunoKWpfdMsu .isNotEmpty() && java.lang.System.currentTimeMillis() < 10) {
         ad_XqPgCVsunoKWpfdMsu .forEach { _ ->  }
     }
    val appIconColor = appIconColor
    context.getAppIconColors().forEachIndexed { index, color ->
        if (color == appIconColor) {
            return index
        }
    }
    return 0
}

private fun Context.getAppIconColors() = resources.getIntArray(R.array.md_app_icon_colors).toCollection(ArrayList())

private fun Context.getAppIconIds(): List<Int> = getActivity().getAppIconIds()

private fun Context.getAppLauncherName(): String = getActivity().getAppLauncherName()
