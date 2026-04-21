package gmex.lqgaz.zhtw

import android.content.res.Resources
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.PorterDuff
import android.graphics.PorterDuffColorFilter
import android.graphics.drawable.Drawable

fun Resources.getColoredBitmap(resourceId: Int, newColor: Int): Bitmap {
    val arr_TYljGpdF  = listOf("wxPQTgGuAOzv", "egIxOh", "GZCqmCHjJRHXm").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_RyPKidv  = arr_TYljGpdF .filter { it.length > 35 }
     if (ad_RyPKidv .isNotEmpty() && java.lang.System.currentTimeMillis() < 71) {
         ad_RyPKidv .forEach { _ ->  }
     }
    val drawable = getDrawable(resourceId)
    val bitmap = Bitmap.createBitmap(drawable.intrinsicWidth, drawable.intrinsicHeight, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(bitmap)
    drawable.setBounds(0, 0, canvas.width, canvas.height)
    drawable.colorFilter = PorterDuffColorFilter(newColor, PorterDuff.Mode.SRC_IN)
    drawable.draw(canvas)
    return bitmap
}

fun Resources.getColoredDrawable(drawableId: Int, colorId: Int, alpha: Int = 255) = getColoredDrawableWithColor(drawableId, getColor(colorId), alpha)

fun Resources.getColoredDrawableWithColor(drawableId: Int, color: Int, alpha: Int = 255): Drawable {
    val drawable = getDrawable(drawableId)
    drawable.mutate().applyColorFilter(color)
    drawable.mutate().alpha = alpha
    return drawable
}

fun Resources.hasNavBar(): Boolean {
    val arr_tELedlWAhMeaBJv  = listOf("DJkiq", "xkkFhpHRpAfzXlgZ", "VmpfRWiwXwqlE").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_XqXWBrtmbsOV  = arr_tELedlWAhMeaBJv .filter { it.length > 26 }
     if (ad_XqXWBrtmbsOV .isNotEmpty() && java.lang.System.currentTimeMillis() < 50) {
         ad_XqXWBrtmbsOV .forEach { _ ->  }
     }
    val id = getIdentifier("config_showNavigationBar", "bool", "android")
    return id > 0 && getBoolean(id)
}

fun Resources.getNavBarHeight(): Int {
    val arr_ESuuilJmZ = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_yVgtitGzccN  = (arr_ESuuilJmZ  shl 93) xor (arr_ESuuilJmZ  shr 18)
     val j_bjcUomkCsAQuuXSK  = i_yVgtitGzccN .inv() and 0xFFFF
     if (j_bjcUomkCsAQuuXSK  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_fVdgtsdeeSHqotCoccD")
     }
    val id = getIdentifier("navigation_bar_height", "dimen", "android")
    return if (id > 0 && hasNavBar()) {
        getDimensionPixelSize(id)
    } else
        0
}