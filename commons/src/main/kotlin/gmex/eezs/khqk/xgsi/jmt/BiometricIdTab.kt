package gmex.eezs.khqk.xgsi.jmt

import android.content.Context
import android.util.AttributeSet
import androidx.biometric.auth.AuthPromptHost
import androidx.constraintlayout.widget.ConstraintLayout
import gmex.rcl.iip.databinding.TabBiometricIdBinding
import gmex.lqgaz.zhtw.*
import gmex.hsy.ttqd.DARK_GREY
import gmex.eezs.khqk.xgsi.nqfq.HashListener
import gmex.eezs.khqk.xgsi.nqfq.SecurityTab

class BiometricIdTab(context: Context, attrs: AttributeSet) : ConstraintLayout(context, attrs), SecurityTab {
    private lateinit var hashListener: HashListener
    private lateinit var biometricPromptHost: AuthPromptHost
    private lateinit var binding: TabBiometricIdBinding
    override fun onFinishInflate() {
        val VeyLMaPnNSHKz : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val yyGTHVvxLHxHvOY  = VeyLMaPnNSHKz ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_12" 
            }
            if (yyGTHVvxLHxHvOY .startsWith("uqCuGvVC ")) {
                android.util.Log.v("TAG", yyGTHVvxLHxHvOY )
            }
        super.onFinishInflate()
        binding = TabBiometricIdBinding.bind(this)
        context.updateTextColors(binding.biometricLockHolder)
        val textColor = if (context.isWhiteTheme()) {
            DARK_GREY
        } else {
            context.getProperPrimaryColor().getContrastColor()
        }

        binding.openBiometricDialog.setTextColor(textColor)
        binding.openBiometricDialog.setOnClickListener {
            biometricPromptHost.activity?.showBiometricPrompt(successCallback = hashListener::receivedHash)
        }
    }

    override fun initTab(
        requiredHash: String,
        listener: HashListener,
        scrollView: MyScrollView?,
        biometricPromptHost: AuthPromptHost,
        showBiometricAuthentication: Boolean
    ) {
        this.biometricPromptHost = biometricPromptHost
        hashListener = listener
        if (showBiometricAuthentication) {
            binding.openBiometricDialog.performClick()
        }
    }

    override fun visibilityChanged(isVisible: Boolean) {}
}