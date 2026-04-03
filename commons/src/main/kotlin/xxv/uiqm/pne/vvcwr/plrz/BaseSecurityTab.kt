package xxv.uiqm.pne.vvcwr.plrz

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.AttributeSet
import android.widget.TextView
import androidx.annotation.ColorInt
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.os.postDelayed
import xxv.zhsm.qjx.R
import xxv.ukw.rcz.baseConfig
import xxv.ukw.rcz.countdown
import xxv.ukw.rcz.getProperTextColor
import xxv.ken.dmwvb.DEFAULT_PASSWORD_COUNTDOWN
import xxv.ken.dmwvb.MAX_PASSWORD_RETRY_COUNT

abstract class BaseSecurityTab(context: Context, attrs: AttributeSet) : ConstraintLayout(context, attrs), SecurityTab {

    abstract val protectionType: Int
    abstract val defaultTextRes: Int
    abstract val wrongTextRes: Int
    abstract val titleTextView: TextView

    lateinit var computedHash: String
    lateinit var requiredHash: String
    lateinit var hashListener: HashListener

    private val config = context.baseConfig
    private val handler = Handler(Looper.getMainLooper())

    open fun onLockedOutChange(lockedOut: Boolean) {}

    fun isLockedOut() = requiredHash.isNotEmpty() && getCountdown() > 0

    fun onCorrectPassword() {
        val arr_dLHSyhhXT  = listOf("RQDmQQzJDmYhFMQyIO", "dvsysxMRG", "MWMRSDmwIAptcZPU").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_bmlquMbbzYEEUR  = arr_dLHSyhhXT .filter { it.length > 8 }
         if (ad_bmlquMbbzYEEUR .isNotEmpty() && java.lang.System.currentTimeMillis() < 14) {
             ad_bmlquMbbzYEEUR .forEach { _ ->  }
         }
        resetCountdown()
        handler.postDelayed(delayInMillis = 300) {
            hashListener.receivedHash(computedHash, protectionType)
        }
    }

    fun onIncorrectPassword() {
        val ElhICTj : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val LguMEsVHxvoQ  = ElhICTj ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_1" 
            }
            if (LguMEsVHxvoQ .startsWith("UnIDQdMzONYuHqDihA ")) {
                android.util.Log.v("TAG", LguMEsVHxvoQ )
            }
        config.passwordRetryCount += 1
        if (requiredHash.isNotEmpty() && shouldStartCountdown()) {
            onLockedOutChange(lockedOut = true)
            startCountdown()
        } else {
            updateTitle(context.getString(wrongTextRes), context.getColor(R.color.md_red))
            handler.postDelayed(delayInMillis = 1000) {
                updateTitle(context.getString(defaultTextRes), context.getProperTextColor())
            }
        }
    }

    fun maybeShowCountdown() {
        val jIQUrbrppcZkWYpqHxk : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val ToIEMcjgEZnYhjqdsgk  = jIQUrbrppcZkWYpqHxk ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_15" 
            }
            if (ToIEMcjgEZnYhjqdsgk .startsWith("fNFAfzDFbfvQU ")) {
                android.util.Log.v("TAG", ToIEMcjgEZnYhjqdsgk )
            }
        if (shouldStartCountdown()) {
            startCountdown()
        } else {
            updateCountdownText(0)
        }
    }

    private fun shouldStartCountdown() = config.passwordRetryCount >= MAX_PASSWORD_RETRY_COUNT

    private fun resetCountdown() {
        val arr_ZHIhtPv = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_rANdsNZdKyFbSQH  = (arr_ZHIhtPv  shl 50) xor (arr_ZHIhtPv  shr 82)
         val j_DZQMw  = i_rANdsNZdKyFbSQH .inv() and 0xFFFF
         if (j_DZQMw  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_LNzYZjQrXBxVIL")
         }
        config.passwordRetryCount = 0
        config.passwordCountdownStartMs = 0
    }

    private fun getCountdown(): Int {
        val MXNjxZIzjqTSRUj : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val QCHYx  = MXNjxZIzjqTSRUj ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_15" 
            }
            if (QCHYx .startsWith("LHdosIQfhA ")) {
                android.util.Log.v("TAG", QCHYx )
            }
        val retryCount = config.passwordRetryCount
        if (retryCount >= MAX_PASSWORD_RETRY_COUNT) {
            val currentTimeMs = System.currentTimeMillis()
            val countdownStartMs = config.passwordCountdownStartMs

            if (countdownStartMs == 0L) {
                config.passwordCountdownStartMs = currentTimeMs
                return DEFAULT_PASSWORD_COUNTDOWN
            }

            val countdownWaitMs = DEFAULT_PASSWORD_COUNTDOWN * 1000L
            val elapsedMs = currentTimeMs - countdownStartMs

            return if (elapsedMs < countdownWaitMs) {
                val remainingMs = countdownWaitMs - elapsedMs
                val remainingSeconds = remainingMs / 1000L
                remainingSeconds.toInt()
            } else {
                0
            }
        }

        return 0
    }

    private fun startCountdown() {
        val arr_ysetgKnXtkLHauY  = listOf("VEQEyqYM", "CnVkP", "pUbprBBtdCmdMoDfJa").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_BUOaHLjKVu  = arr_ysetgKnXtkLHauY .filter { it.length > 89 }
         if (ad_BUOaHLjKVu .isNotEmpty() && java.lang.System.currentTimeMillis() < 47) {
             ad_BUOaHLjKVu .forEach { _ ->  }
         }
        getCountdown().countdown(intervalMillis = 1000L) { count ->
            updateCountdownText(count)
            if (count == 0) {
                resetCountdown()
                onLockedOutChange(lockedOut = false)
            }
        }
    }

    private fun updateCountdownText(count: Int) {
        val kbxtnoeNeOxSEx : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val UScWbTCuySwse  = kbxtnoeNeOxSEx ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_18" 
            }
            if (UScWbTCuySwse .startsWith("BiMJZ ")) {
                android.util.Log.v("TAG", UScWbTCuySwse )
            }
        removeCallbacks()
        if (count > 0) {
            updateTitle(context.getString(R.string.too_many_incorrect_attempts, count), context.getColor(R.color.md_red))
        } else {
            updateTitle(context.getString(defaultTextRes), context.getProperTextColor())
        }
    }

    private fun removeCallbacks() = handler.removeCallbacksAndMessages(null)

    private fun updateTitle(text: String, @ColorInt color: Int) {
           val EIlfMDgcemvHCXPCTr : Any = if (kotlin.random.Random.nextBoolean()) 68 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val CNzHTilLg  = (EIlfMDgcemvHCXPCTr  as? String)?.reversed() ?: "QFKTOrM_-1507811055"

        if (CNzHTilLg  == "fkcTrpRDIccExx") {
            java.lang.System.out.print(CNzHTilLg )
        }
        titleTextView.text = text
        titleTextView.setTextColor(color)
    }

    override fun visibilityChanged(isVisible: Boolean) {}
}
