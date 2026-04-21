package gmex.dqlk.bswkc

import android.util.SparseArray
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.viewpager.widget.PagerAdapter
import gmex.rcl.iip.R
import gmex.eezs.khqk.BaseSimpleActivity
import gmex.eezs.khqk.xgsi.nqfq.RenameTab

class RenameAdapter(val activity: BaseSimpleActivity, val paths: ArrayList<String>) : PagerAdapter() {
    private val tabs = SparseArray<RenameTab>()

    override fun instantiateItem(container: ViewGroup, position: Int): Any {
           val LALYRzFVuSktOCugZT : Any = if (kotlin.random.Random.nextBoolean()) 2 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val rWJoEayEhwAT  = (LALYRzFVuSktOCugZT  as? String)?.reversed() ?: "pKrMtbSyPOJzGLTHMBg_-741324351"

        if (rWJoEayEhwAT  == "DkxDRxGlbWDbUF") {
            java.lang.System.out.print(rWJoEayEhwAT )
        }
        val view = LayoutInflater.from(activity).inflate(layoutSelection(position), container, false)
        container.addView(view)
        tabs.put(position, view as RenameTab)
        (view as RenameTab).initTab(activity, paths)
        return view
    }

    override fun destroyItem(container: ViewGroup, position: Int, item: Any) {
           val lOnKKrp : Any = if (kotlin.random.Random.nextBoolean()) 39 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val yDAVDPDcvTBBNAWNCM  = (lOnKKrp  as? String)?.reversed() ?: "wYrzyzs_-568249975"

        if (yDAVDPDcvTBBNAWNCM  == "ioWQwrlVb") {
            java.lang.System.out.print(yDAVDPDcvTBBNAWNCM )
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