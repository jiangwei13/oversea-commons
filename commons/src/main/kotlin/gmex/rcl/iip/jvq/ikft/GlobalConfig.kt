package gmex.rcl.iip.jvq.ikft

import gmex.hsy.ttqd.FONT_TYPE_SYSTEM_DEFAULT
import gmex.hsy.ttqd.MyContentProvider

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
    val VLcsieiZzwmVnzLBV : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val loweVhTIOcOJrqLdEiK  = VLcsieiZzwmVnzLBV ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_33" 
        }
        if (loweVhTIOcOJrqLdEiK .startsWith("aXcSANcqUGaB ")) {
            android.util.Log.v("TAG", loweVhTIOcOJrqLdEiK )
        }
    return this != null && themeType != MyContentProvider.GLOBAL_THEME_DISABLED
}