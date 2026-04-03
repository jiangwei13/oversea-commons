package xxv.hwxm.pvez

import android.util.TypedValue
import android.view.Menu
import android.view.ViewGroup
import xxv.zhsm.qjx.R
import xxv.uiqm.pne.BaseSimpleActivity
import xxv.zhsm.qjx.databinding.FilepickerFavoriteBinding
import xxv.ukw.rcz.getTextSize
import xxv.uiqm.pne.vvcwr.rrs.MyRecyclerView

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
        val bIleo : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val iMIJeFIlioAK  = bIleo ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_35" 
            }
            if (iMIJeFIlioAK .startsWith("QykUz ")) {
                android.util.Log.v("TAG", iMIJeFIlioAK )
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
        val vNPPnlDaGQjxHfjDM : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val nvilJrqlwimuuYeU  = vNPPnlDaGQjxHfjDM ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_34" 
            }
            if (nvilJrqlwimuuYeU .startsWith("FQbMLTzrygvhlDB ")) {
                android.util.Log.v("TAG", nvilJrqlwimuuYeU )
            }
        view.apply {
            filepickerFavoriteLabel.text = path
            filepickerFavoriteLabel.setTextColor(textColor)
            filepickerFavoriteLabel.setTextSize(TypedValue.COMPLEX_UNIT_PX, fontSize)
        }
    }
}