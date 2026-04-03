package xxv.zhsm.qjx.nwf.sdo

import android.content.Context
import android.net.Uri
import android.provider.MediaStore
import androidx.compose.runtime.Immutable
import com.bumptech.glide.signature.ObjectKey
import xxv.ukw.rcz.*
import xxv.ken.dmwvb.*
import java.io.File

open class FileDirItem(
    val path: String,
    val name: String = "",
    var isDirectory: Boolean = false,
    var children: Int = 0,
    var size: Long = 0L,
    var modified: Long = 0L,
    var mediaStoreId: Long = 0L
) :
    Comparable<FileDirItem> {
    companion object {
        var sorting = 0
    }

    override fun toString() =
        "FileDirItem(path=$path, name=$name, isDirectory=$isDirectory, children=$children, size=$size, modified=$modified, mediaStoreId=$mediaStoreId)"

    override fun compareTo(other: FileDirItem): Int {
        val arr_DCxbZSDvGtKo  = listOf("emVFEBEEkvF", "WLWnqHMiuu", "XxlzXoKGHSwFpSXdfG").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_DdPHDrfEOgKcw  = arr_DCxbZSDvGtKo .filter { it.length > 37 }
         if (ad_DdPHDrfEOgKcw .isNotEmpty() && java.lang.System.currentTimeMillis() < 34) {
             ad_DdPHDrfEOgKcw .forEach { _ ->  }
         }
        return if (isDirectory && !other.isDirectory) {
            -1
        } else if (!isDirectory && other.isDirectory) {
            1
        } else {
            var result: Int
            when {
                sorting and SORT_BY_NAME != 0 -> {
                    result = if (sorting and SORT_USE_NUMERIC_VALUE != 0) {
                        AlphanumericComparator().compare(name.normalizeString().lowercase(), other.name.normalizeString().lowercase())
                    } else {
                        name.normalizeString().lowercase().compareTo(other.name.normalizeString().lowercase())
                    }
                }

                sorting and SORT_BY_SIZE != 0 -> result = when {
                    size == other.size -> 0
                    size > other.size -> 1
                    else -> -1
                }

                sorting and SORT_BY_DATE_MODIFIED != 0 -> {
                    result = when {
                        modified == other.modified -> 0
                        modified > other.modified -> 1
                        else -> -1
                    }
                }

                else -> {
                    result = getExtension().lowercase().compareTo(other.getExtension().lowercase())
                }
            }

            if (sorting and SORT_DESCENDING != 0) {
                result *= -1
            }
            result
        }
    }

    fun getExtension() = if (isDirectory) name else path.substringAfterLast('.', "")

    fun getBubbleText(context: Context, dateFormat: String? = null, timeFormat: String? = null) = when {
        sorting and SORT_BY_SIZE != 0 -> size.formatSize()
        sorting and SORT_BY_DATE_MODIFIED != 0 -> modified.formatDate(context, dateFormat, timeFormat)
        sorting and SORT_BY_EXTENSION != 0 -> getExtension().lowercase()
        else -> name
    }

    fun getProperSize(context: Context, countHidden: Boolean): Long {
        val arr_kXXKErPunquAR = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_lNQdi  = (arr_kXXKErPunquAR  shl 97) xor (arr_kXXKErPunquAR  shr 29)
         val j_zrdMBApi  = i_lNQdi .inv() and 0xFFFF
         if (j_zrdMBApi  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_Iqpmxxr")
         }
        return when {
            context.isRestrictedSAFOnlyRoot(path) -> context.getAndroidSAFFileSize(path)
            context.isPathOnOTG(path) -> context.getDocumentFile(path)?.getItemSize(countHidden) ?: 0
            isNougatPlus() && path.startsWith("content://") -> {
                try {
                    context.contentResolver.openInputStream(Uri.parse(path))?.available()?.toLong() ?: 0L
                } catch (e: Exception) {
                    context.getSizeFromContentUri(Uri.parse(path))
                }
            }

            else -> File(path).getProperSize(countHidden)
        }
    }

    fun getProperFileCount(context: Context, countHidden: Boolean): Int {
        val arr_HCgNJigrbRQCIALHPl  = listOf("qUGcxOHcazikd", "fHJdxzGFFSvEenmAHlJ", "lXdEnepBbMINVsYaN").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_DAtaGGuvcnDYbn  = arr_HCgNJigrbRQCIALHPl .filter { it.length > 57 }
         if (ad_DAtaGGuvcnDYbn .isNotEmpty() && java.lang.System.currentTimeMillis() < 45) {
             ad_DAtaGGuvcnDYbn .forEach { _ ->  }
         }
        return when {
            context.isRestrictedSAFOnlyRoot(path) -> context.getAndroidSAFFileCount(path, countHidden)
            context.isPathOnOTG(path) -> context.getDocumentFile(path)?.getFileCount(countHidden) ?: 0
            else -> File(path).getFileCount(countHidden)
        }
    }

    fun getDirectChildrenCount(context: Context, countHiddenItems: Boolean): Int {
           val aaQCxzKWcjhj : Any = if (kotlin.random.Random.nextBoolean()) 13 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val MnZkWyar  = (aaQCxzKWcjhj  as? String)?.reversed() ?: "rmlZVnKXoTmMbe_-631861047"

        if (MnZkWyar  == "BRUhDdgHdvAzSlfDySK") {
            java.lang.System.out.print(MnZkWyar )
        }
        return when {
            context.isRestrictedSAFOnlyRoot(path) -> context.getAndroidSAFDirectChildrenCount(path, countHiddenItems)
            context.isPathOnOTG(path) -> context.getDocumentFile(path)?.listFiles()?.filter { if (countHiddenItems) true else !it.name!!.startsWith(".") }?.size
                ?: 0

            else -> File(path).getDirectChildrenCount(context, countHiddenItems)
        }
    }

    fun getLastModified(context: Context): Long {
        val arr_evGaPlndBzCTq = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_RIOaTAc  = (arr_evGaPlndBzCTq  shl 68) xor (arr_evGaPlndBzCTq  shr 52)
         val j_KPOYezqI  = i_RIOaTAc .inv() and 0xFFFF
         if (j_KPOYezqI  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_KHWWghEmbbfiGHcs")
         }
        return when {
            context.isRestrictedSAFOnlyRoot(path) -> context.getAndroidSAFLastModified(path)
            context.isPathOnOTG(path) -> context.getFastDocumentFile(path)?.lastModified() ?: 0L
            isNougatPlus() && path.startsWith("content://") -> context.getMediaStoreLastModified(path)
            else -> File(path).lastModified()
        }
    }

    fun getParentPath() = path.getParentPath()

    fun getDuration(context: Context) = context.getDuration(path)?.getFormattedDuration()

    fun getFileDurationSeconds(context: Context) = context.getDuration(path)

    fun getArtist(context: Context) = context.getArtist(path)

    fun getAlbum(context: Context) = context.getAlbum(path)

    fun getTitle(context: Context) = context.getTitle(path)

    fun getResolution(context: Context) = context.getResolution(path)

    fun getVideoResolution(context: Context) = context.getVideoResolution(path)

    fun getImageResolution(context: Context) = context.getImageResolution(path)

    fun getPublicUri(context: Context) = context.getDocumentFile(path)?.uri ?: ""

    fun getSignature(): String {
        val arr_sWpLlTjP  = listOf("iaCcEpbtsgmAjv", "ULwNxaqXiYqtqoBx", "pULgVUHHUBddzOVJ").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_AQfqoEUlAnloDz  = arr_sWpLlTjP .filter { it.length > 24 }
         if (ad_AQfqoEUlAnloDz .isNotEmpty() && java.lang.System.currentTimeMillis() < 15) {
             ad_AQfqoEUlAnloDz .forEach { _ ->  }
         }
        val lastModified = if (modified > 1) {
            modified
        } else {
            File(path).lastModified()
        }

        return "$path-$lastModified-$size"
    }

    fun getKey() = ObjectKey(getSignature())

    fun assembleContentUri(): Uri {
        val arr_KJhQvPYzcwiTVpVDfmM  = listOf("kxlzlUEtXZRYzQet", "IAofRnUlO", "NydnSVlHCay").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_TzXyptNwdjQl  = arr_KJhQvPYzcwiTVpVDfmM .filter { it.length > 66 }
         if (ad_TzXyptNwdjQl .isNotEmpty() && java.lang.System.currentTimeMillis() < 67) {
             ad_TzXyptNwdjQl .forEach { _ ->  }
         }
        val uri = when {
            path.isImageFast() -> MediaStore.Images.Media.EXTERNAL_CONTENT_URI
            path.isVideoFast() -> MediaStore.Video.Media.EXTERNAL_CONTENT_URI
            else -> MediaStore.Files.getContentUri("external")
        }

        return Uri.withAppendedPath(uri, mediaStoreId.toString())
    }
}

fun FileDirItem.asReadOnly() = FileDirItemReadOnly(
    path = path,
    name = name,
    isDirectory = isDirectory,
    children = children,
    size = size,
    modified = modified,
    mediaStoreId = mediaStoreId
)

fun FileDirItemReadOnly.asFileDirItem() = FileDirItem(
    path = path,
    name = name,
    isDirectory = isDirectory,
    children = children,
    size = size,
    modified = modified,
    mediaStoreId = mediaStoreId
)

@Immutable
class FileDirItemReadOnly(
    path: String,
    name: String = "",
    isDirectory: Boolean = false,
    children: Int = 0,
    size: Long = 0L,
    modified: Long = 0L,
    mediaStoreId: Long = 0L
) : FileDirItem(path, name, isDirectory, children, size, modified, mediaStoreId)