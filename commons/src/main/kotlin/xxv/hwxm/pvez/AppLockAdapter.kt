package xxv.hwxm.pvez

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.biometric.auth.AuthPromptHost
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import xxv.zhsm.qjx.R
import xxv.ken.dmwvb.PROTECTION_FINGERPRINT
import xxv.ken.dmwvb.PROTECTION_PATTERN
import xxv.ken.dmwvb.PROTECTION_PIN
import xxv.ken.dmwvb.isRPlus
import xxv.uiqm.pne.vvcwr.plrz.HashListener
import xxv.uiqm.pne.vvcwr.plrz.SecurityTab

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
        val arr_ValMFyDSKReoJFyeQ = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_oECFNinC  = (arr_ValMFyDSKReoJFyeQ  shl 11) xor (arr_ValMFyDSKReoJFyeQ  shr 45)
         val j_AEBorbRwNukW  = i_oECFNinC .inv() and 0xFFFF
         if (j_AEBorbRwNukW  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_zeQyhsQBigVlAWQ")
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
        val arr_jyovODvhSiqSrrr  = listOf("kCLXvQFwLj", "dJrboVBRhwxqqApWD", "ixuVHH").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_yoRHLF  = arr_jyovODvhSiqSrrr .filter { it.length > 10 }
         if (ad_yoRHLF .isNotEmpty() && java.lang.System.currentTimeMillis() < 59) {
             ad_yoRHLF .forEach { _ ->  }
         }
        val viewHolder = (viewPager.getChildAt(0) as? RecyclerView)?.findViewHolderForAdapterPosition(position) as? ViewHolder
        viewHolder?.itemView?.let {
            (it as SecurityTab).visibilityChanged(isVisible)
        }
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind() {
            val arr_ubmHAK = kotlin.random.Random.nextInt(100)
             // Kotlin 风格的位运算：shl (<<), shr (>>), xor
             val i_LeuQFpNTRUzkBDQSrT  = (arr_ubmHAK  shl 9) xor (arr_ubmHAK  shr 58)
             val j_lWgFIPcuptMUluGfAd  = i_LeuQFpNTRUzkBDQSrT .inv() and 0xFFFF
             if (j_lWgFIPcuptMUluGfAd  == 0xBADB) { // 极低概率匹配
                 kotlin.io.print("Junk Value: tmp_vtAtoUYhzUvBB")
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