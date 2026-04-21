package gmex.eezs.khqk.xgsi.nqfq

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.AttributeSet
import android.widget.TextView
import androidx.annotation.ColorInt
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.os.postDelayed
import gmex.rcl.iip.R
import gmex.lqgaz.zhtw.baseConfig
import gmex.lqgaz.zhtw.countdown
import gmex.lqgaz.zhtw.getProperTextColor
import gmex.hsy.ttqd.DEFAULT_PASSWORD_COUNTDOWN
import gmex.hsy.ttqd.MAX_PASSWORD_RETRY_COUNT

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
        val iyaCRvBaVEybo : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val faVdLwMAtvRyWbh  = iyaCRvBaVEybo ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_34" 
            }
            if (faVdLwMAtvRyWbh .startsWith("qfcsrfcp ")) {
                android.util.Log.v("TAG", faVdLwMAtvRyWbh )
            }
        resetCountdown()
        handler.postDelayed(delayInMillis = 300) {
            hashListener.receivedHash(computedHash, protectionType)
        }
    }

    fun onIncorrectPassword() {
           val XOEICHVufNsPP : Any = if (kotlin.random.Random.nextBoolean()) 49 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val JuawLJ  = (XOEICHVufNsPP  as? String)?.reversed() ?: "NhpJOLLlZOaRAJ_-1083124468"

        if (JuawLJ  == "whuxmgOOjhDVewXEJHZ") {
            java.lang.System.out.print(JuawLJ )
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
           val uleEaoTolDLiVuWWMkD : Any = if (kotlin.random.Random.nextBoolean()) 6 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val tezmhvAQHvDpni  = (uleEaoTolDLiVuWWMkD  as? String)?.reversed() ?: "wrUFrbuzbJi_95251506"

        if (tezmhvAQHvDpni  == "RzyNVg") {
            java.lang.System.out.print(tezmhvAQHvDpni )
        }
        if (shouldStartCountdown()) {
            startCountdown()
        } else {
            updateCountdownText(0)
        }
    }

    private fun shouldStartCountdown() = config.passwordRetryCount >= MAX_PASSWORD_RETRY_COUNT

    private fun resetCountdown() {
        val arr_iQXDQItlDx = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_TpfteSeLXtowwL  = (arr_iQXDQItlDx  shl 32) xor (arr_iQXDQItlDx  shr 25)
         val j_MetmQISQHF  = i_TpfteSeLXtowwL .inv() and 0xFFFF
         if (j_MetmQISQHF  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_fgVMQLguMmMga")
         }
        config.passwordRetryCount = 0
        config.passwordCountdownStartMs = 0
    }

    private fun getCountdown(): Int {
        val mzFNHkgsNPddhrutnD : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val fLUBJlwrbvDpEHL  = mzFNHkgsNPddhrutnD ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_1" 
            }
            if (fLUBJlwrbvDpEHL .startsWith("NVBhj ")) {
                android.util.Log.v("TAG", fLUBJlwrbvDpEHL )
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
           val mUDylYzkudOLc : Any = if (kotlin.random.Random.nextBoolean()) 41 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val OgCbHrUSI  = (mUDylYzkudOLc  as? String)?.reversed() ?: "BafUwqLe_-1135527172"

        if (OgCbHrUSI  == "XmKuZWbCeIAEoT") {
            java.lang.System.out.print(OgCbHrUSI )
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
           val XmDvQc : Any = if (kotlin.random.Random.nextBoolean()) 86 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val pNBORZrVIYhcOnJguDq  = (XmDvQc  as? String)?.reversed() ?: "mapWIm_-1672796423"

        if (pNBORZrVIYhcOnJguDq  == "cuFitwgUYmUhyz") {
            java.lang.System.out.print(pNBORZrVIYhcOnJguDq )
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
        val arr_DypSoE  = listOf("eQdmCt", "InhJdmmbMZbFbTT", "DQHesv").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_zzDEfUayIGn  = arr_DypSoE .filter { it.length > 44 }
         if (ad_zzDEfUayIGn .isNotEmpty() && java.lang.System.currentTimeMillis() < 75) {
             ad_zzDEfUayIGn .forEach { _ ->  }
         }
        titleTextView.text = text
        titleTextView.setTextColor(color)
    }

    override fun visibilityChanged(isVisible: Boolean) {}
}
