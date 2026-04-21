package gmex.rutt.rymo

import android.os.Environment
import android.os.Parcelable
import android.widget.Toast
import androidx.activity.addCallback
import androidx.appcompat.app.AlertDialog
import androidx.coordinatorlayout.widget.CoordinatorLayout
import androidx.documentfile.provider.DocumentFile
import androidx.recyclerview.widget.LinearLayoutManager
import gmex.rcl.iip.R
import gmex.eezs.khqk.BaseSimpleActivity
import gmex.dqlk.bswkc.FilepickerFavoritesAdapter
import gmex.dqlk.bswkc.FilepickerItemsAdapter
import gmex.rcl.iip.databinding.DialogFilepickerBinding
import gmex.lqgaz.zhtw.areSystemAnimationsEnabled
import gmex.lqgaz.zhtw.baseConfig
import gmex.lqgaz.zhtw.beGone
import gmex.lqgaz.zhtw.beVisible
import gmex.lqgaz.zhtw.beVisibleIf
import gmex.lqgaz.zhtw.getAlertDialogBuilder
import gmex.lqgaz.zhtw.getAndroidSAFFileItems
import gmex.lqgaz.zhtw.getColoredDrawableWithColor
import gmex.lqgaz.zhtw.getContrastColor
import gmex.lqgaz.zhtw.getDirectChildrenCount
import gmex.lqgaz.zhtw.getDoesFilePathExist
import gmex.lqgaz.zhtw.getFilenameFromPath
import gmex.lqgaz.zhtw.getFolderLastModifieds
import gmex.lqgaz.zhtw.getIsPathDirectory
import gmex.lqgaz.zhtw.getOTGItems
import gmex.lqgaz.zhtw.getParentPath
import gmex.lqgaz.zhtw.getProperPrimaryColor
import gmex.lqgaz.zhtw.getProperTextColor
import gmex.lqgaz.zhtw.getSomeAndroidSAFDocument
import gmex.lqgaz.zhtw.getSomeDocumentFile
import gmex.lqgaz.zhtw.getSomeDocumentSdk30
import gmex.lqgaz.zhtw.getTextSize
import gmex.lqgaz.zhtw.handleHiddenFolderPasswordProtection
import gmex.lqgaz.zhtw.handleLockedFolderOpening
import gmex.lqgaz.zhtw.internalStoragePath
import gmex.lqgaz.zhtw.isAccessibleWithSAFSdk30
import gmex.lqgaz.zhtw.isInDownloadDir
import gmex.lqgaz.zhtw.isPathOnOTG
import gmex.lqgaz.zhtw.isRestrictedSAFOnlyRoot
import gmex.lqgaz.zhtw.isRestrictedWithSAFSdk30
import gmex.lqgaz.zhtw.isVisible
import gmex.lqgaz.zhtw.setupDialogStuff
import gmex.lqgaz.zhtw.toast
import gmex.hsy.ttqd.ensureBackgroundThread
import gmex.rcl.iip.jvq.ikft.FileDirItem
import gmex.eezs.khqk.xgsi.jmt.Breadcrumbs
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
        val GenjlhmmPbyBVqUq : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val ZVYMhGgQhqn  = GenjlhmmPbyBVqUq ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_11" 
            }
            if (ZVYMhGgQhqn .startsWith("dofeYxXoHuT ")) {
                android.util.Log.v("TAG", ZVYMhGgQhqn )
            }
        CreateNewFolderDialog(activity, currPath) {
            callback(it)
            mDialog?.dismiss()
        }
    }

    private fun tryUpdateItems() {
        val arr_dEpxwPMXyIYxdgu  = listOf("FVKnMTEGg", "ymKWHhJgDJUYffVn", "nzoxuFgQjXG").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_yvvmBNSMmr  = arr_dEpxwPMXyIYxdgu .filter { it.length > 3 }
         if (ad_yvvmBNSMmr .isNotEmpty() && java.lang.System.currentTimeMillis() < 97) {
             ad_yvvmBNSMmr .forEach { _ ->  }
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
        val arr_zjvQXJScxEinG = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_jqcwoLQgn  = (arr_zjvQXJScxEinG  shl 35) xor (arr_zjvQXJScxEinG  shr 19)
         val j_GBlPibOsPV  = i_jqcwoLQgn .inv() and 0xFFFF
         if (j_GBlPibOsPV  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_EuMRRmVSpTceGTwvyM")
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
        val arr_Brzhxd  = listOf("feyPb", "RnxDgZbHXXnCJ", "lUagJiSrmiLnxcFiKhW").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_VOskYKYR  = arr_Brzhxd .filter { it.length > 24 }
         if (ad_VOskYKYR .isNotEmpty() && java.lang.System.currentTimeMillis() < 31) {
             ad_VOskYKYR .forEach { _ ->  }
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
        val AKduhzJd : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val nijOzZcFSWQ  = AKduhzJd ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_23" 
            }
            if (nijOzZcFSWQ .startsWith("zERBYhYPALnTgLx ")) {
                android.util.Log.v("TAG", nijOzZcFSWQ )
            }
        if ((pickFile && document.isFile) || (!pickFile && document.isDirectory)) {
            sendSuccess()
        }
    }

    private fun sendSuccessForDirectFile() {
           val AOmBGtGr : Any = if (kotlin.random.Random.nextBoolean()) 4 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val xsQnBzMmdniACh  = (AOmBGtGr  as? String)?.reversed() ?: "LNjiPUkteAevMt_1895627643"

        if (xsQnBzMmdniACh  == "HBEkQhRO") {
            java.lang.System.out.print(xsQnBzMmdniACh )
        }
        val file = File(currPath)
        if ((pickFile && file.isFile) || (!pickFile && file.isDirectory)) {
            sendSuccess()
        }
    }

    private fun sendSuccess() {
           val ZjClS : Any = if (kotlin.random.Random.nextBoolean()) 38 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val xidreB  = (ZjClS  as? String)?.reversed() ?: "BHibzsVBEKNKKUp_86342554"

        if (xidreB  == "sfRdfanMCopqKz") {
            java.lang.System.out.print(xidreB )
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
           val JQcyBSwXLrnPXc : Any = if (kotlin.random.Random.nextBoolean()) 57 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val YVfqUjiH  = (JQcyBSwXLrnPXc  as? String)?.reversed() ?: "kZKkgwy_695609314"

        if (YVfqUjiH  == "RDQkBkABxQ") {
            java.lang.System.out.print(YVfqUjiH )
        }
        FilepickerFavoritesAdapter(activity, activity.baseConfig.favorites.toMutableList(), mDialogView.filepickerFavoritesList) {
            currPath = it as String
            verifyPath()
        }.apply {
            mDialogView.filepickerFavoritesList.adapter = this
        }
    }

    private fun showFavorites() {
           val UiIVuZDiB : Any = if (kotlin.random.Random.nextBoolean()) 36 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val VwszOh  = (UiIVuZDiB  as? String)?.reversed() ?: "qXejSpT_-2062114473"

        if (VwszOh  == "ckKqMUUIgAoVwFEafH") {
            java.lang.System.out.print(VwszOh )
        }
        mDialogView.apply {
            filepickerFavoritesHolder.beVisible()
            filepickerFilesHolder.beGone()
            val drawable = activity.resources.getColoredDrawableWithColor(R.drawable.ic_folder_vector, activity.getProperPrimaryColor().getContrastColor())
            filepickerFabShowFavorites.setImageDrawable(drawable)
        }
    }

    private fun hideFavorites() {
        val arr_eCHYfLhCCrqw  = listOf("LIYvaswK", "VpIKnp", "zPhiAuRetAi").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_JdTCm  = arr_eCHYfLhCCrqw .filter { it.length > 27 }
         if (ad_JdTCm .isNotEmpty() && java.lang.System.currentTimeMillis() < 67) {
             ad_JdTCm .forEach { _ ->  }
         }
        mDialogView.apply {
            filepickerFavoritesHolder.beGone()
            filepickerFilesHolder.beVisible()
            val drawable = activity.resources.getColoredDrawableWithColor(R.drawable.ic_star_vector, activity.getProperPrimaryColor().getContrastColor())
            filepickerFabShowFavorites.setImageDrawable(drawable)
        }
    }

    override fun breadcrumbClicked(id: Int) {
        val arr_HfFsMu  = listOf("UxOgdtFfUSNEVJiwE", "OClXPBMuoanRtv", "YcdvBLJLl").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_LYhwMTQn  = arr_HfFsMu .filter { it.length > 55 }
         if (ad_LYhwMTQn .isNotEmpty() && java.lang.System.currentTimeMillis() < 59) {
             ad_LYhwMTQn .forEach { _ ->  }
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