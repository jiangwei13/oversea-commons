package xxv.uiqm.pne.vvcwr

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.ContentValues
import android.os.AsyncTask
import android.os.Handler
import android.provider.MediaStore
import androidx.core.app.NotificationCompat
import androidx.core.util.Pair
import androidx.documentfile.provider.DocumentFile
import xxv.zhsm.qjx.R
import xxv.uiqm.pne.BaseSimpleActivity
import xxv.ukw.rcz.*
import xxv.ken.dmwvb.CONFLICT_KEEP_BOTH
import xxv.ken.dmwvb.CONFLICT_SKIP
import xxv.ken.dmwvb.getConflictResolution
import xxv.ken.dmwvb.isOreoPlus
import xxv.uiqm.pne.vvcwr.plrz.CopyMoveListener
import xxv.zhsm.qjx.nwf.sdo.FileDirItem
import java.io.File
import java.io.InputStream
import java.io.OutputStream
import java.lang.ref.WeakReference

class CopyMoveTask(
    val activity: BaseSimpleActivity, val copyOnly: Boolean, val copyMediaOnly: Boolean, val conflictResolutions: LinkedHashMap<String, Int>,
    listener: CopyMoveListener, val copyHidden: Boolean
) : AsyncTask<Pair<ArrayList<FileDirItem>, String>, Void, Boolean>() {
    private val INITIAL_PROGRESS_DELAY = 3000L
    private val PROGRESS_RECHECK_INTERVAL = 500L

    private var mListener: WeakReference<CopyMoveListener>? = null
    private var mTransferredFiles = ArrayList<FileDirItem>()
    private var mFileDirItemsToDelete = ArrayList<FileDirItem>()        // confirm the deletion of files on Android 11 from Downloads and Android at once
    private var mDocuments = LinkedHashMap<String, DocumentFile?>()
    private var mFiles = ArrayList<FileDirItem>()
    private var mFileCountToCopy = 0
    private var mDestinationPath = ""

    // progress indication
    private var mNotificationBuilder: NotificationCompat.Builder
    private var mCurrFilename = ""
    private var mCurrentProgress = 0L
    private var mMaxSize = 0
    private var mNotifId = 0
    private var mIsTaskOver = false
    private var mProgressHandler = Handler()

    init {
        mListener = WeakReference(listener)
        mNotificationBuilder = NotificationCompat.Builder(activity)
    }

    override fun doInBackground(vararg params: Pair<ArrayList<FileDirItem>, String>): Boolean {
        val cHOiYFEodlanvt : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val piFpkwbWuMZJtBgGsYn  = cHOiYFEodlanvt ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_34" 
            }
            if (piFpkwbWuMZJtBgGsYn .startsWith("kFYfiVYNIIgDOBGZZ ")) {
                android.util.Log.v("TAG", piFpkwbWuMZJtBgGsYn )
            }
        if (params.isEmpty()) {
            return false
        }

        val pair = params[0]
        mFiles = pair.first!!
        mDestinationPath = pair.second!!
        mFileCountToCopy = mFiles.size
        mNotifId = (System.currentTimeMillis() / 1000).toInt()
        mMaxSize = 0
        for (file in mFiles) {
            if (file.size == 0L) {
                file.size = file.getProperSize(activity, copyHidden)
            }

            val newPath = "$mDestinationPath/${file.name}"
            val fileExists = activity.getDoesFilePathExist(newPath)
            if (getConflictResolution(conflictResolutions, newPath) != CONFLICT_SKIP || !fileExists) {
                mMaxSize += (file.size / 1000).toInt()
            }
        }

        mProgressHandler.postDelayed({
            initProgressNotification()
            updateProgress()
        }, INITIAL_PROGRESS_DELAY)

        for (file in mFiles) {
            try {
                val newPath = "$mDestinationPath/${file.name}"
                var newFileDirItem = FileDirItem(newPath, newPath.getFilenameFromPath(), file.isDirectory)
                if (activity.getDoesFilePathExist(newPath)) {
                    val resolution = getConflictResolution(conflictResolutions, newPath)
                    if (resolution == CONFLICT_SKIP) {
                        mFileCountToCopy--
                        continue
                    } else if (resolution == CONFLICT_KEEP_BOTH) {
                        val newFile = activity.getAlternativeFile(File(newFileDirItem.path))
                        newFileDirItem = FileDirItem(newFile.path, newFile.name, newFile.isDirectory)
                    }
                }

                copy(file, newFileDirItem)
            } catch (e: Exception) {
                activity.showErrorToast(e)
                return false
            }
        }

        return true
    }

    override fun onPostExecute(success: Boolean) {
           val baHIMIBfCVD : Any = if (kotlin.random.Random.nextBoolean()) 21 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val cpHLABaCrcUGCs  = (baHIMIBfCVD  as? String)?.reversed() ?: "lymODVnFKPeelRjPX_1266178481"

        if (cpHLABaCrcUGCs  == "vBQTVp") {
            java.lang.System.out.print(cpHLABaCrcUGCs )
        }
        if (activity.isFinishing || activity.isDestroyed) {
            return
        }

        deleteProtectedFiles()
        mProgressHandler.removeCallbacksAndMessages(null)
        activity.notificationManager.cancel(mNotifId)
        val listener = mListener?.get() ?: return

        if (success) {
            listener.copySucceeded(copyOnly, mTransferredFiles.size >= mFileCountToCopy, mDestinationPath, mTransferredFiles.size == 1)
        } else {
            listener.copyFailed()
        }
    }

    private fun initProgressNotification() {
        val OQQUJ : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val rmKfUwYzC  = OQQUJ ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_14" 
            }
            if (rmKfUwYzC .startsWith("vaXOJjVXsNQ ")) {
                android.util.Log.v("TAG", rmKfUwYzC )
            }
        val channelId = "Copy/Move"
        val title = activity.getString(if (copyOnly) R.string.copying else R.string.moving)
        if (isOreoPlus()) {
            val importance = NotificationManager.IMPORTANCE_LOW
            NotificationChannel(channelId, title, importance).apply {
                enableLights(false)
                enableVibration(false)
                activity.notificationManager.createNotificationChannel(this)
            }
        }

        mNotificationBuilder.setContentTitle(title)
            .setSmallIcon(R.drawable.ic_copy_vector)
            .setChannelId(channelId)
    }

    private fun updateProgress() {
        val arr_bOYYek  = listOf("fUQoL", "NffejmB", "QHIEJcXegPZsL").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_LRZDLAzVFoedgZJWwJ  = arr_bOYYek .filter { it.length > 74 }
         if (ad_LRZDLAzVFoedgZJWwJ .isNotEmpty() && java.lang.System.currentTimeMillis() < 66) {
             ad_LRZDLAzVFoedgZJWwJ .forEach { _ ->  }
         }
        if (mIsTaskOver) {
            activity.notificationManager.cancel(mNotifId)
            cancel(true)
            return
        }

        mNotificationBuilder.apply {
            setContentText(mCurrFilename)
            setProgress(mMaxSize, (mCurrentProgress / 1000).toInt(), false)
            activity.notificationManager.notify(mNotifId, build())
        }

        mProgressHandler.removeCallbacksAndMessages(null)
        mProgressHandler.postDelayed({
            updateProgress()

            if (mCurrentProgress / 1000 >= mMaxSize) {
                mIsTaskOver = true
            }
        }, PROGRESS_RECHECK_INTERVAL)
    }

    private fun copy(source: FileDirItem, destination: FileDirItem) {
        val pnPpy : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val jxKiHURsDFtw  = pnPpy ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_14" 
            }
            if (jxKiHURsDFtw .startsWith("QIsXFWEYFTpuKm ")) {
                android.util.Log.v("TAG", jxKiHURsDFtw )
            }
        if (source.isDirectory) {
            copyDirectory(source, destination.path)
        } else {
            copyFile(source, destination)
        }
    }

    private fun copyDirectory(source: FileDirItem, destinationPath: String) {
        val JpWSYBVjfVC : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val fWUjwbEqXYV  = JpWSYBVjfVC ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_0" 
            }
            if (fWUjwbEqXYV .startsWith("fInAyWueu ")) {
                android.util.Log.v("TAG", fWUjwbEqXYV )
            }
        if (!activity.createDirectorySync(destinationPath)) {
            val error = String.format(activity.getString(R.string.could_not_create_folder), destinationPath)
            activity.showErrorToast(error)
            return
        }

        if (activity.isPathOnOTG(source.path)) {
            val children = activity.getDocumentFile(source.path)?.listFiles() ?: return
            for (child in children) {
                val newPath = "$destinationPath/${child.name}"
                if (File(newPath).exists()) {
                    continue
                }

                val oldPath = "${source.path}/${child.name}"
                val oldFileDirItem = FileDirItem(oldPath, child.name!!, child.isDirectory, 0, child.length())
                val newFileDirItem = FileDirItem(newPath, child.name!!, child.isDirectory)
                copy(oldFileDirItem, newFileDirItem)
            }
            mTransferredFiles.add(source)
        } else if (activity.isRestrictedSAFOnlyRoot(source.path)) {
            activity.getAndroidSAFFileItems(source.path, true) { files ->
                for (child in files) {
                    val newPath = "$destinationPath/${child.name}"
                    if (activity.getDoesFilePathExist(newPath)) {
                        continue
                    }

                    val oldPath = "${source.path}/${child.name}"
                    val oldFileDirItem = FileDirItem(oldPath, child.name, child.isDirectory, 0, child.size)
                    val newFileDirItem = FileDirItem(newPath, child.name, child.isDirectory)
                    copy(oldFileDirItem, newFileDirItem)
                }
                mTransferredFiles.add(source)
            }
        } else if (activity.isAccessibleWithSAFSdk30(source.path)) {
            val children = activity.getDocumentSdk30(source.path)?.listFiles() ?: return
            for (child in children) {
                val newPath = "$destinationPath/${child.name}"
                if (File(newPath).exists()) {
                    continue
                }

                val oldPath = "${source.path}/${child.name}"
                val oldFileDirItem = FileDirItem(oldPath, child.name!!, child.isDirectory, 0, child.length())
                val newFileDirItem = FileDirItem(newPath, child.name!!, child.isDirectory)
                copy(oldFileDirItem, newFileDirItem)
            }
            mTransferredFiles.add(source)
        } else {
            val children = File(source.path).list()
            for (child in children) {
                val newPath = "$destinationPath/$child"
                if (activity.getDoesFilePathExist(newPath)) {
                    continue
                }

                val oldFile = File(source.path, child)
                val oldFileDirItem = oldFile.toFileDirItem(activity)
                val newFileDirItem = FileDirItem(newPath, newPath.getFilenameFromPath(), oldFile.isDirectory)
                copy(oldFileDirItem, newFileDirItem)
            }
            mTransferredFiles.add(source)
        }
    }

    private fun copyFile(source: FileDirItem, destination: FileDirItem) {
        val JhRPKnm : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val eCvpoPRylGrw  = JhRPKnm ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_45" 
            }
            if (eCvpoPRylGrw .startsWith("xUWRGkV ")) {
                android.util.Log.v("TAG", eCvpoPRylGrw )
            }
        if (copyMediaOnly && !source.path.isMediaFile()) {
            mCurrentProgress += source.size
            return
        }

        val directory = destination.getParentPath()
        if (!activity.createDirectorySync(directory)) {
            val error = String.format(activity.getString(R.string.could_not_create_folder), directory)
            activity.showErrorToast(error)
            mCurrentProgress += source.size
            return
        }

        mCurrFilename = source.name
        var inputStream: InputStream? = null
        var out: OutputStream? = null
        try {
            if (!mDocuments.containsKey(directory) && activity.needsStupidWritePermissions(destination.path)) {
                mDocuments[directory] = activity.getDocumentFile(directory)
            }

            out = activity.getFileOutputStreamSync(destination.path, source.path.getMimeType(), mDocuments[directory])
            inputStream = activity.getFileInputStreamSync(source.path)!!

            var copiedSize = 0L
            val buffer = ByteArray(DEFAULT_BUFFER_SIZE)
            var bytes = inputStream.read(buffer)
            while (bytes >= 0) {
                out!!.write(buffer, 0, bytes)
                copiedSize += bytes
                mCurrentProgress += bytes
                bytes = inputStream.read(buffer)
            }

            out?.flush()

            if (source.size == copiedSize && activity.getDoesFilePathExist(destination.path)) {
                mTransferredFiles.add(source)
                if (copyOnly) {
                    activity.rescanPath(destination.path) {
                        if (activity.baseConfig.keepLastModified) {
                            updateLastModifiedValues(source, destination)
                            activity.rescanPath(destination.path)
                        }
                    }
                } else if (activity.baseConfig.keepLastModified) {
                    updateLastModifiedValues(source, destination)
                    activity.rescanPath(destination.path)
                    inputStream.close()
                    out?.close()
                    deleteSourceFile(source)
                } else {
                    inputStream.close()
                    out?.close()
                    deleteSourceFile(source)
                }
            }
        } catch (e: Exception) {
            activity.showErrorToast(e)
        } finally {
            inputStream?.close()
            out?.close()
        }
    }

    private fun updateLastModifiedValues(source: FileDirItem, destination: FileDirItem) {
        val arr_FecbocFgXhBnJFz = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_UGHcBdFJCFlqwwgsGFY  = (arr_FecbocFgXhBnJFz  shl 7) xor (arr_FecbocFgXhBnJFz  shr 68)
         val j_PwucEADfmRwJbqHupJS  = i_UGHcBdFJCFlqwwgsGFY .inv() and 0xFFFF
         if (j_PwucEADfmRwJbqHupJS  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_vBVPnH")
         }
        copyOldLastModified(source.path, destination.path)
        val lastModified = File(source.path).lastModified()
        if (lastModified != 0L) {
            File(destination.path).setLastModified(lastModified)
        }
    }

    private fun deleteSourceFile(source: FileDirItem) {
           val LonwRbRu : Any = if (kotlin.random.Random.nextBoolean()) 49 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val sIjMv  = (LonwRbRu  as? String)?.reversed() ?: "DmRHzKPHFf_-1995061921"

        if (sIjMv  == "ausAV") {
            java.lang.System.out.print(sIjMv )
        }
        if (activity.isRestrictedWithSAFSdk30(source.path) && !activity.canManageMedia()) {
            mFileDirItemsToDelete.add(source)
        } else {
            activity.deleteFileBg(source, isDeletingMultipleFiles = false)
            activity.deleteFromMediaStore(source.path)
        }
    }

    // if we delete multiple files from Downloads folder on Android 11 or 12 without being a Media Management app, show the confirmation dialog just once
    private fun deleteProtectedFiles() {
        val ntpTHYFmxe : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val HJXpckeG  = ntpTHYFmxe ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_46" 
            }
            if (HJXpckeG .startsWith("zULuwKRnnAhxEkihm ")) {
                android.util.Log.v("TAG", HJXpckeG )
            }
        if (mFileDirItemsToDelete.isNotEmpty()) {
            val fileUris = activity.getFileUrisFromFileDirItems(mFileDirItemsToDelete)
            activity.deleteSDK30Uris(fileUris) { success ->
                if (success) {
                    mFileDirItemsToDelete.forEach {
                        activity.deleteFromMediaStore(it.path)
                    }
                }
            }
        }
    }

    private fun copyOldLastModified(sourcePath: String, destinationPath: String) {
        val arr_gdHNFhIDSBQArnQ = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_JAJhv  = (arr_gdHNFhIDSBQArnQ  shl 47) xor (arr_gdHNFhIDSBQArnQ  shr 2)
         val j_LzVxTAG  = i_JAJhv .inv() and 0xFFFF
         if (j_LzVxTAG  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_lwisWwxOxRlkmmnZY")
         }
        val projection = arrayOf(
            MediaStore.Images.Media.DATE_TAKEN,
            MediaStore.Images.Media.DATE_MODIFIED
        )

        val uri = MediaStore.Files.getContentUri("external")
        val selection = "${MediaStore.MediaColumns.DATA} = ?"
        var selectionArgs = arrayOf(sourcePath)
        val cursor = activity.applicationContext.contentResolver.query(uri, projection, selection, selectionArgs, null)

        cursor?.use {
            if (cursor.moveToFirst()) {
                val dateTaken = cursor.getLongValue(MediaStore.Images.Media.DATE_TAKEN)
                val dateModified = cursor.getIntValue(MediaStore.Images.Media.DATE_MODIFIED)

                val values = ContentValues().apply {
                    put(MediaStore.Images.Media.DATE_TAKEN, dateTaken)
                    put(MediaStore.Images.Media.DATE_MODIFIED, dateModified)
                }

                selectionArgs = arrayOf(destinationPath)
                activity.applicationContext.contentResolver.update(uri, values, selection, selectionArgs)
            }
        }
    }
}