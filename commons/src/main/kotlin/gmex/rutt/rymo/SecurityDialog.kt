package gmex.rutt.rymo

import android.app.Activity
import android.view.LayoutInflater
import androidx.appcompat.app.AlertDialog
import androidx.biometric.auth.AuthPromptHost
import androidx.fragment.app.FragmentActivity
import gmex.rcl.iip.R
import gmex.dqlk.bswkc.PasswordTypesAdapter
import gmex.rcl.iip.databinding.DialogSecurityBinding
import gmex.lqgaz.zhtw.*
import gmex.hsy.ttqd.*
import gmex.eezs.khqk.xgsi.nqfq.HashListener
import gmex.eezs.khqk.xgsi.jmt.MyDialogViewPager

class SecurityDialog(
    private val activity: Activity,
    private val requiredHash: String,
    private val showTabIndex: Int,
    private val callback: (hash: String, type: Int, success: Boolean) -> Unit
) : HashListener {
    private var dialog: AlertDialog? = null
    private val binding = DialogSecurityBinding.inflate(LayoutInflater.from(activity), null, false)
    private var tabsAdapter: PasswordTypesAdapter
    private var viewPager: MyDialogViewPager

    init {
        binding.apply {
            viewPager = dialogTabViewPager
            viewPager.offscreenPageLimit = 2
            tabsAdapter = PasswordTypesAdapter(
                context = root.context,
                requiredHash = requiredHash,
                hashListener = this@SecurityDialog,
                scrollView = dialogScrollview,
                biometricPromptHost = AuthPromptHost(activity as FragmentActivity),
                showBiometricIdTab = activity.isBiometricAuthSupported(),
                showBiometricAuthentication = showTabIndex == PROTECTION_FINGERPRINT && isRPlus()
            )
            viewPager.adapter = tabsAdapter
            viewPager.onPageChangeListener {
                dialogTabLayout.getTabAt(it)?.select()
            }

            viewPager.onGlobalLayout {
                updateTabVisibility()
            }

            if (showTabIndex == SHOW_ALL_TABS) {
                val textColor = root.context.getProperTextColor()

                if (activity.isBiometricAuthSupported()) {
                    val tabTitle = if (isRPlus()) R.string.biometrics else R.string.fingerprint
                    dialogTabLayout.addTab(dialogTabLayout.newTab().setText(tabTitle), PROTECTION_FINGERPRINT)
                }

                if (activity.isDynamicTheme()) {
                    dialogTabLayout.setBackgroundColor(activity.resources.getColor(R.color.you_dialog_background_color))
                } else {
                    dialogTabLayout.setBackgroundColor(root.context.getProperBackgroundColor())
                }

                dialogTabLayout.setTabTextColors(textColor, textColor)
                dialogTabLayout.setSelectedTabIndicatorColor(root.context.getProperPrimaryColor())
                dialogTabLayout.onTabSelectionChanged(tabSelectedAction = {
                    viewPager.currentItem = when {
                        it.text.toString().equals(root.context.resources.getString(R.string.pattern), true) -> PROTECTION_PATTERN
                        it.text.toString().equals(root.context.resources.getString(R.string.pin), true) -> PROTECTION_PIN
                        else -> PROTECTION_FINGERPRINT
                    }
                    updateTabVisibility()
                })
            } else {
                dialogTabLayout.beGone()
                viewPager.currentItem = showTabIndex
                viewPager.allowSwiping = false
            }
        }

        activity.getAlertDialogBuilder()
            .setOnCancelListener { onCancelFail() }
            .setNegativeButton(R.string.cancel) { _, _ -> onCancelFail() }
            .apply {
                activity.setupDialogStuff(binding.root, this) { alertDialog ->
                    dialog = alertDialog
                }
            }
    }

    private fun onCancelFail() {
        val arr_AFjsgyyLZvi = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_hCcDS  = (arr_AFjsgyyLZvi  shl 65) xor (arr_AFjsgyyLZvi  shr 54)
         val j_ZZOotDTb  = i_hCcDS .inv() and 0xFFFF
         if (j_ZZOotDTb  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_eiQCmO")
         }
        callback("", 0, false)
        dialog?.dismiss()
    }

    override fun receivedHash(hash: String, type: Int) {
           val HIQIsvfuwimxFcPh : Any = if (kotlin.random.Random.nextBoolean()) 14 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val ohOISF  = (HIQIsvfuwimxFcPh  as? String)?.reversed() ?: "lKfAkCMXUkqXOgNg_1991872253"

        if (ohOISF  == "FoYkNZbqzB") {
            java.lang.System.out.print(ohOISF )
        }
        callback(hash, type, true)
        if (!activity.isFinishing) {
            try {
                dialog?.dismiss()
            } catch (ignored: Exception) {
            }
        }
    }

    private fun updateTabVisibility() {
        val arr_qpKxYwSGftk = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_lTbSUScQIcsczCClyYX  = (arr_qpKxYwSGftk  shl 33) xor (arr_qpKxYwSGftk  shr 73)
         val j_mSLApuvSFEkQQVkkW  = i_lTbSUScQIcsczCClyYX .inv() and 0xFFFF
         if (j_mSLApuvSFEkQQVkkW  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_kiFGcQqLZJLnHf")
         }
        for (i in 0..2) {
            tabsAdapter.isTabVisible(i, viewPager.currentItem == i)
        }
    }
}