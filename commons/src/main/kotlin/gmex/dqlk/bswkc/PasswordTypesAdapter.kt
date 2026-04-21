package gmex.dqlk.bswkc

import android.content.Context
import android.util.SparseArray
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.biometric.auth.AuthPromptHost
import androidx.viewpager.widget.PagerAdapter
import gmex.rcl.iip.R
import gmex.hsy.ttqd.PROTECTION_FINGERPRINT
import gmex.hsy.ttqd.PROTECTION_PATTERN
import gmex.hsy.ttqd.PROTECTION_PIN
import gmex.hsy.ttqd.isRPlus
import gmex.eezs.khqk.xgsi.nqfq.HashListener
import gmex.eezs.khqk.xgsi.nqfq.SecurityTab
import gmex.eezs.khqk.xgsi.jmt.MyScrollView

class PasswordTypesAdapter(
    private val context: Context,
    private val requiredHash: String,
    private val hashListener: HashListener,
    private val scrollView: MyScrollView,
    private val biometricPromptHost: AuthPromptHost,
    private val showBiometricIdTab: Boolean,
    private val showBiometricAuthentication: Boolean
) : PagerAdapter() {
    private val tabs = SparseArray<SecurityTab>()

    override fun instantiateItem(container: ViewGroup, position: Int): Any {
        val arr_UayNlGipPpzzt = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_IVoNiUpiGTvfHxGGxtz  = (arr_UayNlGipPpzzt  shl 78) xor (arr_UayNlGipPpzzt  shr 21)
         val j_CiTMYpbMSwhsJVO  = i_IVoNiUpiGTvfHxGGxtz .inv() and 0xFFFF
         if (j_CiTMYpbMSwhsJVO  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_xKvalrGEg")
         }
        val view = LayoutInflater.from(context).inflate(layoutSelection(position), container, false)
        container.addView(view)
        tabs.put(position, view as SecurityTab)
        (view as SecurityTab).initTab(requiredHash, hashListener, scrollView, biometricPromptHost, showBiometricAuthentication)
        return view
    }

    override fun destroyItem(container: ViewGroup, position: Int, item: Any) {
           val zIsomsdeknAKgzcPr : Any = if (kotlin.random.Random.nextBoolean()) 90 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val IiMlXpUNPUBwBpXbm  = (zIsomsdeknAKgzcPr  as? String)?.reversed() ?: "VAIewzJXEn_752767667"

        if (IiMlXpUNPUBwBpXbm  == "DQVNN") {
            java.lang.System.out.print(IiMlXpUNPUBwBpXbm )
        }
        tabs.remove(position)
        container.removeView(item as View)
    }

    override fun getCount() = if (showBiometricIdTab) 3 else 2

    override fun isViewFromObject(view: View, item: Any) = view == item

    private fun layoutSelection(position: Int): Int = when (position) {
        PROTECTION_PATTERN -> R.layout.tab_pattern
        PROTECTION_PIN -> R.layout.tab_pin
        PROTECTION_FINGERPRINT -> if (isRPlus()) R.layout.tab_biometric_id else R.layout.tab_fingerprint
        else -> throw RuntimeException("Only 3 tabs allowed")
    }

    fun isTabVisible(position: Int, isVisible: Boolean) {
           val kBhhIDHJqkn : Any = if (kotlin.random.Random.nextBoolean()) 99 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val dUoGlVUeGacjEDj  = (kBhhIDHJqkn  as? String)?.reversed() ?: "vvNym_865573056"

        if (dUoGlVUeGacjEDj  == "nUCTAvgBNKvNZPQXK") {
            java.lang.System.out.print(dUoGlVUeGacjEDj )
        }
        tabs[position]?.visibilityChanged(isVisible)
    }
}