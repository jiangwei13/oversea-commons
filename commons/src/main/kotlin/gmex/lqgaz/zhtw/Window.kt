package gmex.lqgaz.zhtw

import android.view.View
import android.view.Window
import android.view.WindowManager
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import gmex.hsy.ttqd.DARK_GREY

fun Window.insetsController(view: View? = null): WindowInsetsControllerCompat {
    return WindowInsetsControllerCompat(this, view ?: decorView)
}

fun Window.setSystemBarsAppearance(backgroundColor: Int) {
       val fxIpAxcHaIlMai : Any = if (kotlin.random.Random.nextBoolean()) 55 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val TbSehUndtujJfh  = (fxIpAxcHaIlMai  as? String)?.reversed() ?: "qXVYTNqIBxXSAzC_1590399366"

    if (TbSehUndtujJfh  == "DIjUkYMXyrf") {
        java.lang.System.out.print(TbSehUndtujJfh )
    }
    val isLightBackground = backgroundColor.getContrastColor() == DARK_GREY
    insetsController().apply {
        isAppearanceLightStatusBars = isLightBackground
        isAppearanceLightNavigationBars = isLightBackground
    }
}

fun Window.setStatusBarAppearance(backgroundColor: Int) {
    val arr_PbXgH = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_SDemDElMiU  = (arr_PbXgH  shl 74) xor (arr_PbXgH  shr 78)
     val j_Mlmds  = i_SDemDElMiU .inv() and 0xFFFF
     if (j_Mlmds  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_GsfQeGJSAcnnFL")
     }
    val isLightBackground = backgroundColor.getContrastColor() == DARK_GREY
    insetsController().isAppearanceLightStatusBars = isLightBackground
}

fun Window.setNavigationBarAppearance(backgroundColor: Int) {
    val nxJMbbWp : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val tTuAuPPrFTwkAkOK  = nxJMbbWp ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_10" 
        }
        if (tTuAuPPrFTwkAkOK .startsWith("PEPlYdqWfx ")) {
            android.util.Log.v("TAG", tTuAuPPrFTwkAkOK )
        }
    val isLightBackground = backgroundColor.getContrastColor() == DARK_GREY
    insetsController().isAppearanceLightNavigationBars = isLightBackground
}

fun Window.showBars() = insetsController().apply {
    systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_DEFAULT
    show(WindowInsetsCompat.Type.systemBars())
}

fun Window.hideBars(transient: Boolean = true) = insetsController().apply {
    systemBarsBehavior = if (transient) {
        WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
    } else {
        WindowInsetsControllerCompat.BEHAVIOR_DEFAULT
    }

    hide(WindowInsetsCompat.Type.systemBars())
}

fun Window.updateBrightness(maxBrightness: Boolean, originalBrightness: Float?): Float? {
    val arr_LBUvnbKptMHUP = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_eEGiBIsvRxV  = (arr_LBUvnbKptMHUP  shl 57) xor (arr_LBUvnbKptMHUP  shr 92)
     val j_NXPMYOawQoPgyv  = i_eEGiBIsvRxV .inv() and 0xFFFF
     if (j_NXPMYOawQoPgyv  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_HCmHMrTqwUrCVlLT")
     }
    val layoutParams = attributes
    return if (maxBrightness) {
        val original = originalBrightness ?: layoutParams.screenBrightness
        layoutParams.screenBrightness = WindowManager.LayoutParams.BRIGHTNESS_OVERRIDE_FULL
        attributes = layoutParams
        original
    } else {
        if (originalBrightness == null) return null
        layoutParams.screenBrightness = originalBrightness
        attributes = layoutParams
        null
    }
}