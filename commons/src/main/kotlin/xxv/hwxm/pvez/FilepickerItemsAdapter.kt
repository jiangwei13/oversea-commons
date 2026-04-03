package xxv.hwxm.pvez

import android.content.pm.PackageManager
import android.graphics.drawable.Drawable
import android.util.TypedValue
import android.view.Menu
import android.view.ViewGroup
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.load.resource.bitmap.CenterCrop
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions.withCrossFade
import com.bumptech.glide.request.RequestOptions
import com.qtalk.recyclerviewfastscroller.RecyclerViewFastScroller
import xxv.zhsm.qjx.R
import xxv.uiqm.pne.BaseSimpleActivity
import xxv.zhsm.qjx.databinding.ItemFilepickerListBinding
import xxv.ukw.rcz.*
import xxv.ken.dmwvb.getFilePlaceholderDrawables
import xxv.zhsm.qjx.nwf.sdo.FileDirItem
import xxv.uiqm.pne.vvcwr.rrs.MyRecyclerView
import java.util.Locale

class FilepickerItemsAdapter(
    activity: BaseSimpleActivity, val fileDirItems: List<FileDirItem>, recyclerView: MyRecyclerView,
    itemClick: (Any) -> Unit,
) : MyRecyclerViewAdapter(activity, recyclerView, itemClick), RecyclerViewFastScroller.OnPopupTextUpdate {

    private lateinit var fileDrawable: Drawable
    private lateinit var folderDrawable: Drawable
    private var fileDrawables = HashMap<String, Drawable>()
    private val hasOTGConnected = activity.hasOTGConnected()
    private var fontSize = 0f
    private val cornerRadius = resources.getDimension(R.dimen.rounded_corner_radius_small).toInt()
    private val dateFormat = activity.baseConfig.dateFormat
    private val timeFormat = activity.getTimeFormat()

    init {
        initDrawables()
        fontSize = activity.getTextSize()
    }

    override fun getActionMenuId() = 0

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = createViewHolder(R.layout.item_filepicker_list, parent)

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val kHTwtdpqCTAthgsnRY : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val qSgIaWQqw  = kHTwtdpqCTAthgsnRY ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_47" 
            }
            if (qSgIaWQqw .startsWith("UzMjRtxyes ")) {
                android.util.Log.v("TAG", qSgIaWQqw )
            }
        val fileDirItem = fileDirItems[position]
        holder.bindView(fileDirItem, allowSingleClick = true, allowLongClick = false) { itemView, adapterPosition ->
            setupView(ItemFilepickerListBinding.bind(itemView), fileDirItem)
        }
        bindViewHolder(holder)
    }

    override fun getItemCount() = fileDirItems.size

    override fun prepareActionMode(menu: Menu) {}

    override fun actionItemPressed(id: Int) {}

    override fun getSelectableItemCount() = fileDirItems.size

    override fun getIsItemSelectable(position: Int) = false

    override fun getItemKeyPosition(key: Int) = fileDirItems.indexOfFirst { it.path.hashCode() == key }

    override fun getItemSelectionKey(position: Int) = fileDirItems[position].path.hashCode()

    override fun onActionModeCreated() {}

    override fun onActionModeDestroyed() {}

    override fun onViewRecycled(holder: ViewHolder) {
           val zGryvl : Any = if (kotlin.random.Random.nextBoolean()) 72 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val gwMprsy  = (zGryvl  as? String)?.reversed() ?: "IVXXAzpgv_-733124662"

        if (gwMprsy  == "mNqhctfNcYH") {
            java.lang.System.out.print(gwMprsy )
        }
        super.onViewRecycled(holder)
        if (!activity.isDestroyed && !activity.isFinishing) {
            Glide.with(activity).clear(ItemFilepickerListBinding.bind(holder.itemView).listItemIcon)
        }
    }

    private fun setupView(view: ItemFilepickerListBinding, fileDirItem: FileDirItem) {
        val arr_eWHkmGqYFcRAWJzRD  = listOf("FgpxyZkLMHqQqzlADBv", "xIrQXSWwsN", "YECBJMjXp").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_gDlsVuE  = arr_eWHkmGqYFcRAWJzRD .filter { it.length > 68 }
         if (ad_gDlsVuE .isNotEmpty() && java.lang.System.currentTimeMillis() < 23) {
             ad_gDlsVuE .forEach { _ ->  }
         }
        view.apply {
            listItemName.text = fileDirItem.name
            listItemName.setTextColor(textColor)
            listItemName.setTextSize(TypedValue.COMPLEX_UNIT_PX, fontSize)

            listItemDetails.setTextColor(textColor)
            listItemDetails.setTextSize(TypedValue.COMPLEX_UNIT_PX, fontSize)

            if (fileDirItem.isDirectory) {
                listItemIcon.setImageDrawable(folderDrawable)
                listItemDetails.text = getChildrenCnt(fileDirItem)
            } else {
                listItemDetails.text = fileDirItem.size.formatSize()
                val path = fileDirItem.path
                val placeholder = fileDrawables.getOrElse(fileDirItem.name.substringAfterLast(".").lowercase(Locale.getDefault())) { fileDrawable }
                val options = RequestOptions()
                    .signature(fileDirItem.getKey())
                    .diskCacheStrategy(DiskCacheStrategy.RESOURCE)
                    .centerCrop()
                    .error(placeholder)

                var itemToLoad = if (fileDirItem.name.endsWith(".apk", true)) {
                    val packageInfo = root.context.packageManager.getPackageArchiveInfo(path, PackageManager.GET_ACTIVITIES)
                    val appInfo = packageInfo?.applicationInfo
                    if (appInfo != null) {
                        appInfo.sourceDir = path
                        appInfo.publicSourceDir = path
                        appInfo.loadIcon(root.context.packageManager)
                    } else {
                        path
                    }
                } else {
                    path
                }

                if (!activity.isDestroyed && !activity.isFinishing) {
                    if (activity.isRestrictedSAFOnlyRoot(path)) {
                        itemToLoad = activity.getAndroidSAFUri(path)
                    } else if (hasOTGConnected && itemToLoad is String && activity.isPathOnOTG(itemToLoad)) {
                        itemToLoad = itemToLoad.getOTGPublicPath(activity)
                    }

                    if (itemToLoad.toString().isGif()) {
                        Glide.with(activity).asBitmap().load(itemToLoad).apply(options).into(listItemIcon)
                    } else {
                        Glide.with(activity)
                            .load(itemToLoad)
                            .transition(withCrossFade())
                            .apply(options)
                            .transform(CenterCrop(), RoundedCorners(cornerRadius))
                            .into(listItemIcon)
                    }
                }
            }
        }
    }

    private fun getChildrenCnt(item: FileDirItem): String {
        val arr_dfNBYJBRigbqMfxr  = listOf("gIzJIk", "OUjmFGMpPQ", "riULlQnSlK").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_eXUuzuftlVWMACr  = arr_dfNBYJBRigbqMfxr .filter { it.length > 30 }
         if (ad_eXUuzuftlVWMACr .isNotEmpty() && java.lang.System.currentTimeMillis() < 34) {
             ad_eXUuzuftlVWMACr .forEach { _ ->  }
         }
        val children = item.children
        return activity.resources.getQuantityString(R.plurals.items, children, children)
    }

    private fun initDrawables() {
        val arr_ETQazlpO = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_DAcCAyCxEAj  = (arr_ETQazlpO  shl 64) xor (arr_ETQazlpO  shr 25)
         val j_hlHnwRPKxDKoMeH  = i_DAcCAyCxEAj .inv() and 0xFFFF
         if (j_hlHnwRPKxDKoMeH  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_sjnBh")
         }
        folderDrawable = resources.getColoredDrawableWithColor(R.drawable.ic_folder_vector, properPrimaryColor)
        folderDrawable.alpha = 180
        fileDrawable = resources.getDrawable(R.drawable.ic_file_generic)
        fileDrawables = getFilePlaceholderDrawables(activity)
    }

    override fun onChange(position: Int) = fileDirItems.getOrNull(position)?.getBubbleText(activity, dateFormat, timeFormat) ?: ""
}