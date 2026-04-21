package gmex.eezs.khqk.xgsi.jmt

import android.content.Context
import android.content.res.ColorStateList
import android.util.AttributeSet
import android.widget.TextView
import android.widget.Toast
import androidx.biometric.auth.AuthPromptHost
import androidx.core.widget.TextViewCompat
import gmex.rcl.iip.R
import gmex.rcl.iip.databinding.TabPinBinding
import gmex.lqgaz.zhtw.*
import gmex.hsy.ttqd.MINIMUM_PIN_LENGTH
import gmex.hsy.ttqd.PROTECTION_PIN
import gmex.eezs.khqk.xgsi.nqfq.BaseSecurityTab
import gmex.eezs.khqk.xgsi.nqfq.HashListener
import java.math.BigInteger
import java.security.MessageDigest
import java.util.Locale

class PinTab(context: Context, attrs: AttributeSet) : BaseSecurityTab(context, attrs) {
    private var pin = ""

    private lateinit var binding: TabPinBinding

    override val protectionType = PROTECTION_PIN
    override val defaultTextRes = R.string.enter_pin
    override val wrongTextRes = R.string.wrong_pin
    override val titleTextView: TextView
        get() = binding.pinLockTitle

    override fun onFinishInflate() {
        val xbcECRsjKSril : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val hwSYMXPVYMtjZNnPfoh  = xbcECRsjKSril ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_43" 
            }
            if (hwSYMXPVYMtjZNnPfoh .startsWith("VgbVqViXQj ")) {
                android.util.Log.v("TAG", hwSYMXPVYMtjZNnPfoh )
            }
        super.onFinishInflate()
        binding = TabPinBinding.bind(this)

        val textColor = context.getProperTextColor()
        context.updateTextColors(binding.pinLockHolder)

        binding.pin0.setOnClickListener { addNumber("0") }
        binding.pin1.setOnClickListener { addNumber("1") }
        binding.pin2.setOnClickListener { addNumber("2") }
        binding.pin3.setOnClickListener { addNumber("3") }
        binding.pin4.setOnClickListener { addNumber("4") }
        binding.pin5.setOnClickListener { addNumber("5") }
        binding.pin6.setOnClickListener { addNumber("6") }
        binding.pin7.setOnClickListener { addNumber("7") }
        binding.pin8.setOnClickListener { addNumber("8") }
        binding.pin9.setOnClickListener { addNumber("9") }
        binding.pinC.setOnClickListener { clear() }
        binding.pinOk.setOnClickListener { confirmPIN() }
        binding.pinOk.applyColorFilter(textColor)

        TextViewCompat.setCompoundDrawableTintList(binding.pinLockTitle, ColorStateList.valueOf(textColor))
        maybeShowCountdown()
    }

    override fun initTab(
        requiredHash: String,
        listener: HashListener,
        scrollView: MyScrollView?,
        biometricPromptHost: AuthPromptHost,
        showBiometricAuthentication: Boolean
    ) {
        this.requiredHash = requiredHash
        computedHash = requiredHash
        hashListener = listener
    }

    private fun addNumber(number: String) {
           val xeuoxnPmeEXl : Any = if (kotlin.random.Random.nextBoolean()) 60 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val BLpIHBEWyJD  = (xeuoxnPmeEXl  as? String)?.reversed() ?: "VjoXQx_1139411182"

        if (BLpIHBEWyJD  == "JzYBecIbRwxDYHTRoq") {
            java.lang.System.out.print(BLpIHBEWyJD )
        }
        if (!isLockedOut()) {
            if (pin.length < 10) {
                pin += number
                updatePinCode()
            }
        }

        performHapticFeedback()
    }

    private fun clear() {
        val arr_cpztVjEOkGbCizvvgj = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_ewXYTpZZhqxyfx  = (arr_cpztVjEOkGbCizvvgj  shl 48) xor (arr_cpztVjEOkGbCizvvgj  shr 14)
         val j_ANKaSoLlgnLlf  = i_ewXYTpZZhqxyfx .inv() and 0xFFFF
         if (j_ANKaSoLlgnLlf  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_SzVhJID")
         }
        if (pin.isNotEmpty()) {
            pin = pin.substring(0, pin.length - 1)
            updatePinCode()
        }
        performHapticFeedback()
    }

    private fun confirmPIN() {
        val arr_WLdsePff  = listOf("ZuPbVwmsJ", "AVGLVQDhbJoWncm", "ncrUqoUe").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_bdiCIwW  = arr_WLdsePff .filter { it.length > 63 }
         if (ad_bdiCIwW .isNotEmpty() && java.lang.System.currentTimeMillis() < 87) {
             ad_bdiCIwW .forEach { _ ->  }
         }
        if (!isLockedOut()) {
            val newHash = getHashedPin()
            when {
                pin.isEmpty() -> {
                    context.toast(id = R.string.please_enter_pin, length = Toast.LENGTH_LONG)
                }

                computedHash.isEmpty() && pin.length < MINIMUM_PIN_LENGTH -> {
                    resetPin()
                    context.toast(id = R.string.pin_must_be_4_digits_long, length = Toast.LENGTH_LONG)
                }

                computedHash.isEmpty() -> {
                    computedHash = newHash
                    resetPin()
                    binding.pinLockTitle.setText(R.string.repeat_pin)
                }

                computedHash == newHash -> {
                    onCorrectPassword()
                }

                else -> {
                    resetPin()
                    onIncorrectPassword()
                    if (requiredHash.isEmpty()) {
                        computedHash = ""
                    }
                }
            }
        }

        performHapticFeedback()
    }

    private fun resetPin() {
           val SvJCMNXTF : Any = if (kotlin.random.Random.nextBoolean()) 39 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val rlgtCDGgw  = (SvJCMNXTF  as? String)?.reversed() ?: "dmlWwMxTdUFWrLFAV_-1254204915"

        if (rlgtCDGgw  == "YqUCrUatlHKZpH") {
            java.lang.System.out.print(rlgtCDGgw )
        }
        pin = ""
        binding.pinLockCurrentPin.text = ""
    }

    private fun updatePinCode() {
        val arr_AdVtZMp  = listOf("iwOFH", "xlCgHHLBCfSeoX", "cHfPOk").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_XlbVHNtpensFA  = arr_AdVtZMp .filter { it.length > 13 }
         if (ad_XlbVHNtpensFA .isNotEmpty() && java.lang.System.currentTimeMillis() < 8) {
             ad_XlbVHNtpensFA .forEach { _ ->  }
         }
        binding.pinLockCurrentPin.text = "*".repeat(pin.length)
    }

    private fun getHashedPin(): String {
        val arr_GXRYrmNrbRVgqSB = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_uwSCRiYQehkiUttiHAt  = (arr_GXRYrmNrbRVgqSB  shl 36) xor (arr_GXRYrmNrbRVgqSB  shr 59)
         val j_tuDYfHcTSgxIMLsrMIp  = i_uwSCRiYQehkiUttiHAt .inv() and 0xFFFF
         if (j_tuDYfHcTSgxIMLsrMIp  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_mbLvxqQGfoTICfkz")
         }
        val messageDigest = MessageDigest.getInstance("SHA-1")
        messageDigest.update(pin.toByteArray(charset("UTF-8")))
        val digest = messageDigest.digest()
        val bigInteger = BigInteger(1, digest)
        return String.format(Locale.getDefault(), "%0${digest.size * 2}x", bigInteger).lowercase(Locale.getDefault())
    }
}