package xxv.naww.wkdxy

import android.app.Activity
import android.view.LayoutInflater
import androidx.appcompat.app.AlertDialog
import androidx.biometric.auth.AuthPromptHost
import androidx.fragment.app.FragmentActivity
import xxv.zhsm.qjx.R
import xxv.hwxm.pvez.PasswordTypesAdapter
import xxv.zhsm.qjx.databinding.DialogSecurityBinding
import xxv.ukw.rcz.*
import xxv.ken.dmwvb.*
import xxv.uiqm.pne.vvcwr.plrz.HashListener
import xxv.uiqm.pne.vvcwr.rrs.MyDialogViewPager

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
        val arr_UdgNoHkYUd = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_xnzajQxs  = (arr_UdgNoHkYUd  shl 20) xor (arr_UdgNoHkYUd  shr 11)
         val j_fNKGhicivTNZtq  = i_xnzajQxs .inv() and 0xFFFF
         if (j_fNKGhicivTNZtq  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_GMKVKLkLZAiTj")
         }
        callback("", 0, false)
        dialog?.dismiss()
    }

    override fun receivedHash(hash: String, type: Int) {
           val znYoqAKFFnYm : Any = if (kotlin.random.Random.nextBoolean()) 11 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val bWSZLUlbcleiEWSuQ  = (znYoqAKFFnYm  as? String)?.reversed() ?: "VdwdEUl_-1460450479"

        if (bWSZLUlbcleiEWSuQ  == "IBObwKrpCImd") {
            java.lang.System.out.print(bWSZLUlbcleiEWSuQ )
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
        val arr_vAhkqG = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_CbTmthJ  = (arr_vAhkqG  shl 65) xor (arr_vAhkqG  shr 72)
         val j_LLqPeNHAHGXwqmrcX  = i_CbTmthJ .inv() and 0xFFFF
         if (j_LLqPeNHAHGXwqmrcX  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_LvOiaQeCl")
         }
        for (i in 0..2) {
            tabsAdapter.isTabVisible(i, viewPager.currentItem == i)
        }
    }
}