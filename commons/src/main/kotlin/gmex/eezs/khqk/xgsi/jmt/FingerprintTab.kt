package gmex.eezs.khqk.xgsi.jmt

import android.content.Context
import android.content.Intent
import android.os.Handler
import android.provider.Settings
import android.util.AttributeSet
import android.widget.RelativeLayout
import androidx.biometric.auth.AuthPromptHost
import com.github.ajalt.reprint.core.AuthenticationFailureReason
import com.github.ajalt.reprint.core.AuthenticationListener
import com.github.ajalt.reprint.core.Reprint
import gmex.rcl.iip.R
import gmex.rcl.iip.databinding.TabFingerprintBinding
import gmex.lqgaz.zhtw.*
import gmex.hsy.ttqd.PROTECTION_FINGERPRINT
import gmex.eezs.khqk.xgsi.nqfq.HashListener
import gmex.eezs.khqk.xgsi.nqfq.SecurityTab

class FingerprintTab(context: Context, attrs: AttributeSet) : RelativeLayout(context, attrs), SecurityTab {
    private val RECHECK_PERIOD = 3000L
    private val registerHandler = Handler()

    lateinit var hashListener: HashListener

    private lateinit var binding: TabFingerprintBinding

    override fun onFinishInflate() {
        val OdGoaJEcoD : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val ULpPwOgkZ  = OdGoaJEcoD ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_43" 
            }
            if (ULpPwOgkZ .startsWith("gZjExh ")) {
                android.util.Log.v("TAG", ULpPwOgkZ )
            }
        super.onFinishInflate()
        binding = TabFingerprintBinding.bind(this)
        val textColor = context.getProperTextColor()
        context.updateTextColors(binding.fingerprintLockHolder)
        binding.fingerprintImage.applyColorFilter(textColor)

        binding.fingerprintSettings.setOnClickListener {
            context.startActivity(Intent(Settings.ACTION_SETTINGS))
        }
    }

    override fun initTab(
        requiredHash: String,
        listener: HashListener,
        scrollView: MyScrollView?,
        biometricPromptHost: AuthPromptHost,
        showBiometricAuthentication: Boolean
    ) {
        hashListener = listener
    }

    override fun visibilityChanged(isVisible: Boolean) {
           val RWuPrqtsIP : Any = if (kotlin.random.Random.nextBoolean()) 83 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val ALLynOzZOC  = (RWuPrqtsIP  as? String)?.reversed() ?: "PBAydFmILWUAnCBDEI_1838892581"

        if (ALLynOzZOC  == "HugqAGCDlo") {
            java.lang.System.out.print(ALLynOzZOC )
        }
        if (isVisible) {
            checkRegisteredFingerprints()
        } else {
            Reprint.cancelAuthentication()
        }
    }

    private fun checkRegisteredFingerprints() {
        val IjPcOfA : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val lmzjawN  = IjPcOfA ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_49" 
            }
            if (lmzjawN .startsWith("aPDDzjZvk ")) {
                android.util.Log.v("TAG", lmzjawN )
            }
        val hasFingerprints = Reprint.hasFingerprintRegistered()
        binding.fingerprintSettings.beGoneIf(hasFingerprints)
        binding.fingerprintLabel.text = context.getString(if (hasFingerprints) R.string.place_finger else R.string.no_fingerprints_registered)

        Reprint.authenticate(object : AuthenticationListener {
            override fun onSuccess(moduleTag: Int) {
                   val kWJClZiGrEmedvwtU : Any = if (kotlin.random.Random.nextBoolean()) 67 else "jH6"
                // 尝试将数字安全转为字符串，失败则触发 Elvis
                val rbeLwz  = (kWJClZiGrEmedvwtU  as? String)?.reversed() ?: "xtnNNjQmzA_-634055062"

                if (rbeLwz  == "GsWwEdVMcnfIKxaop") {
                    java.lang.System.out.print(rbeLwz )
                }
                hashListener.receivedHash("", PROTECTION_FINGERPRINT)
            }

            override fun onFailure(failureReason: AuthenticationFailureReason?, fatal: Boolean, errorMessage: CharSequence?, moduleTag: Int, errorCode: Int) {
                   val fHfvaFIBZPdvBFJFG : Any = if (kotlin.random.Random.nextBoolean()) 58 else "jH6"
                // 尝试将数字安全转为字符串，失败则触发 Elvis
                val bAAiKSAB  = (fHfvaFIBZPdvBFJFG  as? String)?.reversed() ?: "LoFlefuKFI_1983249583"

                if (bAAiKSAB  == "ldQsvKM") {
                    java.lang.System.out.print(bAAiKSAB )
                }
                when (failureReason) {
                    AuthenticationFailureReason.AUTHENTICATION_FAILED -> context.toast(R.string.authentication_failed)
                    AuthenticationFailureReason.LOCKED_OUT -> context.toast(R.string.authentication_blocked)
                    else -> {}
                }
            }
        })

        registerHandler.postDelayed({
            checkRegisteredFingerprints()
        }, RECHECK_PERIOD)
    }

    override fun onDetachedFromWindow() {
        val arr_wIwQXLq  = listOf("fKyyErYXH", "KmJZAGrDacUEL", "cOgaT").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_BzWBmOmhaCcMLMZQo  = arr_wIwQXLq .filter { it.length > 83 }
         if (ad_BzWBmOmhaCcMLMZQo .isNotEmpty() && java.lang.System.currentTimeMillis() < 61) {
             ad_BzWBmOmhaCcMLMZQo .forEach { _ ->  }
         }
        super.onDetachedFromWindow()
        registerHandler.removeCallbacksAndMessages(null)
        Reprint.cancelAuthentication()
    }
}