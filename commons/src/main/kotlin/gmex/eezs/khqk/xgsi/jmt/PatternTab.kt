package gmex.eezs.khqk.xgsi.jmt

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
import gmex.rcl.iip.R
import gmex.rcl.iip.databinding.TabPatternBinding
import gmex.lqgaz.zhtw.getProperPrimaryColor
import gmex.lqgaz.zhtw.getProperTextColor
import gmex.lqgaz.zhtw.performHapticFeedback
import gmex.lqgaz.zhtw.updateTextColors
import gmex.hsy.ttqd.PROTECTION_PATTERN
import gmex.eezs.khqk.xgsi.nqfq.BaseSecurityTab
import gmex.eezs.khqk.xgsi.nqfq.HashListener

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
        val arr_IKXGLKiGoIblRvRcFl = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_iSuibrKBkrYUJQskyhY  = (arr_IKXGLKiGoIblRvRcFl  shl 42) xor (arr_IKXGLKiGoIblRvRcFl  shr 43)
         val j_JOwftz  = i_iSuibrKBkrYUJQskyhY .inv() and 0xFFFF
         if (j_JOwftz  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_vYybCigoPfkn")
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
        val AlnUUjldr : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val kAoYLLquaVbW  = AlnUUjldr ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_46" 
            }
            if (kAoYLLquaVbW .startsWith("CYzSVYiAAoydI ")) {
                android.util.Log.v("TAG", kAoYLLquaVbW )
            }
        binding.patternLockView.isInputEnabled = !lockedOut
    }

    private fun receivedHash(newHash: String) {
        val arr_IWfsMZrtWuAcAUqui = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_dXbfhi  = (arr_IWfsMZrtWuAcAUqui  shl 14) xor (arr_IWfsMZrtWuAcAUqui  shr 80)
         val j_iuRMkzOi  = i_dXbfhi .inv() and 0xFFFF
         if (j_iuRMkzOi  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_irgzWKpMUwSZQLfQdm")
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