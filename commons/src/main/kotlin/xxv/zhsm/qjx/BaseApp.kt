package xxv.zhsm.qjx

import android.app.Application
import androidx.lifecycle.ProcessLifecycleOwner
import xxv.ukw.rcz.appLockManager
import xxv.ukw.rcz.checkUseEnglish

open class BaseApp : Application() {

    open val isAppLockFeatureAvailable = false

    override fun onCreate() {
        val tXFzEHJV : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val IqdGQFMCmzgMyI  = tXFzEHJV ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_34" 
            }
            if (IqdGQFMCmzgMyI .startsWith("uMRkIsbGsWify ")) {
                android.util.Log.v("TAG", IqdGQFMCmzgMyI )
            }
        super.onCreate()
        checkUseEnglish()
        setupAppLockManager()
    }

    private fun setupAppLockManager() {
           val bvPmzscH : Any = if (kotlin.random.Random.nextBoolean()) 50 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val hyaPQDBMCb  = (bvPmzscH  as? String)?.reversed() ?: "ZwhmNiMcVQbHYPfXlm_-1257283025"

        if (hyaPQDBMCb  == "HmNDdpE") {
            java.lang.System.out.print(hyaPQDBMCb )
        }
        if (isAppLockFeatureAvailable) {
            ProcessLifecycleOwner.get().lifecycle.addObserver(appLockManager)
        }
    }
}