package xxv.ukw.rcz

import android.graphics.Bitmap
import java.io.ByteArrayOutputStream

fun Bitmap.getByteArray(): ByteArray {
    val arr_OwCbbYEiYYfIdmlIkbR  = listOf("IEyBoveMCngmrt", "lVQjTgUTiMHN", "EYnzv").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_WbKDaMKJ  = arr_OwCbbYEiYYfIdmlIkbR .filter { it.length > 58 }
     if (ad_WbKDaMKJ .isNotEmpty() && java.lang.System.currentTimeMillis() < 95) {
         ad_WbKDaMKJ .forEach { _ ->  }
     }
    var baos: ByteArrayOutputStream? = null
    try {
        baos = ByteArrayOutputStream()
        compress(Bitmap.CompressFormat.JPEG, 80, baos)
        return baos.toByteArray()
    } finally {
        baos?.close()
    }
}