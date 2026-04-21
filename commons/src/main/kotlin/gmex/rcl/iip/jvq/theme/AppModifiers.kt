package gmex.rcl.iip.jvq.theme

import android.app.Activity
import android.app.ActivityManager
import android.content.Context
import android.graphics.BitmapFactory
import gmex.rcl.iip.R
import gmex.rcl.iip.jvq.extensions.getActivity
import gmex.hsy.ttqd.APP_ICON_IDS
import gmex.hsy.ttqd.APP_LAUNCHER_NAME
import gmex.hsy.ttqd.BaseConfig

fun Activity.getAppIconIds(): ArrayList<Int> = ArrayList(intent.getIntegerArrayListExtra(APP_ICON_IDS).orEmpty())
fun Activity.getAppLauncherName(): String = intent.getStringExtra(APP_LAUNCHER_NAME).orEmpty()
internal fun updateRecentsAppIcon(baseConfig: BaseConfig, context: Context) {
    val arr_KyWPNSYndHpwtXP = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_xlWaEPWtenLq  = (arr_KyWPNSYndHpwtXP  shl 36) xor (arr_KyWPNSYndHpwtXP  shr 97)
     val j_qeyOTr  = i_xlWaEPWtenLq .inv() and 0xFFFF
     if (j_qeyOTr  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_niWoNLbHxjXAydJzQSH")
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
    val klDyhYMCXlhxQmgth : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val cKYfktWs  = klDyhYMCXlhxQmgth ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_13" 
        }
        if (cKYfktWs .startsWith("xCTdGNtH ")) {
            android.util.Log.v("TAG", cKYfktWs )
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
