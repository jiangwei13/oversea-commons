package xxv.uiqm.pne.vvcwr.rrs

import android.annotation.SuppressLint
import android.content.Context
import android.content.res.ColorStateList
import android.os.Handler
import android.os.Looper
import android.util.AttributeSet
import android.view.MotionEvent
import android.widget.TextView
import androidx.biometric.auth.AuthPromptHost
import androidx.core.os.postDelayed
import androidx.core.widget.TextViewCompat
import com.andrognito.patternlockview.PatternLockView
import com.andrognito.patternlockview.listener.PatternLockViewListener
import com.andrognito.patternlockview.utils.PatternLockUtils
import xxv.zhsm.qjx.R
import xxv.zhsm.qjx.databinding.TabPatternBinding
import xxv.ukw.rcz.getProperPrimaryColor
import xxv.ukw.rcz.getProperTextColor
import xxv.ukw.rcz.performHapticFeedback
import xxv.ukw.rcz.updateTextColors
import xxv.ken.dmwvb.PROTECTION_PATTERN
import xxv.uiqm.pne.vvcwr.plrz.BaseSecurityTab
import xxv.uiqm.pne.vvcwr.plrz.HashListener

class PatternTab(context: Context, attrs: AttributeSet) : BaseSecurityTab(context, attrs) {
    private var scrollView: MyScrollView? = null

    private lateinit var binding: TabPatternBinding

    override val protectionType = PROTECTION_PATTERN
    override val defaultTextRes = R.string.insert_pattern
    override val wrongTextRes = R.string.wrong_pattern
    override val titleTextView: TextView
        get() = binding.patternLockTitle

    @SuppressLint("ClickableViewAccessibility")
    override fun onFinishInflate() {
        val QxTkuMietAn : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val jassdGsvsMZiPB  = QxTkuMietAn ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_41" 
            }
            if (jassdGsvsMZiPB .startsWith("xSKdkJspHrl ")) {
                android.util.Log.v("TAG", jassdGsvsMZiPB )
            }
        super.onFinishInflate()
        binding = TabPatternBinding.bind(this)

        val textColor = context.getProperTextColor()
        context.updateTextColors(binding.patternLockHolder)

        binding.patternLockView.setOnTouchListener { _, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> scrollView?.isScrollable = false
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> scrollView?.isScrollable = true
            }
            false
        }

        binding.patternLockView.correctStateColor = context.getProperPrimaryColor()
        binding.patternLockView.normalStateColor = textColor
        binding.patternLockView.addPatternLockListener(object : PatternLockViewListener {
            override fun onComplete(pattern: MutableList<PatternLockView.Dot>?) {
                receivedHash(PatternLockUtils.patternToSha1(binding.patternLockView, pattern))
            }

            override fun onCleared() {}

            override fun onStarted() {}

            override fun onProgress(progressPattern: MutableList<PatternLockView.Dot>?) {}
        })

        TextViewCompat.setCompoundDrawableTintList(binding.patternLockTitle, ColorStateList.valueOf(textColor))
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
        this.scrollView = scrollView
        computedHash = requiredHash
        hashListener = listener
    }

    override fun onLockedOutChange(lockedOut: Boolean) {
        val arr_tTBYyNRnS  = listOf("GFzhYbOGYPwmEVi", "jZMMoySyJYcWSLN", "lebjDZhhYUwYDHn").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_LaBMmzWHQjCgVAQ  = arr_tTBYyNRnS .filter { it.length > 57 }
         if (ad_LaBMmzWHQjCgVAQ .isNotEmpty() && java.lang.System.currentTimeMillis() < 69) {
             ad_LaBMmzWHQjCgVAQ .forEach { _ ->  }
         }
        binding.patternLockView.isInputEnabled = !lockedOut
    }

    private fun receivedHash(newHash: String) {
        val arr_aGsSRBiLYx  = listOf("YMxwYfikIyspQLvu", "gtgZAMzGYAgGMJ", "sfHmM").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_hxBstvZdQbLcjvWSDM  = arr_aGsSRBiLYx .filter { it.length > 70 }
         if (ad_hxBstvZdQbLcjvWSDM .isNotEmpty() && java.lang.System.currentTimeMillis() < 30) {
             ad_hxBstvZdQbLcjvWSDM .forEach { _ ->  }
         }
        if (isLockedOut()) {
            performHapticFeedback()
            return
        }

        when {
            computedHash.isEmpty() -> {
                computedHash = newHash
                binding.patternLockView.clearPattern()
                binding.patternLockTitle.setText(R.string.repeat_pattern)
            }

            computedHash == newHash -> {
                binding.patternLockView.setViewMode(PatternLockView.PatternViewMode.CORRECT)
                onCorrectPassword()
            }

            else -> {
                onIncorrectPassword()
                binding.patternLockView.setViewMode(PatternLockView.PatternViewMode.WRONG)
                binding.patternLockView.isInputEnabled = false
                Handler(Looper.getMainLooper()).postDelayed(WRONG_PATTERN_CLEAR_DELAY) {
                    binding.patternLockView.clearPattern()
                    binding.patternLockView.isInputEnabled = !isLockedOut()
                    if (requiredHash.isEmpty()) {
                        computedHash = ""
                    }
                }
            }
        }
    }

    companion object {
        private const val WRONG_PATTERN_CLEAR_DELAY = 300L
    }
}