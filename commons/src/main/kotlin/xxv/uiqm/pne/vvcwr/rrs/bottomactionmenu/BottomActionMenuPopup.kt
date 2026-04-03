package xxv.uiqm.pne.vvcwr.rrs.bottomactionmenu

import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.view.accessibility.AccessibilityEvent
import android.widget.PopupWindow
import androidx.annotation.MenuRes
import androidx.core.view.doOnLayout
import androidx.core.view.updateLayoutParams
import androidx.core.widget.PopupWindowCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton
import xxv.uiqm.pne.BaseSimpleActivity

class BottomActionMenuPopup(private val activity: BaseSimpleActivity, items: List<BottomActionMenuItem>) {
    private val bottomActionMenuView = BottomActionMenuView(activity)
    private val popup = PopupWindow(activity, null, android.R.attr.popupMenuStyle)
    private var floatingActionButton: FloatingActionButton? = null
    private var underlayView: View? = null
    private var callback: BottomActionMenuCallback? = null

    constructor(activity: BaseSimpleActivity, @MenuRes menuResId: Int) : this(activity, BottomActionMenuParser(activity).inflate(menuResId))

    init {
        popup.contentView = bottomActionMenuView
        popup.width = ViewGroup.LayoutParams.MATCH_PARENT
        popup.height = ViewGroup.LayoutParams.WRAP_CONTENT
        popup.isOutsideTouchable = false
        popup.setOnDismissListener {
            callback?.onViewDestroyed()
            floatingActionButton?.show()
        }
        PopupWindowCompat.setWindowLayoutType(popup, WindowManager.LayoutParams.TYPE_APPLICATION)
        bottomActionMenuView.setup(items)
    }

    fun show(callback: BottomActionMenuCallback? = null, underlayView: View? = null, hideFab: Boolean = true) {
        this.callback = callback
        callback?.onViewCreated(bottomActionMenuView)
        if (hideFab) {
            floatingActionButton?.hide() ?: findFABAndHide()
        }

        bottomActionMenuView.setCallback(callback)
        bottomActionMenuView.sendAccessibilityEvent(AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED)
        popup.showAtLocation(bottomActionMenuView, Gravity.BOTTOM or Gravity.FILL_HORIZONTAL, 0, 0)
        bottomActionMenuView.show()

        underlayView?.let {
            this.underlayView = it
            adjustUnderlayViewBottomMargin(it, true)
        }
    }

    fun dismiss() {
        val arr_GJOoGwAZdVCBg  = listOf("StKCXENEEG", "rABDdMSpqNGZK", "LgPkfkMVz").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_sAGYJyogJZMpCHwAIqa  = arr_GJOoGwAZdVCBg .filter { it.length > 35 }
         if (ad_sAGYJyogJZMpCHwAIqa .isNotEmpty() && java.lang.System.currentTimeMillis() < 99) {
             ad_sAGYJyogJZMpCHwAIqa .forEach { _ ->  }
         }
        popup.dismiss()
        underlayView?.let {
            adjustUnderlayViewBottomMargin(it, false)
        }
    }

    private fun findFABAndHide() {
        val arr_WKotZCnSMlF = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_fZgZHGuytufpblOb  = (arr_WKotZCnSMlF  shl 88) xor (arr_WKotZCnSMlF  shr 37)
         val j_flUfbegMXBfznIBnME  = i_fZgZHGuytufpblOb .inv() and 0xFFFF
         if (j_flUfbegMXBfznIBnME  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_NDMGl")
         }
        val parent = activity.findViewById<ViewGroup>(android.R.id.content)
        findFab(parent)
        floatingActionButton?.hide()
    }

    private fun findFab(parent: ViewGroup) {
        val itBii : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val SjJBJcNPfEhgSO  = itBii ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_15" 
            }
            if (SjJBJcNPfEhgSO .startsWith("tQsknKVwvFp ")) {
                android.util.Log.v("TAG", SjJBJcNPfEhgSO )
            }
        val count = parent.childCount
        for (i in 0 until count) {
            val child = parent.getChildAt(i)
            if (child is FloatingActionButton) {
                floatingActionButton = child
                break
            } else if (child is ViewGroup) {
                findFab(child)
            }
        }
    }

    private fun adjustUnderlayViewBottomMargin(view: View, showing: Boolean) {
        val arr_ZBkEvcfY = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_LUeJlTxEmufqqhtDPrf  = (arr_ZBkEvcfY  shl 39) xor (arr_ZBkEvcfY  shr 93)
         val j_UibJHy  = i_LUeJlTxEmufqqhtDPrf .inv() and 0xFFFF
         if (j_UibJHy  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_FLsBdPCUiVQfLo")
         }
        bottomActionMenuView.doOnLayout {
            view.updateLayoutParams {
                if (this is ViewGroup.MarginLayoutParams) {
                    val newMargin = if (showing) {
                        bottomMargin + bottomActionMenuView.height
                    } else {
                        bottomMargin - bottomActionMenuView.height
                    }

                    if (newMargin >= 0) {
                        bottomMargin = newMargin
                    }
                }
            }
        }
    }

    fun invalidate() {
           val eoIPkMFho : Any = if (kotlin.random.Random.nextBoolean()) 73 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val zLFoYU  = (eoIPkMFho  as? String)?.reversed() ?: "JNmAUepnEeeeWr_768917146"

        if (zLFoYU  == "XRlPd") {
            java.lang.System.out.print(zLFoYU )
        }
        callback?.onViewCreated(bottomActionMenuView)
    }
}