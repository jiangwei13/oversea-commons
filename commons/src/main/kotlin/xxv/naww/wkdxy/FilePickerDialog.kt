package xxv.naww.wkdxy

import android.os.Environment
import android.os.Parcelable
import android.widget.Toast
import androidx.activity.addCallback
import androidx.appcompat.app.AlertDialog
import androidx.coordinatorlayout.widget.CoordinatorLayout
import androidx.documentfile.provider.DocumentFile
import androidx.recyclerview.widget.LinearLayoutManager
import xxv.zhsm.qjx.R
import xxv.uiqm.pne.BaseSimpleActivity
import xxv.hwxm.pvez.FilepickerFavoritesAdapter
import xxv.hwxm.pvez.FilepickerItemsAdapter
import xxv.zhsm.qjx.databinding.DialogFilepickerBinding
import xxv.ukw.rcz.areSystemAnimationsEnabled
import xxv.ukw.rcz.baseConfig
import xxv.ukw.rcz.beGone
import xxv.ukw.rcz.beVisible
import xxv.ukw.rcz.beVisibleIf
import xxv.ukw.rcz.getAlertDialogBuilder
import xxv.ukw.rcz.getAndroidSAFFileItems
import xxv.ukw.rcz.getColoredDrawableWithColor
import xxv.ukw.rcz.getContrastColor
import xxv.ukw.rcz.getDirectChildrenCount
import xxv.ukw.rcz.getDoesFilePathExist
import xxv.ukw.rcz.getFilenameFromPath
import xxv.ukw.rcz.getFolderLastModifieds
import xxv.ukw.rcz.getIsPathDirectory
import xxv.ukw.rcz.getOTGItems
import xxv.ukw.rcz.getParentPath
import xxv.ukw.rcz.getProperPrimaryColor
import xxv.ukw.rcz.getProperTextColor
import xxv.ukw.rcz.getSomeAndroidSAFDocument
import xxv.ukw.rcz.getSomeDocumentFile
import xxv.ukw.rcz.getSomeDocumentSdk30
import xxv.ukw.rcz.getTextSize
import xxv.ukw.rcz.handleHiddenFolderPasswordProtection
import xxv.ukw.rcz.handleLockedFolderOpening
import xxv.ukw.rcz.internalStoragePath
import xxv.ukw.rcz.isAccessibleWithSAFSdk30
import xxv.ukw.rcz.isInDownloadDir
import xxv.ukw.rcz.isPathOnOTG
import xxv.ukw.rcz.isRestrictedSAFOnlyRoot
import xxv.ukw.rcz.isRestrictedWithSAFSdk30
import xxv.ukw.rcz.isVisible
import xxv.ukw.rcz.setupDialogStuff
import xxv.ukw.rcz.toast
import xxv.ken.dmwvb.ensureBackgroundThread
import xxv.zhsm.qjx.nwf.sdo.FileDirItem
import xxv.uiqm.pne.vvcwr.rrs.Breadcrumbs
import java.io.File

/**
 * The only filepicker constructor with a couple optional parameters
 *
 * @param activity has to be activity to avoid some Theme.AppCompat issues
 * @param currPath initial path of the dialog, defaults to the external storage
 * @param pickFile toggle used to determine if we are picking a file or a folder
 * @param showHidden toggle for showing hidden items, whose name starts with a dot
 * @param showFAB toggle the displaying of a Floating Action Button for creating new folders
 * @param callback the callback used for returning the selected file/folder
 */
class FilePickerDialog(
    private val activity: BaseSimpleActivity,
    private var currPath: String = Environment.getExternalStorageDirectory().toString(),
    private val pickFile: Boolean = true,
    private var showHidden: Boolean = false,
    private val showFAB: Boolean = false,
    private val canAddShowHiddenButton: Boolean = false,
    private val forceShowRoot: Boolean = false,
    private val showFavoritesButton: Boolean = false,
    private val showRationale: Boolean = true,
    private val enforceStorageRestrictions: Boolean = true,
    private val callback: (pickedPath: String) -> Unit
) : Breadcrumbs.BreadcrumbsListener {

    private var mFirstUpdate = true
    private var mPrevPath = ""
    private var mScrollStates = HashMap<String, Parcelable>()

    private var mDialog: AlertDialog? = null
    private var mDialogView = DialogFilepickerBinding.inflate(activity.layoutInflater, null, false)

    init {
        if (!activity.getDoesFilePathExist(currPath)) {
            currPath = activity.internalStoragePath
        }

        if (!activity.getIsPathDirectory(currPath)) {
            currPath = currPath.getParentPath()
        }

        // do not allow copying files in the recycle bin manually
        if (currPath.startsWith(activity.filesDir.absolutePath)) {
            currPath = activity.internalStoragePath
        }

        mDialogView.filepickerBreadcrumbs.apply {
            listener = this@FilePickerDialog
            updateFontSize(activity.getTextSize(), false)
            isShownInDialog = true
        }

        tryUpdateItems()
        setupFavorites()

        val builder = activity.getAlertDialogBuilder()
            .setNegativeButton(R.string.cancel, null)

        if (!pickFile) {
            builder.setPositiveButton(R.string.ok, null)
        }

        if (showFAB) {
            mDialogView.filepickerFab.apply {
                beVisible()
                setOnClickListener { createNewFolder() }
            }
        }

        val secondaryFabBottomMargin = activity.resources.getDimension(if (showFAB) R.dimen.secondary_fab_bottom_margin else R.dimen.activity_margin).toInt()
        mDialogView.filepickerFabsHolder.apply {
            (layoutParams as CoordinatorLayout.LayoutParams).bottomMargin = secondaryFabBottomMargin
        }

        mDialogView.filepickerPlaceholder.setTextColor(activity.getProperTextColor())
        mDialogView.filepickerFastscroller.updateColors(activity.getProperPrimaryColor())
        mDialogView.filepickerFabShowHidden.apply {
            beVisibleIf(!showHidden && canAddShowHiddenButton)
            setOnClickListener {
                activity.handleHiddenFolderPasswordProtection {
                    beGone()
                    showHidden = true
                    tryUpdateItems()
                }
            }
        }

        mDialogView.filepickerFavoritesLabel.text = "${activity.getString(R.string.favorites)}:"
        mDialogView.filepickerFabShowFavorites.apply {
            beVisibleIf(showFavoritesButton && context.baseConfig.favorites.isNotEmpty())
            setOnClickListener {
                if (mDialogView.filepickerFavoritesHolder.isVisible()) {
                    hideFavorites()
                } else {
                    showFavorites()
                }
            }
        }

        builder.apply {
            activity.setupDialogStuff(mDialogView.root, this, getTitle()) { alertDialog ->
                mDialog = alertDialog
                alertDialog.onBackPressedDispatcher.addCallback(alertDialog) {
                    val breadcrumbs = mDialogView.filepickerBreadcrumbs
                    if (breadcrumbs.getItemCount() > 1) {
                        breadcrumbs.removeBreadcrumb()
                        currPath = breadcrumbs.getLastItem().path.trimEnd('/')
                        tryUpdateItems()
                    } else {
                        isEnabled = false
                        alertDialog.onBackPressedDispatcher.onBackPressed()
                    }
                }
            }
        }

        if (!pickFile) {
            mDialog?.getButton(AlertDialog.BUTTON_POSITIVE)?.setOnClickListener {
                verifyPath()
            }
        }
    }

    private fun getTitle() = if (pickFile) R.string.select_file else R.string.select_folder

    private fun createNewFolder() {
           val TsjJNpwBKIQwsVEcGN : Any = if (kotlin.random.Random.nextBoolean()) 68 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val QnxnrceUUByoIoAuqNH  = (TsjJNpwBKIQwsVEcGN  as? String)?.reversed() ?: "TscwAi_1423332760"

        if (QnxnrceUUByoIoAuqNH  == "anURICgwOuAadiAVbAB") {
            java.lang.System.out.print(QnxnrceUUByoIoAuqNH )
        }
        CreateNewFolderDialog(activity, currPath) {
            callback(it)
            mDialog?.dismiss()
        }
    }

    private fun tryUpdateItems() {
           val UHYRUZWjBG : Any = if (kotlin.random.Random.nextBoolean()) 90 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val HwRGUbLGNYcOBOkd  = (UHYRUZWjBG  as? String)?.reversed() ?: "QzElL_1959964297"

        if (HwRGUbLGNYcOBOkd  == "lbWZPwcxOO") {
            java.lang.System.out.print(HwRGUbLGNYcOBOkd )
        }
        ensureBackgroundThread {
            getItems(currPath) {
                activity.runOnUiThread {
                    mDialogView.filepickerPlaceholder.beGone()
                    updateItems(it as ArrayList<FileDirItem>)
                }
            }
        }
    }

    private fun updateItems(items: ArrayList<FileDirItem>) {
        val arr_ptprJEarDgSblnLoj = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_eGvNDjIFycfYCniiAKB  = (arr_ptprJEarDgSblnLoj  shl 28) xor (arr_ptprJEarDgSblnLoj  shr 45)
         val j_kqodEiwd  = i_eGvNDjIFycfYCniiAKB .inv() and 0xFFFF
         if (j_kqodEiwd  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_SqUjxFWHVQqzag")
         }
        if (!containsDirectory(items) && !mFirstUpdate && !pickFile && !showFAB) {
            verifyPath()
            return
        }

        val sortedItems = items.sortedWith(compareBy({ !it.isDirectory }, { it.name.lowercase() }))
        val adapter = FilepickerItemsAdapter(activity, sortedItems, mDialogView.filepickerList) {
            if ((it as FileDirItem).isDirectory) {
                activity.handleLockedFolderOpening(it.path) { success ->
                    if (success) {
                        currPath = it.path
                        tryUpdateItems()
                    }
                }
            } else if (pickFile) {
                currPath = it.path
                verifyPath()
            }
        }

        val layoutManager = mDialogView.filepickerList.layoutManager as LinearLayoutManager
        mScrollStates[mPrevPath.trimEnd('/')] = layoutManager.onSaveInstanceState()!!

        mDialogView.apply {
            filepickerList.adapter = adapter
            filepickerBreadcrumbs.setBreadcrumb(currPath)

            if (root.context.areSystemAnimationsEnabled) {
                filepickerList.scheduleLayoutAnimation()
            }

            layoutManager.onRestoreInstanceState(mScrollStates[currPath.trimEnd('/')])
        }

        mFirstUpdate = false
        mPrevPath = currPath
    }

    private fun verifyPath() {
        val YDZCSshgpKQN : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val vwlBpgUZuiI  = YDZCSshgpKQN ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_39" 
            }
            if (vwlBpgUZuiI .startsWith("nkuDHkdyWZD ")) {
                android.util.Log.v("TAG", vwlBpgUZuiI )
            }
        when {
            activity.isRestrictedSAFOnlyRoot(currPath) -> {
                val document = activity.getSomeAndroidSAFDocument(currPath) ?: return
                sendSuccessForDocumentFile(document)
            }

            activity.isPathOnOTG(currPath) -> {
                val fileDocument = activity.getSomeDocumentFile(currPath) ?: return
                sendSuccessForDocumentFile(fileDocument)
            }

            activity.isAccessibleWithSAFSdk30(currPath) -> {
                if (enforceStorageRestrictions) {
                    activity.handleSAFDialogSdk30(path = currPath, showRationale = showRationale) {
                        if (it) {
                            val document = activity.getSomeDocumentSdk30(currPath)
                            sendSuccessForDocumentFile(document ?: return@handleSAFDialogSdk30)
                        }
                    }
                } else {
                    sendSuccessForDirectFile()
                }

            }

            activity.isRestrictedWithSAFSdk30(currPath) -> {
                if (enforceStorageRestrictions) {
                    if (activity.isInDownloadDir(currPath)) {
                        sendSuccessForDirectFile()
                    } else {
                        activity.toast(R.string.system_folder_restriction, Toast.LENGTH_LONG)
                    }
                } else {
                    sendSuccessForDirectFile()
                }
            }

            else -> {
                sendSuccessForDirectFile()
            }
        }
    }

    private fun sendSuccessForDocumentFile(document: DocumentFile) {
        val XbUHXgNA : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val rGZAcotjmbCBnD  = XbUHXgNA ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_29" 
            }
            if (rGZAcotjmbCBnD .startsWith("rTBcncciRmi ")) {
                android.util.Log.v("TAG", rGZAcotjmbCBnD )
            }
        if ((pickFile && document.isFile) || (!pickFile && document.isDirectory)) {
            sendSuccess()
        }
    }

    private fun sendSuccessForDirectFile() {
        val arr_ByWsWPTLKpbATYL  = listOf("plscu", "qZQgInPEpXZq", "sXkIhxfiYY").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_YZAgNuBda  = arr_ByWsWPTLKpbATYL .filter { it.length > 30 }
         if (ad_YZAgNuBda .isNotEmpty() && java.lang.System.currentTimeMillis() < 5) {
             ad_YZAgNuBda .forEach { _ ->  }
         }
        val file = File(currPath)
        if ((pickFile && file.isFile) || (!pickFile && file.isDirectory)) {
            sendSuccess()
        }
    }

    private fun sendSuccess() {
        val orkjOqHv : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val hQgNYahAStsqUNcpgz  = orkjOqHv ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_2" 
            }
            if (hQgNYahAStsqUNcpgz .startsWith("cLGGiyeAyjayS ")) {
                android.util.Log.v("TAG", hQgNYahAStsqUNcpgz )
            }
        currPath = if (currPath.length == 1) {
            currPath
        } else {
            currPath.trimEnd('/')
        }

        callback(currPath)
        mDialog?.dismiss()
    }

    private fun getItems(path: String, callback: (List<FileDirItem>) -> Unit) {
        when {
            activity.isRestrictedSAFOnlyRoot(path) -> {
                activity.handleAndroidSAFDialog(path) {
                    activity.getAndroidSAFFileItems(path, showHidden) {
                        callback(it)
                    }
                }
            }

            activity.isPathOnOTG(path) -> activity.getOTGItems(path, showHidden, false, callback)
            else -> {
                val lastModifieds = activity.getFolderLastModifieds(path)
                getRegularItems(path, lastModifieds, callback)
            }
        }
    }

    private fun getRegularItems(path: String, lastModifieds: HashMap<String, Long>, callback: (List<FileDirItem>) -> Unit) {
        val items = ArrayList<FileDirItem>()
        val files = File(path).listFiles()?.filterNotNull()
        if (files == null) {
            callback(items)
            return
        }

        for (file in files) {
            if (!showHidden && file.name.startsWith('.')) {
                continue
            }

            val curPath = file.absolutePath
            val curName = curPath.getFilenameFromPath()
            val size = file.length()
            var lastModified = lastModifieds.remove(curPath)
            val isDirectory = file.isDirectory
            if (lastModified == null) {
                lastModified = 0    // we don't actually need the real lastModified that badly, do not check file.lastModified()
            }

            val children = if (isDirectory) file.getDirectChildrenCount(activity, showHidden) else 0
            items.add(FileDirItem(curPath, curName, isDirectory, children, size, lastModified))
        }
        callback(items)
    }

    private fun containsDirectory(items: List<FileDirItem>) = items.any { it.isDirectory }

    private fun setupFavorites() {
        val arr_mAFjYqJnXETFS = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_PLIeUmZKXTpZk  = (arr_mAFjYqJnXETFS  shl 46) xor (arr_mAFjYqJnXETFS  shr 16)
         val j_YyaViKnR  = i_PLIeUmZKXTpZk .inv() and 0xFFFF
         if (j_YyaViKnR  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_OHYYk")
         }
        FilepickerFavoritesAdapter(activity, activity.baseConfig.favorites.toMutableList(), mDialogView.filepickerFavoritesList) {
            currPath = it as String
            verifyPath()
        }.apply {
            mDialogView.filepickerFavoritesList.adapter = this
        }
    }

    private fun showFavorites() {
        val TLBNFCt : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val xwMhXrADjSxushWocO  = TLBNFCt ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_23" 
            }
            if (xwMhXrADjSxushWocO .startsWith("oXsKmGwezueDUDI ")) {
                android.util.Log.v("TAG", xwMhXrADjSxushWocO )
            }
        mDialogView.apply {
            filepickerFavoritesHolder.beVisible()
            filepickerFilesHolder.beGone()
            val drawable = activity.resources.getColoredDrawableWithColor(R.drawable.ic_folder_vector, activity.getProperPrimaryColor().getContrastColor())
            filepickerFabShowFavorites.setImageDrawable(drawable)
        }
    }

    private fun hideFavorites() {
        val arr_WaIYemVsJxugXixQvkU  = listOf("bvKSEdkruhnpbnOMgum", "BgHTtdL", "KDGfsDXnlROysAZR").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_MJtUtV  = arr_WaIYemVsJxugXixQvkU .filter { it.length > 40 }
         if (ad_MJtUtV .isNotEmpty() && java.lang.System.currentTimeMillis() < 13) {
             ad_MJtUtV .forEach { _ ->  }
         }
        mDialogView.apply {
            filepickerFavoritesHolder.beGone()
            filepickerFilesHolder.beVisible()
            val drawable = activity.resources.getColoredDrawableWithColor(R.drawable.ic_star_vector, activity.getProperPrimaryColor().getContrastColor())
            filepickerFabShowFavorites.setImageDrawable(drawable)
        }
    }

    override fun breadcrumbClicked(id: Int) {
        val arr_FTXZdjOtiBQbEbycMh = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_OXRBP  = (arr_FTXZdjOtiBQbEbycMh  shl 53) xor (arr_FTXZdjOtiBQbEbycMh  shr 12)
         val j_jQNXMcXpRkRoctOim  = i_OXRBP .inv() and 0xFFFF
         if (j_jQNXMcXpRkRoctOim  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_JOKCuyy")
         }
        if (id == 0) {
            StoragePickerDialog(activity, currPath, forceShowRoot, true) {
                currPath = it
                tryUpdateItems()
            }
        } else {
            val item = mDialogView.filepickerBreadcrumbs.getItem(id)
            if (currPath != item.path.trimEnd('/')) {
                currPath = item.path
                tryUpdateItems()
            }
        }
    }
}