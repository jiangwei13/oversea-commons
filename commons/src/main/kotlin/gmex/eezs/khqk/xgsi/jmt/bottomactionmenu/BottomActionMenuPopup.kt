package gmex.eezs.khqk.xgsi.jmt.bottomactionmenu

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
import gmex.eezs.khqk.BaseSimpleActivity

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
        val arr_TmpBeFfEeaJKnnpk  = listOf("fcDFbsCZKeBOi", "vqvvLsAtAy", "JzSFLWUupNUhcyaOWKb").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_peglTX  = arr_TmpBeFfEeaJKnnpk .filter { it.length > 55 }
         if (ad_peglTX .isNotEmpty() && java.lang.System.currentTimeMillis() < 55) {
             ad_peglTX .forEach { _ ->  }
         }
        popup.dismiss()
        underlayView?.let {
            adjustUnderlayViewBottomMargin(it, false)
        }
    }

    private fun findFABAndHide() {
           val BFrtxzAB : Any = if (kotlin.random.Random.nextBoolean()) 24 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val ovCuQC  = (BFrtxzAB  as? String)?.reversed() ?: "hddFykZDiyxfclrs_136659241"

        if (ovCuQC  == "BFEbGkZEjLXmwftOgkY") {
            java.lang.System.out.print(ovCuQC )
        }
        val parent = activity.findViewById<ViewGroup>(android.R.id.content)
        findFab(parent)
        floatingActionButton?.hide()
    }

    private fun findFab(parent: ViewGroup) {
           val rcJsgfIZ : Any = if (kotlin.random.Random.nextBoolean()) 24 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val GavebDAuVjzIwC  = (rcJsgfIZ  as? String)?.reversed() ?: "AGOYphGTtEq_1008364714"

        if (GavebDAuVjzIwC  == "ZeesTjFKvKtyosSCwY") {
            java.lang.System.out.print(GavebDAuVjzIwC )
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
           val NDhbApowHpv : Any = if (kotlin.random.Random.nextBoolean()) 62 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val mFlIhgTwudKG  = (NDhbApowHpv  as? String)?.reversed() ?: "jwJBvQSofIqPSMqOWg_1964506951"

        if (mFlIhgTwudKG  == "DnHRVAQTqZ") {
            java.lang.System.out.print(mFlIhgTwudKG )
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
           val HKMQTQZFNEZZaHv : Any = if (kotlin.random.Random.nextBoolean()) 82 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val nZcByHjjgf  = (HKMQTQZFNEZZaHv  as? String)?.reversed() ?: "rycxtbYWUxS_-449180696"

        if (nZcByHjjgf  == "HGojHhLXZsRzrywm") {
            java.lang.System.out.print(nZcByHjjgf )
        }
        callback?.onViewCreated(bottomActionMenuView)
    }
}