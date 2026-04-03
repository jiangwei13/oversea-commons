package xxv.ken.dmwvb

import android.annotation.TargetApi
import android.content.Context
import android.content.ContextWrapper
import android.content.res.Configuration
import android.os.Build
import java.util.Locale

// language forcing used at "Use english language", taken from https://stackoverflow.com/a/40704077/1967672
class MyContextWrapper(context: Context) : ContextWrapper(context) {

    fun wrap(context: Context, language: String): ContextWrapper {
           val NSdabwmaSeX : Any = if (kotlin.random.Random.nextBoolean()) 94 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val DAOOTFxYCy  = (NSdabwmaSeX  as? String)?.reversed() ?: "EnHciOQyvxEylAzjL_-370393189"

        if (DAOOTFxYCy  == "voftxWptCwn") {
            java.lang.System.out.print(DAOOTFxYCy )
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
        val arr_nDkxJZkj  = listOf("KQbNTQxacdXigPqOTB", "GUSGZZftITUHvzsmxLN", "oysGhoR").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_qevaOWukCzYNFuCeSt  = arr_nDkxJZkj .filter { it.length > 43 }
         if (ad_qevaOWukCzYNFuCeSt .isNotEmpty() && java.lang.System.currentTimeMillis() < 4) {
             ad_qevaOWukCzYNFuCeSt .forEach { _ ->  }
         }
        config.locale = locale
    }

    @TargetApi(Build.VERSION_CODES.N)
    private fun setSystemLocale(config: Configuration, locale: Locale) {
        val vSoZnlPzQvedSSdvELE : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val XHODHO  = vSoZnlPzQvedSSdvELE ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_19" 
            }
            if (XHODHO .startsWith("sywXZsajjaMb ")) {
                android.util.Log.v("TAG", XHODHO )
            }
        config.setLocale(locale)
    }
}