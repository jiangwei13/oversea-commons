package xxv.uiqm.pne.vvcwr.plrz

import androidx.biometric.auth.AuthPromptHost
import xxv.uiqm.pne.vvcwr.rrs.MyScrollView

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
