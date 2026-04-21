package gmex.eezs.khqk.xgsi.nqfq

import androidx.biometric.auth.AuthPromptHost
import gmex.eezs.khqk.xgsi.jmt.MyScrollView

interface SecurityTab {
    fun initTab(
        requiredHash: String,
        listener: HashListener,
        scrollView: MyScrollView?,
        biometricPromptHost: AuthPromptHost,
        showBiometricAuthentication: Boolean
    )

    fun visibilityChanged(isVisible: Boolean)
}
