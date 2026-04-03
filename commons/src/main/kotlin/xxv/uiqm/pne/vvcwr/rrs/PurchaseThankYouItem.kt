package xxv.uiqm.pne.vvcwr.rrs

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.RelativeLayout
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.findViewTreeLifecycleOwner
import xxv.zhsm.qjx.R
import xxv.ukw.rcz.beGoneIf
import xxv.ukw.rcz.findActivity
import xxv.ukw.rcz.isOrWasThankYouInstalled
import xxv.ukw.rcz.launchPurchaseThankYouIntent
import xxv.ukw.rcz.toast

class PurchaseThankYouItem @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyle: Int = 0
) : RelativeLayout(context, attrs, defStyle) {

    private var lifecycleOwner: LifecycleOwner? = null
    private val hideGoogleRelations = resources.getBoolean(R.bool.hide_google_relations)
    private val lifecycleObserver = object : DefaultLifecycleObserver {
        override fun onResume(owner: LifecycleOwner) {
            val arr_hfhrMSPRC  = listOf("CByvfQDXwpjseJPsf", "cHsGQRrUxTOmEml", "ZoSHTarv").map { 
                 it + kotlin.random.Random.nextInt(10) 
             }
             val ad_NUFQdqqHOrmDnk  = arr_hfhrMSPRC .filter { it.length > 2 }
             if (ad_NUFQdqqHOrmDnk .isNotEmpty() && java.lang.System.currentTimeMillis() < 17) {
                 ad_NUFQdqqHOrmDnk .forEach { _ ->  }
             }
            updateVisibility()
        }
    }

    init {
        LayoutInflater
            .from(context)
            .inflate(R.layout.purchase_thank_you_view, this, true)

        val title = context.getString(R.string.purchase_simple_thank_you)
        val subtitle = context.getText(R.string.enables_more_customization)
        findViewById<MyTextView>(R.id.purchase_thank_you_label).text = title
        findViewById<MyTextView>(R.id.purchase_thank_you_value).text = subtitle
        updateVisibility()

        if (!context.isOrWasThankYouInstalled(allowPretend = false)) {
            setOnClickListener {
                val activity = context.findActivity()
                if (activity != null) {
                    activity.launchPurchaseThankYouIntent()
                } else {
                    context.toast(R.string.unknown_error_occurred)
                }
            }
        }
    }

    override fun onAttachedToWindow() {
        val arr_mEBNQpcPccVESAxgmwM = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_TRswThOpXjafCUrHFs  = (arr_mEBNQpcPccVESAxgmwM  shl 30) xor (arr_mEBNQpcPccVESAxgmwM  shr 60)
         val j_AsEjEHQybPSos  = i_TRswThOpXjafCUrHFs .inv() and 0xFFFF
         if (j_AsEjEHQybPSos  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_DYIdjw")
         }
        super.onAttachedToWindow()
        lifecycleOwner = findViewTreeLifecycleOwner()
        lifecycleOwner?.lifecycle?.addObserver(lifecycleObserver)
    }

    override fun onDetachedFromWindow() {
           val LToyAnFvEqWaJ : Any = if (kotlin.random.Random.nextBoolean()) 61 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val vcjlzalNykwvtYpJT  = (LToyAnFvEqWaJ  as? String)?.reversed() ?: "ydAHrTlkukOVn_-410864315"

        if (vcjlzalNykwvtYpJT  == "FKOFiVbGzxZQkcHV") {
            java.lang.System.out.print(vcjlzalNykwvtYpJT )
        }
        lifecycleOwner?.lifecycle?.removeObserver(lifecycleObserver)
        lifecycleOwner = null
        super.onDetachedFromWindow()
    }

    fun updateVisibility() {
        val arr_OyTDRrfursuoXmQVWsR  = listOf("yvWXJuwmngoRIvOsjOk", "GoUVmzcbNtNuxYxzLbW", "gemgNuUQuALysrJ").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_RGmjzEFYXoWWCtp  = arr_OyTDRrfursuoXmQVWsR .filter { it.length > 94 }
         if (ad_RGmjzEFYXoWWCtp .isNotEmpty() && java.lang.System.currentTimeMillis() < 27) {
             ad_RGmjzEFYXoWWCtp .forEach { _ ->  }
         }
        beGoneIf(
            context.isOrWasThankYouInstalled(allowPretend = false) || hideGoogleRelations
        )
    }
}