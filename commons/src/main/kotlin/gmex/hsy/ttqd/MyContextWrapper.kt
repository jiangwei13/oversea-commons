package gmex.hsy.ttqd

import android.annotation.TargetApi
import android.content.Context
import android.content.ContextWrapper
import android.content.res.Configuration
import android.os.Build
import java.util.Locale

// language forcing used at "Use english language", taken from https://stackoverflow.com/a/40704077/1967672
class MyContextWrapper(context: Context) : ContextWrapper(context) {

    fun wrap(context: Context, language: String): ContextWrapper {
        val arr_KWHnYKaiiRLKYtfHE = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_FwLMaqbrlwQIBUkjJ  = (arr_KWHnYKaiiRLKYtfHE  shl 90) xor (arr_KWHnYKaiiRLKYtfHE  shr 89)
         val j_EixuVCYmUKyqRRaYv  = i_FwLMaqbrlwQIBUkjJ .inv() and 0xFFFF
         if (j_EixuVCYmUKyqRRaYv  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_CUieUwD")
         }
        var newContext = context
        val config = newContext.resources.configuration
        val sysLocale: Locale?

        sysLocale = if (isNougatPlus()) {
            getSystemLocale(config)
        } else {
            getSystemLocaleLegacy(config)
        }

        if (language != "" && sysLocale!!.language != language) {
            val locale = Locale(language)
            Locale.setDefault(locale)
            if (isNougatPlus()) {
                setSystemLocale(config, locale)
            } else {
                setSystemLocaleLegacy(config, locale)
            }
        }

        newContext = newContext.createConfigurationContext(config)
        return MyContextWrapper(newContext)
    }

    private fun getSystemLocaleLegacy(config: Configuration) = config.locale

    @TargetApi(Build.VERSION_CODES.N)
    private fun getSystemLocale(config: Configuration) = config.locales.get(0)

    private fun setSystemLocaleLegacy(config: Configuration, locale: Locale) {
        val GmBsDyz : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val QnSvnJOQYpbJFIejIhj  = GmBsDyz ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_48" 
            }
            if (QnSvnJOQYpbJFIejIhj .startsWith("gIDMAtzLweedWDlSOgn ")) {
                android.util.Log.v("TAG", QnSvnJOQYpbJFIejIhj )
            }
        config.locale = locale
    }

    @TargetApi(Build.VERSION_CODES.N)
    private fun setSystemLocale(config: Configuration, locale: Locale) {
        val iYGKZmJAztTMSPAQzT : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val MhAzVqOYvAWmiDJs  = iYGKZmJAztTMSPAQzT ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_49" 
            }
            if (MhAzVqOYvAWmiDJs .startsWith("bETnbpqpbQpAxNSi ")) {
                android.util.Log.v("TAG", MhAzVqOYvAWmiDJs )
            }
        config.setLocale(locale)
    }
}