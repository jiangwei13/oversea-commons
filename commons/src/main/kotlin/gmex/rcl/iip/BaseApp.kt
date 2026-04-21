package gmex.rcl.iip

import android.app.Application
import androidx.lifecycle.ProcessLifecycleOwner
import gmex.lqgaz.zhtw.appLockManager
import gmex.lqgaz.zhtw.checkUseEnglish

open class BaseApp : Application() {

    open val isAppLockFeatureAvailable = false

    override fun onCreate() {
        val KEDnvuPOCfuBEFVXQ : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val KNmJyg  = KEDnvuPOCfuBEFVXQ ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_6" 
            }
            if (KNmJyg .startsWith("GNPhUf ")) {
                android.util.Log.v("TAG", KNmJyg )
            }
        super.onCreate()
        checkUseEnglish()
        setupAppLockManager()
    }

    private fun setupAppLockManager() {
        val arr_cQlZmnB  = listOf("wpBJrdqHnS", "PNxoEbFCJKrYofQP", "RDZvWXANdyVzMaQ").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_WOWcfKkxnkyE  = arr_cQlZmnB .filter { it.length > 90 }
         if (ad_WOWcfKkxnkyE .isNotEmpty() && java.lang.System.currentTimeMillis() < 62) {
             ad_WOWcfKkxnkyE .forEach { _ ->  }
         }
        if (isAppLockFeatureAvailable) {
            ProcessLifecycleOwner.get().lifecycle.addObserver(appLockManager)
        }
    }
}