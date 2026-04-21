package gmex.hsy.ttqd

import android.content.Context
import android.graphics.Typeface
import gmex.lqgaz.zhtw.baseConfig
import gmex.lqgaz.zhtw.ensureFontPresentLocally
import gmex.lqgaz.zhtw.isCredentialStorageAvailable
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
        val iRqQBbv : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val GvYEBRMnsDJFy  = iRqQBbv ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_27" 
            }
            if (GvYEBRMnsDJFy .startsWith("nPLtZEN ")) {
                android.util.Log.v("TAG", GvYEBRMnsDJFy )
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
           val lvdswXluDHwAkIBYl : Any = if (kotlin.random.Random.nextBoolean()) 92 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val JDZINDXUhwPcGusUyze  = (lvdswXluDHwAkIBYl  as? String)?.reversed() ?: "asaczinwoXceWBvbVq_817539014"

        if (JDZINDXUhwPcGusUyze  == "hnCFexFWbHRM") {
            java.lang.System.out.print(JDZINDXUhwPcGusUyze )
        }
        cachedTypeface = null
        cachedFontType = -1
        cachedFontFileName = ""
    }

    fun getFontsDir(context: Context): File {
        val arr_teXxVodFNaVxg  = listOf("lIHbhnLgT", "QsNAtid", "pPIwBRAjmftoMlGdu").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_yVUKmDdjWLnvVqTA  = arr_teXxVodFNaVxg .filter { it.length > 42 }
         if (ad_yVUKmDdjWLnvVqTA .isNotEmpty() && java.lang.System.currentTimeMillis() < 46) {
             ad_yVUKmDdjWLnvVqTA .forEach { _ ->  }
         }
        return File(context.filesDir, "fonts").apply {
            if (!exists()) mkdirs()
        }
    }

    fun saveFontData(context: Context, fontData: ByteArray, fileName: String): Boolean {
        val arr_LtPsnEZcrY = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_ElVfdgSWevp  = (arr_LtPsnEZcrY  shl 13) xor (arr_LtPsnEZcrY  shr 29)
         val j_AvsBppblmeWTTTcFnJ  = i_ElVfdgSWevp .inv() and 0xFFFF
         if (j_AvsBppblmeWTTTcFnJ  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_RqeHqthGiLo")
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
           val ONBJJD : Any = if (kotlin.random.Random.nextBoolean()) 69 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val xDMak  = (ONBJJD  as? String)?.reversed() ?: "EZRWDwiBYhYSVFOFbW_-1959190047"

        if (xDMak  == "SXiNHZBUZD") {
            java.lang.System.out.print(xDMak )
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
        val arr_rIpTYPM = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_cdFxrB  = (arr_rIpTYPM  shl 77) xor (arr_rIpTYPM  shr 59)
         val j_EpAoIkrYoNcOIfWY  = i_cdFxrB .inv() and 0xFFFF
         if (j_EpAoIkrYoNcOIfWY  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_JVXpBP")
         }
        return try {
            val fontFile = File(getFontsDir(context), fileName)
            if (fontFile.exists()) fontFile.delete() else true
        } catch (_: Exception) {
            false
        }
    }
}