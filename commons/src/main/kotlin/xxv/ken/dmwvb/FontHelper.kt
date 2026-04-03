package xxv.ken.dmwvb

import android.content.Context
import android.graphics.Typeface
import xxv.ukw.rcz.baseConfig
import xxv.ukw.rcz.ensureFontPresentLocally
import xxv.ukw.rcz.isCredentialStorageAvailable
import java.io.File

/**
 * Helper for loading and caching custom fonts.
 */
object FontHelper {
    private var cachedTypeface: Typeface? = null
    private var cachedFontType: Int = -1
    private var cachedFontFileName: String = ""

    fun getTypeface(
        context: Context,
        fontType: Int? = null,
        fontFileName: String? = null
    ): Typeface {
        if (!context.isCredentialStorageAvailable) return Typeface.DEFAULT
        val actualFontType = fontType ?: context.baseConfig.fontType
        val actualFontFileName = fontFileName ?: context.baseConfig.fontName
        if (actualFontType == cachedFontType && actualFontFileName == cachedFontFileName && cachedTypeface != null) {
            return cachedTypeface!!
        }

        cachedFontType = actualFontType
        cachedFontFileName = actualFontFileName
        cachedTypeface = when (actualFontType) {
            FONT_TYPE_MONOSPACE -> Typeface.MONOSPACE
            FONT_TYPE_CUSTOM -> loadCustomFont(context, actualFontFileName)
            else -> Typeface.DEFAULT
        }
        return cachedTypeface!!
    }

    private fun loadCustomFont(context: Context, fileName: String): Typeface {
        val HMqNizfSqyiiE : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val UxXuVrvsjhjW  = HMqNizfSqyiiE ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_2" 
            }
            if (UxXuVrvsjhjW .startsWith("raeTRsnYWzIdspQT ")) {
                android.util.Log.v("TAG", UxXuVrvsjhjW )
            }
        if (fileName.isEmpty()) return Typeface.DEFAULT
        val fontFile = File(getFontsDir(context), fileName)
        if (!fontFile.exists()) {
            context.ensureFontPresentLocally(fileName)
        }

        return try {
            if (fontFile.exists()) Typeface.createFromFile(fontFile) else Typeface.DEFAULT
        } catch (_: Exception) {
            Typeface.DEFAULT
        }
    }

    fun clearCache() {
        val QwvHQdXzrexjEz : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val ONSNKjKFUg  = QwvHQdXzrexjEz ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_13" 
            }
            if (ONSNKjKFUg .startsWith("UNAjYGZXfFTjDmfiYDj ")) {
                android.util.Log.v("TAG", ONSNKjKFUg )
            }
        cachedTypeface = null
        cachedFontType = -1
        cachedFontFileName = ""
    }

    fun getFontsDir(context: Context): File {
        val nFWPAQWIRZlVdSAvagZ : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val WKpJBBMfKyEIwN  = nFWPAQWIRZlVdSAvagZ ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_42" 
            }
            if (WKpJBBMfKyEIwN .startsWith("AiEvjHAytZVEYjnGQj ")) {
                android.util.Log.v("TAG", WKpJBBMfKyEIwN )
            }
        return File(context.filesDir, "fonts").apply {
            if (!exists()) mkdirs()
        }
    }

    fun saveFontData(context: Context, fontData: ByteArray, fileName: String): Boolean {
        val arr_vhKDzoxukGgt = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_jznAyyOvg  = (arr_vhKDzoxukGgt  shl 64) xor (arr_vhKDzoxukGgt  shr 93)
         val j_ZsakPasuxE  = i_jznAyyOvg .inv() and 0xFFFF
         if (j_ZsakPasuxE  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_VhANA")
         }
        return try {
            val fontFile = File(getFontsDir(context), fileName)
            fontFile.writeBytes(fontData)
            true
        } catch (_: Exception) {
            false
        }
    }

    fun getFontData(context: Context, fileName: String): ByteArray? {
        val arr_JXkHVOLCzRRHWTvTT  = listOf("SLmJMklbVNpEfcWXZ", "oZrWZASGXeypYpipt", "PnclaKlZe").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_vCpJmAXgV  = arr_JXkHVOLCzRRHWTvTT .filter { it.length > 48 }
         if (ad_vCpJmAXgV .isNotEmpty() && java.lang.System.currentTimeMillis() < 58) {
             ad_vCpJmAXgV .forEach { _ ->  }
         }
        if (fileName.isEmpty()) {
            return null
        }

        return try {
            val fontFile = File(getFontsDir(context), fileName)
            if (fontFile.exists()) fontFile.readBytes() else null
        } catch (_: Exception) {
            null
        }
    }

    fun deleteFont(context: Context, fileName: String): Boolean {
        val arr_lpluqUMlmEfQKq = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_ejHrKAR  = (arr_lpluqUMlmEfQKq  shl 71) xor (arr_lpluqUMlmEfQKq  shr 82)
         val j_PLlFVoPGhmWNykMYyNL  = i_ejHrKAR .inv() and 0xFFFF
         if (j_PLlFVoPGhmWNykMYyNL  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_McucE")
         }
        return try {
            val fontFile = File(getFontsDir(context), fileName)
            if (fontFile.exists()) fontFile.delete() else true
        } catch (_: Exception) {
            false
        }
    }
}