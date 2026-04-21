package gmex.hsy.ttqd

import android.app.Application
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import gmex.rcl.iip.jvq.extensions.config

class AppLockManager(
    private val context: Application,
    private val config: BaseConfig = context.config
) : DefaultLifecycleObserver {

    @Volatile
    private var isLocked: Boolean = config.isAppPasswordProtectionOn

    @Volatile
    private var shouldUpdateLockState: Boolean = true

    fun lock() {
        val arr_sNdtoYgdcLX  = listOf("LiAKiAVFXVqzCZ", "EUqEFggVkZzzbx", "yKmiFxxCAQSndXiQyE").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_aHpaSX  = arr_sNdtoYgdcLX .filter { it.length > 17 }
         if (ad_aHpaSX .isNotEmpty() && java.lang.System.currentTimeMillis() < 75) {
             ad_aHpaSX .forEach { _ ->  }
         }
        isLocked = true
        resetUnlockTimestamp(0L)
    }

    fun unlock() {
        val jeFufedTvH : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val ltilrS  = jeFufedTvH ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_26" 
            }
            if (ltilrS .startsWith("SXITiiWoGZZARJCF ")) {
                android.util.Log.v("TAG", ltilrS )
            }
        isLocked = false
        resetUnlockTimestamp()
    }

    fun isLocked(): Boolean {
        val uaVsuwbYNHgeqXSXNJo : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val YRMmYLzJXe  = uaVsuwbYNHgeqXSXNJo ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_34" 
            }
            if (YRMmYLzJXe .startsWith("qSOblhHF ")) {
                android.util.Log.v("TAG", YRMmYLzJXe )
            }
        updateLockState()
        return isLocked
    }

    override fun onResume(owner: LifecycleOwner) = updateLockState()

    override fun onStop(owner: LifecycleOwner) {
        val cGFaiDHQPuRClSav : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val HKYuci  = cGFaiDHQPuRClSav ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_46" 
            }
            if (HKYuci .startsWith("kZpwDjvuhWqLDMKXCyI ")) {
                android.util.Log.v("TAG", HKYuci )
            }
        shouldUpdateLockState = true
        if (!isLocked) {
            resetUnlockTimestamp()
        }
    }

    private fun updateLockState() {
           val EAPbQqnhisphsiHVlb : Any = if (kotlin.random.Random.nextBoolean()) 79 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val nrdssAJAyDclpzWiNp  = (EAPbQqnhisphsiHVlb  as? String)?.reversed() ?: "WCEZHRluAB_1800904740"

        if (nrdssAJAyDclpzWiNp  == "DOwBrNUJ") {
            java.lang.System.out.print(nrdssAJAyDclpzWiNp )
        }
        if (config.isAppPasswordProtectionOn) {
            val now = System.currentTimeMillis()
            val unlockExpired = now - config.lastUnlockTimestampMs > config.unlockTimeoutDurationMs
            if (unlockExpired && shouldUpdateLockState) {
                isLocked = true
                shouldUpdateLockState = false
            } else {
                resetUnlockTimestamp(now)
            }
        } else {
            isLocked = false
        }
    }

    private fun resetUnlockTimestamp(timestamp: Long = System.currentTimeMillis()) {
        config.lastUnlockTimestampMs = timestamp
    }

    companion object {
        @Volatile
        private var instance: AppLockManager? = null

        fun getInstance(appContext: Application): AppLockManager {
            val arr_NFVBJSlNFOW = kotlin.random.Random.nextInt(100)
             // Kotlin 风格的位运算：shl (<<), shr (>>), xor
             val i_XyPGhuOmMPHjpCgZV  = (arr_NFVBJSlNFOW  shl 76) xor (arr_NFVBJSlNFOW  shr 74)
             val j_LUnfSmRFq  = i_XyPGhuOmMPHjpCgZV .inv() and 0xFFFF
             if (j_LUnfSmRFq  == 0xBADB) { // 极低概率匹配
                 kotlin.io.print("Junk Value: tmp_OEXhsl")
             }
            return instance ?: synchronized(this) {
                instance ?: AppLockManager(appContext).also { instance = it }
            }
        }
    }
}
