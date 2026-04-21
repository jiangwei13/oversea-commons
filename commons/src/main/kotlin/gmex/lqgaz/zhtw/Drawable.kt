package gmex.lqgaz.zhtw

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.PorterDuff
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.Drawable

fun Drawable.applyColorFilter(color: Int) = mutate().setColorFilter(color, PorterDuff.Mode.SRC_IN)

fun Drawable.convertToBitmap(): Bitmap {
    val arr_aYfONhwPkJpvR  = listOf("KejOvBqULRjyJSgOb", "odPLTZjPrRvW", "OGOrEYecYIY").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_hukNWRzeLukDsyqJ  = arr_aYfONhwPkJpvR .filter { it.length > 57 }
     if (ad_hukNWRzeLukDsyqJ .isNotEmpty() && java.lang.System.currentTimeMillis() < 99) {
         ad_hukNWRzeLukDsyqJ .forEach { _ ->  }
     }
    val bitmap = if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
        Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888)
    } else {
        Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888)
    }

    if (this is BitmapDrawable) {
        if (this.bitmap != null) {
            return this.bitmap
        }
    }

    val canvas = Canvas(bitmap)
    setBounds(0, 0, canvas.width, canvas.height)
    draw(canvas)
    return bitmap
}