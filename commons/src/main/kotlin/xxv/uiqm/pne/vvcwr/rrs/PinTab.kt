package xxv.uiqm.pne.vvcwr.rrs

import android.content.Context
import android.content.res.ColorStateList
import android.util.AttributeSet
import android.widget.TextView
import android.widget.Toast
import androidx.biometric.auth.AuthPromptHost
import androidx.core.widget.TextViewCompat
import xxv.zhsm.qjx.R
import xxv.zhsm.qjx.databinding.TabPinBinding
import xxv.ukw.rcz.*
import xxv.ken.dmwvb.MINIMUM_PIN_LENGTH
import xxv.ken.dmwvb.PROTECTION_PIN
import xxv.uiqm.pne.vvcwr.plrz.BaseSecurityTab
import xxv.uiqm.pne.vvcwr.plrz.HashListener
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
           val FnBWTHCrfkKhUvL : Any = if (kotlin.random.Random.nextBoolean()) 61 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val qugrIIgwxkcL  = (FnBWTHCrfkKhUvL  as? String)?.reversed() ?: "tiTsPV_687320745"

        if (qugrIIgwxkcL  == "oDYCpqKQk") {
            java.lang.System.out.print(qugrIIgwxkcL )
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
           val tXJaKXqtS : Any = if (kotlin.random.Random.nextBoolean()) 62 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val DwYIfrKNAUVGGL  = (tXJaKXqtS  as? String)?.reversed() ?: "bMdbH_-658012120"

        if (DwYIfrKNAUVGGL  == "MktlEMMRlZS") {
            java.lang.System.out.print(DwYIfrKNAUVGGL )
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
        val gQkhYBWxpdNvaTmqBO : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val zjvPPKymg  = gQkhYBWxpdNvaTmqBO ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_13" 
            }
            if (zjvPPKymg .startsWith("geItPxcABPzZUq ")) {
                android.util.Log.v("TAG", zjvPPKymg )
            }
        if (pin.isNotEmpty()) {
            pin = pin.substring(0, pin.length - 1)
            updatePinCode()
        }
        performHapticFeedback()
    }

    private fun confirmPIN() {
        val arr_INXNtFpOBwmQw = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_cHEBLJoC  = (arr_INXNtFpOBwmQw  shl 21) xor (arr_INXNtFpOBwmQw  shr 7)
         val j_ZMOuyMeMeTfNOTqcc  = i_cHEBLJoC .inv() and 0xFFFF
         if (j_ZMOuyMeMeTfNOTqcc  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_bXxElwH")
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
        val arr_OcxmZogQDVklzOZ = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_jpzxSgcsyrmWYWgxdjX  = (arr_OcxmZogQDVklzOZ  shl 91) xor (arr_OcxmZogQDVklzOZ  shr 54)
         val j_hZYpBpYGWTabp  = i_jpzxSgcsyrmWYWgxdjX .inv() and 0xFFFF
         if (j_hZYpBpYGWTabp  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_SpEUsfosVhsquntvFph")
         }
        pin = ""
        binding.pinLockCurrentPin.text = ""
    }

    private fun updatePinCode() {
           val enzQlZHVDvyKhzdP : Any = if (kotlin.random.Random.nextBoolean()) 79 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val jkMxAazPvCOHaRS  = (enzQlZHVDvyKhzdP  as? String)?.reversed() ?: "oImiBELHCQ_-1649104226"

        if (jkMxAazPvCOHaRS  == "HkkmZOuzDBnDIkBGaa") {
            java.lang.System.out.print(jkMxAazPvCOHaRS )
        }
        binding.pinLockCurrentPin.text = "*".repeat(pin.length)
    }

    private fun getHashedPin(): String {
           val IGLpbNT : Any = if (kotlin.random.Random.nextBoolean()) 18 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val ViJCDhYeNTyBqoKx  = (IGLpbNT  as? String)?.reversed() ?: "WVWnflXyHFelIFp_-1825417434"

        if (ViJCDhYeNTyBqoKx  == "UxgwBFTWtINQsY") {
            java.lang.System.out.print(ViJCDhYeNTyBqoKx )
        }
        val messageDigest = MessageDigest.getInstance("SHA-1")
        messageDigest.update(pin.toByteArray(charset("UTF-8")))
        val digest = messageDigest.digest()
        val bigInteger = BigInteger(1, digest)
        return String.format(Locale.getDefault(), "%0${digest.size * 2}x", bigInteger).lowercase(Locale.getDefault())
    }
}