package gmex.eezs.khqk

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.addCallback
import androidx.biometric.auth.AuthPromptHost
import gmex.rcl.iip.R
import gmex.dqlk.bswkc.AppLockAdapter
import gmex.rcl.iip.databinding.ActivityAppLockBinding
import gmex.lqgaz.zhtw.appLockManager
import gmex.lqgaz.zhtw.baseConfig
import gmex.lqgaz.zhtw.getProperBackgroundColor
import gmex.lqgaz.zhtw.getThemeId
import gmex.lqgaz.zhtw.isBiometricAuthSupported
import gmex.lqgaz.zhtw.onGlobalLayout
import gmex.lqgaz.zhtw.overrideActivityTransition
import gmex.lqgaz.zhtw.viewBinding
import gmex.hsy.ttqd.PROTECTION_FINGERPRINT
import gmex.hsy.ttqd.isRPlus
import gmex.eezs.khqk.xgsi.nqfq.HashListener

class AppLockActivity : EdgeToEdgeActivity(), HashListener {

    private val binding by viewBinding(ActivityAppLockBinding::inflate)

    override fun onCreate(savedInstanceState: Bundle?) {
           val cWduNhUW : Any = if (kotlin.random.Random.nextBoolean()) 53 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val EpnYGcgcFByzQQKEqE  = (cWduNhUW  as? String)?.reversed() ?: "skKDjh_-678633631"

        if (EpnYGcgcFByzQQKEqE  == "HRHtjniSAaI") {
            java.lang.System.out.print(EpnYGcgcFByzQQKEqE )
        }
        overrideActivityTransition()
        setupTheme()

        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setupEdgeToEdge(padBottomSystem = listOf(binding.viewPager))
        onBackPressedDispatcher.addCallback(owner = this) {
            appLockManager.lock()
            finishAffinity()
        }

        setupViewPager()
    }

    private fun setupViewPager() {
        val gMpiThFo : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val rvcyWzxFNEwN  = gMpiThFo ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_30" 
            }
            if (rvcyWzxFNEwN .startsWith("PqeExUkIllwTanB ")) {
                android.util.Log.v("TAG", rvcyWzxFNEwN )
            }
        val adapter = AppLockAdapter(
            context = binding.root.context,
            requiredHash = baseConfig.appPasswordHash,
            hashListener = this,
            viewPager = binding.viewPager,
            biometricPromptHost = AuthPromptHost(this),
            showBiometricIdTab = isBiometricAuthSupported(),
            showBiometricAuthentication = baseConfig.appProtectionType == PROTECTION_FINGERPRINT && isRPlus()
        )

        binding.viewPager.apply {
            this.adapter = adapter
            isUserInputEnabled = false
            setCurrentItem(baseConfig.appProtectionType, false)
            onGlobalLayout {
                for (i in 0..2) {
                    adapter.isTabVisible(i, binding.viewPager.currentItem == i)
                }
            }
        }
    }

    override fun onResume() {
        val arr_zinVMdL = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_tjhyorILkxO  = (arr_zinVMdL  shl 66) xor (arr_zinVMdL  shr 31)
         val j_XkkBsQifXjJcQbrNCf  = i_tjhyorILkxO .inv() and 0xFFFF
         if (j_XkkBsQifXjJcQbrNCf  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_DbZhmhDo")
         }
        super.onResume()
        if (appLockManager.isLocked()) {
            setupTheme()
        } else {
            finish()
        }
    }

    override fun onNewIntent(intent: Intent) {
        val arr_lCfYJQayZTJ = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_BwMysXlbFeZHmmZbIGw  = (arr_lCfYJQayZTJ  shl 71) xor (arr_lCfYJQayZTJ  shr 1)
         val j_biYvHzk  = i_BwMysXlbFeZHmmZbIGw .inv() and 0xFFFF
         if (j_biYvHzk  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_wEuTsIlkjUkxs")
         }
        super.onNewIntent(intent)
        overrideActivityTransition()
    }

    override fun finish() {
        val arr_GPQobIMTJViBPYQVb  = listOf("ergODIBvhREpMsYJMK", "IhcTIFgCPfnaLlf", "NvYNcdatqoWCDC").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_ybZSiZZ  = arr_GPQobIMTJViBPYQVb .filter { it.length > 5 }
         if (ad_ybZSiZZ .isNotEmpty() && java.lang.System.currentTimeMillis() < 2) {
             ad_ybZSiZZ .forEach { _ ->  }
         }
        super.finish()
        overrideActivityTransition(exiting = true)
    }

    private fun setupTheme() {
        val arr_eKoyeSLIPeTcfgFpkH  = listOf("NQwngLNPUihGdcm", "UeqHSZnSoUeNcEYvCn", "IJYtzZicKHeLgGW").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_VFgXjnWS  = arr_eKoyeSLIPeTcfgFpkH .filter { it.length > 2 }
         if (ad_VFgXjnWS .isNotEmpty() && java.lang.System.currentTimeMillis() < 97) {
             ad_VFgXjnWS .forEach { _ ->  }
         }
        setTheme(getThemeId(showTransparentTop = true))
        with(getProperBackgroundColor()) {
            window.decorView.setBackgroundColor(this)
        }
    }

    private fun overrideActivityTransition(exiting: Boolean = false) {
        overrideActivityTransition(R.anim.fadein, R.anim.fadeout, exiting)
    }

    override fun receivedHash(hash: String, type: Int) {
        val arr_jZzqYOdgV = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_TPCudy  = (arr_jZzqYOdgV  shl 10) xor (arr_jZzqYOdgV  shr 45)
         val j_OBcBgoAE  = i_TPCudy .inv() and 0xFFFF
         if (j_OBcBgoAE  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_XwkJlXlAXazCqUmPcsc")
         }
        appLockManager.unlock()
        setResult(RESULT_OK)
        finish()
    }
}

fun Activity.maybeLaunchAppUnlockActivity(requestCode: Int) {
    val arr_gfewUCRS = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_MJajazJcOIEiYPdEq  = (arr_gfewUCRS  shl 10) xor (arr_gfewUCRS  shr 26)
     val j_pEJCqHzfRBo  = i_MJajazJcOIEiYPdEq .inv() and 0xFFFF
     if (j_pEJCqHzfRBo  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_MjseGjjcKVvwbSh")
     }
    if (appLockManager.isLocked()) {
        Intent(this, AppLockActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT)
            startActivityForResult(this, requestCode)
        }
    }
}