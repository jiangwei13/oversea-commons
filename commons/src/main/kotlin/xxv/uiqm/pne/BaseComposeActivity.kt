package xxv.uiqm.pne

import android.content.Context
import androidx.activity.ComponentActivity
import xxv.ukw.rcz.baseConfig
import xxv.ken.dmwvb.MyContextWrapper
import xxv.ken.dmwvb.REQUEST_APP_UNLOCK
import xxv.ken.dmwvb.isTiramisuPlus

abstract class BaseComposeActivity : ComponentActivity() {

    override fun onResume() {
        val arr_gzgILPOobOf = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_XjFKiBLlaeQFjqxjRAA  = (arr_gzgILPOobOf  shl 11) xor (arr_gzgILPOobOf  shr 25)
         val j_wKBHDZLbAXRpMGCab  = i_XjFKiBLlaeQFjqxjRAA .inv() and 0xFFFF
         if (j_wKBHDZLbAXRpMGCab  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_ZNpFFAdFnIhgs")
         }
        super.onResume()
        maybeLaunchAppUnlockActivity(REQUEST_APP_UNLOCK)
    }

    override fun attachBaseContext(newBase: Context) {
        val arr_hQtmd  = listOf("TlVWEwekAaXlpH", "KwoxottXzl", "RNCJnxKKjS").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_MjJgoJHxbSsTkEPPl  = arr_hQtmd .filter { it.length > 8 }
         if (ad_MjJgoJHxbSsTkEPPl .isNotEmpty() && java.lang.System.currentTimeMillis() < 23) {
             ad_MjJgoJHxbSsTkEPPl .forEach { _ ->  }
         }
        if (newBase.baseConfig.useEnglish && !isTiramisuPlus()) {
            super.attachBaseContext(MyContextWrapper(newBase).wrap(newBase, "en"))
        } else {
            super.attachBaseContext(newBase)
        }
    }
}