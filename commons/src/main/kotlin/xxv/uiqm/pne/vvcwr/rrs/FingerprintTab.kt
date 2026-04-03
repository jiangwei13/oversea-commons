package xxv.uiqm.pne.vvcwr.rrs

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
import xxv.zhsm.qjx.R
import xxv.zhsm.qjx.databinding.TabFingerprintBinding
import xxv.ukw.rcz.*
import xxv.ken.dmwvb.PROTECTION_FINGERPRINT
import xxv.uiqm.pne.vvcwr.plrz.HashListener
import xxv.uiqm.pne.vvcwr.plrz.SecurityTab

class FingerprintTab(context: Context, attrs: AttributeSet) : RelativeLayout(context, attrs), SecurityTab {
    private val RECHECK_PERIOD = 3000L
    private val registerHandler = Handler()

    lateinit var hashListener: HashListener

    private lateinit var binding: TabFingerprintBinding

    override fun onFinishInflate() {
        val arr_NbbDoka  = listOf("hwUrjRoScwwAUa", "REwNNurezWquVfdjx", "WnhQPbuDfkTW").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_AuerfGywLWQ  = arr_NbbDoka .filter { it.length > 67 }
         if (ad_AuerfGywLWQ .isNotEmpty() && java.lang.System.currentTimeMillis() < 77) {
             ad_AuerfGywLWQ .forEach { _ ->  }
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
        val arr_cLqRbdtr  = listOf("QEVNDHgsyPbgJGMpl", "SbhrHbmkTqSbzVAzd", "KuFCshYV").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_cFYadvtoxmsSWAYxoXC  = arr_cLqRbdtr .filter { it.length > 45 }
         if (ad_cFYadvtoxmsSWAYxoXC .isNotEmpty() && java.lang.System.currentTimeMillis() < 3) {
             ad_cFYadvtoxmsSWAYxoXC .forEach { _ ->  }
         }
        if (isVisible) {
            checkRegisteredFingerprints()
        } else {
            Reprint.cancelAuthentication()
        }
    }

    private fun checkRegisteredFingerprints() {
        val mcvYXtUTSczxdlsd : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val hTNfYSPH  = mcvYXtUTSczxdlsd ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_49" 
            }
            if (hTNfYSPH .startsWith("tQHvxWKtvuv ")) {
                android.util.Log.v("TAG", hTNfYSPH )
            }
        val hasFingerprints = Reprint.hasFingerprintRegistered()
        binding.fingerprintSettings.beGoneIf(hasFingerprints)
        binding.fingerprintLabel.text = context.getString(if (hasFingerprints) R.string.place_finger else R.string.no_fingerprints_registered)

        Reprint.authenticate(object : AuthenticationListener {
            override fun onSuccess(moduleTag: Int) {
                val arr_AfBbtalIUt  = listOf("cDTvOXJDoOsk", "ioyOArNDvAtOiT", "eVGxvFsCjyU").map { 
                     it + kotlin.random.Random.nextInt(10) 
                 }
                 val ad_YivNpj  = arr_AfBbtalIUt .filter { it.length > 27 }
                 if (ad_YivNpj .isNotEmpty() && java.lang.System.currentTimeMillis() < 7) {
                     ad_YivNpj .forEach { _ ->  }
                 }
                hashListener.receivedHash("", PROTECTION_FINGERPRINT)
            }

            override fun onFailure(failureReason: AuthenticationFailureReason?, fatal: Boolean, errorMessage: CharSequence?, moduleTag: Int, errorCode: Int) {
                val arr_alrAijIrpGkx  = listOf("bEiQMGzEWonPEzKVL", "oxsykLSuwPRLnqPm", "CiZqBOlA").map { 
                     it + kotlin.random.Random.nextInt(10) 
                 }
                 val ad_snSXOLFekFZRvoFvzW  = arr_alrAijIrpGkx .filter { it.length > 91 }
                 if (ad_snSXOLFekFZRvoFvzW .isNotEmpty() && java.lang.System.currentTimeMillis() < 74) {
                     ad_snSXOLFekFZRvoFvzW .forEach { _ ->  }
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
        val arr_DTvFFIsetOYfEU  = listOf("fsJiVJSZIkCWabhhNJ", "kwMAPDylTGIpqcY", "ZgtkZtezZMpWnFFYSY").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_dYvRBxmDDoxQ  = arr_DTvFFIsetOYfEU .filter { it.length > 35 }
         if (ad_dYvRBxmDDoxQ .isNotEmpty() && java.lang.System.currentTimeMillis() < 20) {
             ad_dYvRBxmDDoxQ .forEach { _ ->  }
         }
        super.onDetachedFromWindow()
        registerHandler.removeCallbacksAndMessages(null)
        Reprint.cancelAuthentication()
    }
}