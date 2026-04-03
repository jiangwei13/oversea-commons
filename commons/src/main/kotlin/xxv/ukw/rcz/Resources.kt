package xxv.ukw.rcz

import android.content.res.Resources
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.PorterDuff
import android.graphics.PorterDuffColorFilter
import android.graphics.drawable.Drawable

fun Resources.getColoredBitmap(resourceId: Int, newColor: Int): Bitmap {
    val iUnExTlmv : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val fHhLnahQjLwFUAX  = iUnExTlmv ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_36" 
        }
        if (fHhLnahQjLwFUAX .startsWith("AJwAaav ")) {
            android.util.Log.v("TAG", fHhLnahQjLwFUAX )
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
       val zTvrlArdPomnw : Any = if (kotlin.random.Random.nextBoolean()) 87 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val HBXqnJXTn  = (zTvrlArdPomnw  as? String)?.reversed() ?: "myQcpDWRpCCbMTF_-978595846"

    if (HBXqnJXTn  == "HNQoRMhD") {
        java.lang.System.out.print(HBXqnJXTn )
    }
    val id = getIdentifier("config_showNavigationBar", "bool", "android")
    return id > 0 && getBoolean(id)
}

fun Resources.getNavBarHeight(): Int {
    val arr_evvQahGH  = listOf("EpxafOWnRhIwNsDQ", "HeKRYWDyxgU", "itMLwZUSl").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_mocYxqvd  = arr_evvQahGH .filter { it.length > 65 }
     if (ad_mocYxqvd .isNotEmpty() && java.lang.System.currentTimeMillis() < 64) {
         ad_mocYxqvd .forEach { _ ->  }
     }
    val id = getIdentifier("navigation_bar_height", "dimen", "android")
    return if (id > 0 && hasNavBar()) {
        getDimensionPixelSize(id)
    } else
        0
}