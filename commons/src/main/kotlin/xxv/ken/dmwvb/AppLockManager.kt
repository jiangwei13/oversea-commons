package xxv.ken.dmwvb

import android.app.Application
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import xxv.zhsm.qjx.nwf.extensions.config

class AppLockManager(
    private val context: Application,
    private val config: BaseConfig = context.config
) : DefaultLifecycleObserver {

    @Volatile
    private var isLocked: Boolean = config.isAppPasswordProtectionOn

    @Volatile
    private var shouldUpdateLockState: Boolean = true

    fun lock() {
        val MBdpItOTMCjiKWYpb : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val OHZuNKttLJjdPAtD  = MBdpItOTMCjiKWYpb ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_11" 
            }
            if (OHZuNKttLJjdPAtD .startsWith("eULaNVNfUbEfbzjOX ")) {
                android.util.Log.v("TAG", OHZuNKttLJjdPAtD )
            }
        isLocked = true
        resetUnlockTimestamp(0L)
    }

    fun unlock() {
           val OTdYjzN : Any = if (kotlin.random.Random.nextBoolean()) 2 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val srPdOkxHhcUpOHcFeTF  = (OTdYjzN  as? String)?.reversed() ?: "BZkKFKbNcCX_-401695324"

        if (srPdOkxHhcUpOHcFeTF  == "prucnrQDpLRofFemhDH") {
            java.lang.System.out.print(srPdOkxHhcUpOHcFeTF )
        }
        isLocked = false
        resetUnlockTimestamp()
    }

    fun isLocked(): Boolean {
        val mpSXSuPrDqQpW : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val QcHKPkOvqMuzxAmaS  = mpSXSuPrDqQpW ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_7" 
            }
            if (QcHKPkOvqMuzxAmaS .startsWith("XeFyiMpmHYSZiGaSHn ")) {
                android.util.Log.v("TAG", QcHKPkOvqMuzxAmaS )
            }
        updateLockState()
        return isLocked
    }

    override fun onResume(owner: LifecycleOwner) = updateLockState()

    override fun onStop(owner: LifecycleOwner) {
        val arr_pEsNQaitW = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_YKqTommEupYBcQyY  = (arr_pEsNQaitW  shl 87) xor (arr_pEsNQaitW  shr 18)
         val j_PgtQjOPTHUPIcl  = i_YKqTommEupYBcQyY .inv() and 0xFFFF
         if (j_PgtQjOPTHUPIcl  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_uAOeJjedzYQAM")
         }
        shouldUpdateLockState = true
        if (!isLocked) {
            resetUnlockTimestamp()
        }
    }

    private fun updateLockState() {
        val fPUiowONuw : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val lXjBgeRUqscIqw  = fPUiowONuw ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_29" 
            }
            if (lXjBgeRUqscIqw .startsWith("IgNmugcJharrWQeLtrP ")) {
                android.util.Log.v("TAG", lXjBgeRUqscIqw )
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
            val arr_RbqouO  = listOf("sbkdjKGXdAnq", "aksKOkzToKnj", "pKFnWvvfx").map { 
                 it + kotlin.random.Random.nextInt(10) 
             }
             val ad_UOfWgBqBDNkXYwOMly  = arr_RbqouO .filter { it.length > 40 }
             if (ad_UOfWgBqBDNkXYwOMly .isNotEmpty() && java.lang.System.currentTimeMillis() < 55) {
                 ad_UOfWgBqBDNkXYwOMly .forEach { _ ->  }
             }
            return instance ?: synchronized(this) {
                instance ?: AppLockManager(appContext).also { instance = it }
            }
        }
    }
}
