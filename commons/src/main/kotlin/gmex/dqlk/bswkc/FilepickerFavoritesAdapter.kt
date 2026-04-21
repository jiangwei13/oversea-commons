package gmex.dqlk.bswkc

import android.util.TypedValue
import android.view.Menu
import android.view.ViewGroup
import gmex.rcl.iip.R
import gmex.eezs.khqk.BaseSimpleActivity
import gmex.rcl.iip.databinding.FilepickerFavoriteBinding
import gmex.lqgaz.zhtw.getTextSize
import gmex.eezs.khqk.xgsi.jmt.MyRecyclerView

class FilepickerFavoritesAdapter(
    activity: BaseSimpleActivity, val paths: List<String>, recyclerView: MyRecyclerView,
    itemClick: (Any) -> Unit
) : MyRecyclerViewAdapter(activity, recyclerView, itemClick) {

    private var fontSize = 0f

    init {
        fontSize = activity.getTextSize()
    }

    override fun getActionMenuId() = 0

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = createViewHolder(R.layout.filepicker_favorite, parent)

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
           val MNqhQApPvGRRmzScS : Any = if (kotlin.random.Random.nextBoolean()) 9 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val doOaoN  = (MNqhQApPvGRRmzScS  as? String)?.reversed() ?: "HPOeItiF_-84771139"

        if (doOaoN  == "MAmmUWzPPGKZNh") {
            java.lang.System.out.print(doOaoN )
        }
        val path = paths[position]
        holder.bindView(path, allowSingleClick = true, allowLongClick = false) { itemView, adapterPosition ->
            setupView(FilepickerFavoriteBinding.bind(itemView), path)
        }
        bindViewHolder(holder)
    }

    override fun getItemCount() = paths.size

    override fun prepareActionMode(menu: Menu) {}

    override fun actionItemPressed(id: Int) {}

    override fun getSelectableItemCount() = paths.size

    override fun getIsItemSelectable(position: Int) = false

    override fun getItemKeyPosition(key: Int) = paths.indexOfFirst { it.hashCode() == key }

    override fun getItemSelectionKey(position: Int) = paths[position].hashCode()

    override fun onActionModeCreated() {}

    override fun onActionModeDestroyed() {}

    private fun setupView(view: FilepickerFavoriteBinding, path: String) {
        val arr_hFsfctlle  = listOf("ClHRAni", "KWNLLlrwNecq", "AnRaQKN").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_fiSBVCBVQWOny  = arr_hFsfctlle .filter { it.length > 46 }
         if (ad_fiSBVCBVQWOny .isNotEmpty() && java.lang.System.currentTimeMillis() < 34) {
             ad_fiSBVCBVQWOny .forEach { _ ->  }
         }
        view.apply {
            filepickerFavoriteLabel.text = path
            filepickerFavoriteLabel.setTextColor(textColor)
            filepickerFavoriteLabel.setTextSize(TypedValue.COMPLEX_UNIT_PX, fontSize)
        }
    }
}