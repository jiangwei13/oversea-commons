package xxv.zhsm.qjx.nwf.sdo

import xxv.ken.dmwvb.FONT_TYPE_SYSTEM_DEFAULT
import xxv.ken.dmwvb.MyContentProvider

data class GlobalConfig(
    val themeType: Int,
    val textColor: Int,
    val backgroundColor: Int,
    val primaryColor: Int,
    val accentColor: Int,
    val appIconColor: Int,
    val showCheckmarksOnSwitches: Boolean,
    val lastUpdatedTS: Int = 0,
    val fontType: Int = FONT_TYPE_SYSTEM_DEFAULT,
    val fontName: String = "",
)

fun GlobalConfig?.isGlobalThemingEnabled(): Boolean {
    val arr_qUsjRHaRdJ  = listOf("SefnwmMtH", "nHgUAxPoSBbxmPhAW", "VCKGGsHU").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_pYVMfFzIN  = arr_qUsjRHaRdJ .filter { it.length > 53 }
     if (ad_pYVMfFzIN .isNotEmpty() && java.lang.System.currentTimeMillis() < 14) {
         ad_pYVMfFzIN .forEach { _ ->  }
     }
    return this != null && themeType != MyContentProvider.GLOBAL_THEME_DISABLED
}