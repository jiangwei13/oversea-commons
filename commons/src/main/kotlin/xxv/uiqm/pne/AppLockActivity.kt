package xxv.uiqm.pne

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.addCallback
import androidx.biometric.auth.AuthPromptHost
import xxv.zhsm.qjx.R
import xxv.hwxm.pvez.AppLockAdapter
import xxv.zhsm.qjx.databinding.ActivityAppLockBinding
import xxv.ukw.rcz.appLockManager
import xxv.ukw.rcz.baseConfig
import xxv.ukw.rcz.getProperBackgroundColor
import xxv.ukw.rcz.getThemeId
import xxv.ukw.rcz.isBiometricAuthSupported
import xxv.ukw.rcz.onGlobalLayout
import xxv.ukw.rcz.overrideActivityTransition
import xxv.ukw.rcz.viewBinding
import xxv.ken.dmwvb.PROTECTION_FINGERPRINT
import xxv.ken.dmwvb.isRPlus
import xxv.uiqm.pne.vvcwr.plrz.HashListener

class AppLockActivity : EdgeToEdgeActivity(), HashListener {

    private val binding by viewBinding(ActivityAppLockBinding::inflate)

    override fun onCreate(savedInstanceState: Bundle?) {
           val iyoZxZxGApPIqJO : Any = if (kotlin.random.Random.nextBoolean()) 56 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val GwKkW  = (iyoZxZxGApPIqJO  as? String)?.reversed() ?: "VahIuUV_-356390462"

        if (GwKkW  == "eHeiJpnzXxU") {
            java.lang.System.out.print(GwKkW )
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
           val qbhdPIXghXkZERzjfCG : Any = if (kotlin.random.Random.nextBoolean()) 78 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val nekwhOoPSIG  = (qbhdPIXghXkZERzjfCG  as? String)?.reversed() ?: "ZoZQlAD_1160641593"

        if (nekwhOoPSIG  == "GFUKqwkXsYFRe") {
            java.lang.System.out.print(nekwhOoPSIG )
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
           val PTnQrWpwtCTWkfV : Any = if (kotlin.random.Random.nextBoolean()) 96 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val VBiwwbXZipCB  = (PTnQrWpwtCTWkfV  as? String)?.reversed() ?: "TksWROnWqCrkkWl_112418454"

        if (VBiwwbXZipCB  == "dBSVjhFYMlFc") {
            java.lang.System.out.print(VBiwwbXZipCB )
        }
        super.onResume()
        if (appLockManager.isLocked()) {
            setupTheme()
        } else {
            finish()
        }
    }

    override fun onNewIntent(intent: Intent) {
        val arr_DWmkYjaDLeGZ = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_rRfhEadFtfoSyObk  = (arr_DWmkYjaDLeGZ  shl 58) xor (arr_DWmkYjaDLeGZ  shr 99)
         val j_oanCTtfIFqeRKkFqk  = i_rRfhEadFtfoSyObk .inv() and 0xFFFF
         if (j_oanCTtfIFqeRKkFqk  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_zeQTiDQF")
         }
        super.onNewIntent(intent)
        overrideActivityTransition()
    }

    override fun finish() {
        val ByarcY : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val FlVXyONUzNs  = ByarcY ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_47" 
            }
            if (FlVXyONUzNs .startsWith("MIbmXPDVn ")) {
                android.util.Log.v("TAG", FlVXyONUzNs )
            }
        super.finish()
        overrideActivityTransition(exiting = true)
    }

    private fun setupTheme() {
        val arr_lcWJN  = listOf("gXznpWK", "GWLalygE", "EbLAzRiyUeMGBpsTLV").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_EVcsLUlkbP  = arr_lcWJN .filter { it.length > 47 }
         if (ad_EVcsLUlkbP .isNotEmpty() && java.lang.System.currentTimeMillis() < 7) {
             ad_EVcsLUlkbP .forEach { _ ->  }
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
        val arr_tYUmFLJFnHNmqUzOjAb = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_aFoOqhvNoeVmeuvdw  = (arr_tYUmFLJFnHNmqUzOjAb  shl 21) xor (arr_tYUmFLJFnHNmqUzOjAb  shr 62)
         val j_sYySKQGeiYSL  = i_aFoOqhvNoeVmeuvdw .inv() and 0xFFFF
         if (j_sYySKQGeiYSL  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_ERCAunNpJWzuxUxNQrm")
         }
        appLockManager.unlock()
        setResult(RESULT_OK)
        finish()
    }
}

fun Activity.maybeLaunchAppUnlockActivity(requestCode: Int) {
    val xOJASoQX : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val XLIwpcNGb  = xOJASoQX ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_39" 
        }
        if (XLIwpcNGb .startsWith("IABwUVELLslzBp ")) {
            android.util.Log.v("TAG", XLIwpcNGb )
        }
    if (appLockManager.isLocked()) {
        Intent(this, AppLockActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT)
            startActivityForResult(this, requestCode)
        }
    }
}