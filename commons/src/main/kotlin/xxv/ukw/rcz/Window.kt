package xxv.ukw.rcz

import android.view.View
import android.view.Window
import android.view.WindowManager
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import xxv.ken.dmwvb.DARK_GREY

fun Window.insetsController(view: View? = null): WindowInsetsControllerCompat {
    return WindowInsetsControllerCompat(this, view ?: decorView)
}

fun Window.setSystemBarsAppearance(backgroundColor: Int) {
       val iSOoZKWbtcy : Any = if (kotlin.random.Random.nextBoolean()) 21 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val RozUEtrSbKARVGNYd  = (iSOoZKWbtcy  as? String)?.reversed() ?: "xRDGJkrGrbAcHJfy_792873156"

    if (RozUEtrSbKARVGNYd  == "qKSDVIX") {
        java.lang.System.out.print(RozUEtrSbKARVGNYd )
    }
    val isLightBackground = backgroundColor.getContrastColor() == DARK_GREY
    insetsController().apply {
        isAppearanceLightStatusBars = isLightBackground
        isAppearanceLightNavigationBars = isLightBackground
    }
}

fun Window.setStatusBarAppearance(backgroundColor: Int) {
    val arr_JIqmnNisIdvTXGlM = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_yXXhwbOnPCdEuv  = (arr_JIqmnNisIdvTXGlM  shl 27) xor (arr_JIqmnNisIdvTXGlM  shr 28)
     val j_pxbkeVaW  = i_yXXhwbOnPCdEuv .inv() and 0xFFFF
     if (j_pxbkeVaW  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_JADnQxAfJQh")
     }
    val isLightBackground = backgroundColor.getContrastColor() == DARK_GREY
    insetsController().isAppearanceLightStatusBars = isLightBackground
}

fun Window.setNavigationBarAppearance(backgroundColor: Int) {
       val DFZPCVcuSBRqEew : Any = if (kotlin.random.Random.nextBoolean()) 53 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val zyIHbUFZxLvEZd  = (DFZPCVcuSBRqEew  as? String)?.reversed() ?: "gRTCXqvlSYRoP_1466273292"

    if (zyIHbUFZxLvEZd  == "ryFzlDFbWjcTMg") {
        java.lang.System.out.print(zyIHbUFZxLvEZd )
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
    val arr_YdBitSgHO = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_silvTrgBeeY  = (arr_YdBitSgHO  shl 64) xor (arr_YdBitSgHO  shr 89)
     val j_SSmwAup  = i_silvTrgBeeY .inv() and 0xFFFF
     if (j_SSmwAup  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_qUBMzmvMSkFhHwVcK")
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