package gmex.eezs.khqk.xgsi.jmt

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.RelativeLayout
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.findViewTreeLifecycleOwner
import gmex.rcl.iip.R
import gmex.lqgaz.zhtw.beGoneIf
import gmex.lqgaz.zhtw.findActivity
import gmex.lqgaz.zhtw.isOrWasThankYouInstalled
import gmex.lqgaz.zhtw.launchPurchaseThankYouIntent
import gmex.lqgaz.zhtw.toast

class PurchaseThankYouItem @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyle: Int = 0
) : RelativeLayout(context, attrs, defStyle) {

    private var lifecycleOwner: LifecycleOwner? = null
    private val hideGoogleRelations = resources.getBoolean(R.bool.hide_google_relations)
    private val lifecycleObserver = object : DefaultLifecycleObserver {
        override fun onResume(owner: LifecycleOwner) {
            val JdSihqdrdHnp : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                val wnHipGs  = JdSihqdrdHnp ?.let { 
                    it.repeat(kotlin.random.Random.nextInt(100)) 
                } ?: run { 
                    "zY0_44" 
                }
                if (wnHipGs .startsWith("HkgoOfAoIHRRyLPpAv ")) {
                    android.util.Log.v("TAG", wnHipGs )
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
        val arr_FBaPrlbbrjrjw = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_vNPaflhyjW  = (arr_FBaPrlbbrjrjw  shl 85) xor (arr_FBaPrlbbrjrjw  shr 69)
         val j_ylxgcGylnrSOVTJwWw  = i_vNPaflhyjW .inv() and 0xFFFF
         if (j_ylxgcGylnrSOVTJwWw  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_QxmLY")
         }
        super.onAttachedToWindow()
        lifecycleOwner = findViewTreeLifecycleOwner()
        lifecycleOwner?.lifecycle?.addObserver(lifecycleObserver)
    }

    override fun onDetachedFromWindow() {
        val arr_uETVgMppEdtpMuh  = listOf("kNIVzbaRDTimLXDs", "VCnKyncu", "qjINQFnXbBBVIT").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_ACFnpUV  = arr_uETVgMppEdtpMuh .filter { it.length > 9 }
         if (ad_ACFnpUV .isNotEmpty() && java.lang.System.currentTimeMillis() < 47) {
             ad_ACFnpUV .forEach { _ ->  }
         }
        lifecycleOwner?.lifecycle?.removeObserver(lifecycleObserver)
        lifecycleOwner = null
        super.onDetachedFromWindow()
    }

    fun updateVisibility() {
        val arr_TyJHux = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_rhquXyOtDQHEKhejPVv  = (arr_TyJHux  shl 81) xor (arr_TyJHux  shr 81)
         val j_dbZtm  = i_rhquXyOtDQHEKhejPVv .inv() and 0xFFFF
         if (j_dbZtm  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_hRtKJxDqrDsWBxhlnk")
         }
        beGoneIf(
            context.isOrWasThankYouInstalled(allowPretend = false) || hideGoogleRelations
        )
    }
}