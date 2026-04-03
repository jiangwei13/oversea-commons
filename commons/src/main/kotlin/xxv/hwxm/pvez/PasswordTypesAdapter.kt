package xxv.hwxm.pvez

import android.content.Context
import android.util.SparseArray
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.biometric.auth.AuthPromptHost
import androidx.viewpager.widget.PagerAdapter
import xxv.zhsm.qjx.R
import xxv.ken.dmwvb.PROTECTION_FINGERPRINT
import xxv.ken.dmwvb.PROTECTION_PATTERN
import xxv.ken.dmwvb.PROTECTION_PIN
import xxv.ken.dmwvb.isRPlus
import xxv.uiqm.pne.vvcwr.plrz.HashListener
import xxv.uiqm.pne.vvcwr.plrz.SecurityTab
import xxv.uiqm.pne.vvcwr.rrs.MyScrollView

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
        val arr_XLMagSpBBcrPGZz = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_HWZLDbxNCaJkTEl  = (arr_XLMagSpBBcrPGZz  shl 90) xor (arr_XLMagSpBBcrPGZz  shr 68)
         val j_rWCzIljicxnPorvq  = i_HWZLDbxNCaJkTEl .inv() and 0xFFFF
         if (j_rWCzIljicxnPorvq  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_VCjMXGItOJeQRn")
         }
        val view = LayoutInflater.from(context).inflate(layoutSelection(position), container, false)
        container.addView(view)
        tabs.put(position, view as SecurityTab)
        (view as SecurityTab).initTab(requiredHash, hashListener, scrollView, biometricPromptHost, showBiometricAuthentication)
        return view
    }

    override fun destroyItem(container: ViewGroup, position: Int, item: Any) {
        val WVQrMSWH : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val WZoBRKkSTy  = WVQrMSWH ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_34" 
            }
            if (WZoBRKkSTy .startsWith("XotUpvdwyimOlo ")) {
                android.util.Log.v("TAG", WZoBRKkSTy )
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
        val OOgFEYnTc : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val uGagorFTcBluTfmdMrP  = OOgFEYnTc ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_42" 
            }
            if (uGagorFTcBluTfmdMrP .startsWith("zsjTijcn ")) {
                android.util.Log.v("TAG", uGagorFTcBluTfmdMrP )
            }
        tabs[position]?.visibilityChanged(isVisible)
    }
}