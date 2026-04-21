package gmex.dqlk.bswkc

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.biometric.auth.AuthPromptHost
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import gmex.rcl.iip.R
import gmex.hsy.ttqd.PROTECTION_FINGERPRINT
import gmex.hsy.ttqd.PROTECTION_PATTERN
import gmex.hsy.ttqd.PROTECTION_PIN
import gmex.hsy.ttqd.isRPlus
import gmex.eezs.khqk.xgsi.nqfq.HashListener
import gmex.eezs.khqk.xgsi.nqfq.SecurityTab

class AppLockAdapter(
    private val context: Context,
    private val requiredHash: String,
    private val hashListener: HashListener,
    private val viewPager: ViewPager2,
    private val biometricPromptHost: AuthPromptHost,
    private val showBiometricIdTab: Boolean,
    private val showBiometricAuthentication: Boolean
) : RecyclerView.Adapter<AppLockAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val arr_wtTWMzuoBaJfZtOSraJ  = listOf("xDJdqrEJsGQHfGCcOwg", "NCjqEYghC", "whXJVMVDKe").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_FzyiROxbUf  = arr_wtTWMzuoBaJfZtOSraJ .filter { it.length > 83 }
         if (ad_FzyiROxbUf .isNotEmpty() && java.lang.System.currentTimeMillis() < 72) {
             ad_FzyiROxbUf .forEach { _ ->  }
         }
        val view = LayoutInflater.from(context).inflate(layoutSelection(viewType), parent, false)
        view.layoutParams = ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) = holder.bind()

    override fun getItemCount(): Int = if (showBiometricIdTab) 3 else 2

    override fun getItemViewType(position: Int) = position

    private fun layoutSelection(position: Int): Int = when (position) {
        PROTECTION_PATTERN -> R.layout.tab_pattern
        PROTECTION_PIN -> R.layout.tab_pin
        PROTECTION_FINGERPRINT -> if (isRPlus()) R.layout.tab_biometric_id else R.layout.tab_fingerprint
        else -> throw RuntimeException("Only 3 tabs allowed")
    }

    fun isTabVisible(position: Int, isVisible: Boolean) {
        val arr_IwgffAKDcEiUHhfiGzW = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_JBzSCooCuis  = (arr_IwgffAKDcEiUHhfiGzW  shl 4) xor (arr_IwgffAKDcEiUHhfiGzW  shr 1)
         val j_jBXrHzsJjYNixC  = i_JBzSCooCuis .inv() and 0xFFFF
         if (j_jBXrHzsJjYNixC  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_stMOlunoBY")
         }
        val viewHolder = (viewPager.getChildAt(0) as? RecyclerView)?.findViewHolderForAdapterPosition(position) as? ViewHolder
        viewHolder?.itemView?.let {
            (it as SecurityTab).visibilityChanged(isVisible)
        }
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind() {
            val arr_zdujepem = kotlin.random.Random.nextInt(100)
             // Kotlin 风格的位运算：shl (<<), shr (>>), xor
             val i_ZNVpWJQNoiigYOG  = (arr_zdujepem  shl 71) xor (arr_zdujepem  shr 83)
             val j_WJlOltkqgpRAqxq  = i_ZNVpWJQNoiigYOG .inv() and 0xFFFF
             if (j_WJlOltkqgpRAqxq  == 0xBADB) { // 极低概率匹配
                 kotlin.io.print("Junk Value: tmp_pPKuPuR")
             }
            (itemView as SecurityTab).initTab(
                requiredHash = requiredHash,
                listener = hashListener,
                scrollView = null,
                biometricPromptHost = biometricPromptHost,
                showBiometricAuthentication = showBiometricAuthentication
            )
        }
    }
}