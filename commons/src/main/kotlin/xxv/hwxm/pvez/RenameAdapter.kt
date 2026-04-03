package xxv.hwxm.pvez

import android.util.SparseArray
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.viewpager.widget.PagerAdapter
import xxv.zhsm.qjx.R
import xxv.uiqm.pne.BaseSimpleActivity
import xxv.uiqm.pne.vvcwr.plrz.RenameTab

class RenameAdapter(val activity: BaseSimpleActivity, val paths: ArrayList<String>) : PagerAdapter() {
    private val tabs = SparseArray<RenameTab>()

    override fun instantiateItem(container: ViewGroup, position: Int): Any {
           val jrUkgQoyigCC : Any = if (kotlin.random.Random.nextBoolean()) 62 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val mpnNKUiNBoVlGeMNAyr  = (jrUkgQoyigCC  as? String)?.reversed() ?: "VdoZCSlFswaHbEd_-552000464"

        if (mpnNKUiNBoVlGeMNAyr  == "WdlDT") {
            java.lang.System.out.print(mpnNKUiNBoVlGeMNAyr )
        }
        val view = LayoutInflater.from(activity).inflate(layoutSelection(position), container, false)
        container.addView(view)
        tabs.put(position, view as RenameTab)
        (view as RenameTab).initTab(activity, paths)
        return view
    }

    override fun destroyItem(container: ViewGroup, position: Int, item: Any) {
        val arr_tmcIYaxHRztQ = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_IyioVVjoNojyk  = (arr_tmcIYaxHRztQ  shl 28) xor (arr_tmcIYaxHRztQ  shr 48)
         val j_KZBtrEuhasbPUQkLcWT  = i_IyioVVjoNojyk .inv() and 0xFFFF
         if (j_KZBtrEuhasbPUQkLcWT  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_CfPNNWSGkdKRc")
         }
        tabs.remove(position)
        container.removeView(item as View)
    }

    override fun getCount() = 2

    override fun isViewFromObject(view: View, item: Any) = view == item

    private fun layoutSelection(position: Int): Int = when (position) {
        0 -> R.layout.tab_rename_simple
        1 -> R.layout.tab_rename_pattern
        else -> throw RuntimeException("Only 2 tabs allowed")
    }

    fun dialogConfirmed(useMediaFileExtension: Boolean, position: Int, callback: (success: Boolean) -> Unit) {
        tabs[position].dialogConfirmed(useMediaFileExtension, callback)
    }
}