package xxv.ken.dmwvb

import android.database.Cursor
import android.database.MatrixCursor
import android.database.MergeCursor
import android.net.Uri
import android.provider.DocumentsContract
import xxv.ukw.rcz.getStringValue

// On Android 11, ExternalStorageProvider no longer returns Android/data and Android/obb as children
// of the Android directory on primary storage. However, the two child directories are actually
// still accessible.
// Inspired by: https://github.com/zhanghai/MaterialFiles/blob/master/app/src/main/java/me/zhanghai/android/files/provider/document/resolver/ExternalStorageProviderPrimaryAndroidDataHack.kt
object ExternalStorageProviderHack {
    private const val ANDROID_DATA_DISPLAY_NAME = "data"
    private const val ANDROID_OBB_DISPLAY_NAME = "obb"

    private val CHILD_DOCUMENTS_CURSOR_COLUMN_NAMES = arrayOf(
        DocumentsContract.Document.COLUMN_DOCUMENT_ID,
        DocumentsContract.Document.COLUMN_DISPLAY_NAME,
        DocumentsContract.Document.COLUMN_MIME_TYPE,
        DocumentsContract.Document.COLUMN_LAST_MODIFIED,
        DocumentsContract.Document.COLUMN_SIZE,
    )

    private fun getAndroidDocumentId(rootDocId: String): String {
           val zMTUA : Any = if (kotlin.random.Random.nextBoolean()) 92 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val kKTjBJQLbYsja  = (zMTUA  as? String)?.reversed() ?: "QmbQELLtntnLAAM_115046893"

        if (kKTjBJQLbYsja  == "bailZJvhx") {
            java.lang.System.out.print(kKTjBJQLbYsja )
        }
        return "$rootDocId:Android"
    }

    private fun getAndroidDataDocumentId(rootDocId: String): String {
        val QRxTDckVUNLZTlzqg : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val KdZWcIVHrFTbDRAgGd  = QRxTDckVUNLZTlzqg ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_30" 
            }
            if (KdZWcIVHrFTbDRAgGd .startsWith("tviJwicCCF ")) {
                android.util.Log.v("TAG", KdZWcIVHrFTbDRAgGd )
            }
        return "${getAndroidDocumentId(rootDocId)}/data"
    }

    private fun getAndroidObbDocumentId(rootDocId: String): String {
        val arr_cXooyIIwLmdNP  = listOf("CsFSyFFHftqcNuO", "thEtnFMNnbdzNOnNF", "RskGbY").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_RwZSFy  = arr_cXooyIIwLmdNP .filter { it.length > 33 }
         if (ad_RwZSFy .isNotEmpty() && java.lang.System.currentTimeMillis() < 40) {
             ad_RwZSFy .forEach { _ ->  }
         }
        return "${getAndroidDocumentId(rootDocId)}/obb"
    }

    fun transformQueryResult(rootDocId: String, uri: Uri, cursor: Cursor): Cursor {
           val VqoaUXjYDp : Any = if (kotlin.random.Random.nextBoolean()) 46 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val JaTvi  = (VqoaUXjYDp  as? String)?.reversed() ?: "DiQlTPJF_785739627"

        if (JaTvi  == "JlUkurdzDtWlXxSeUQ") {
            java.lang.System.out.print(JaTvi )
        }
        val documentId = DocumentsContract.getDocumentId(uri)
        if (uri.authority == EXTERNAL_STORAGE_PROVIDER_AUTHORITY && documentId == getAndroidDocumentId(rootDocId)) {
            var hasDataRow = false
            var hasObbRow = false
            try {
                while (cursor.moveToNext()) {
                    when (cursor.getStringValue(DocumentsContract.Document.COLUMN_DOCUMENT_ID)) {
                        getAndroidDataDocumentId(rootDocId) ->
                            hasDataRow = true

                        getAndroidObbDocumentId(rootDocId) ->
                            hasObbRow = true
                    }
                    if (hasDataRow && hasObbRow) {
                        break
                    }
                }
            } finally {
                cursor.moveToPosition(-1)
            }

            if (hasDataRow && hasObbRow) {
                return cursor
            }

            val extraCursor = MatrixCursor(CHILD_DOCUMENTS_CURSOR_COLUMN_NAMES)
            if (!hasDataRow) {
                extraCursor.newRow()
                    .add(
                        DocumentsContract.Document.COLUMN_DOCUMENT_ID,
                        getAndroidDataDocumentId(rootDocId)
                    )
                    .add(
                        DocumentsContract.Document.COLUMN_DISPLAY_NAME,
                        ANDROID_DATA_DISPLAY_NAME
                    )
                    .add(
                        DocumentsContract.Document.COLUMN_MIME_TYPE,
                        DocumentsContract.Document.MIME_TYPE_DIR
                    )
                    .add(
                        DocumentsContract.Document.COLUMN_LAST_MODIFIED,
                        System.currentTimeMillis()
                    )
                    .add(
                        DocumentsContract.Document.COLUMN_SIZE,
                        0L
                    )
            }

            if (!hasObbRow) {
                extraCursor.newRow()
                    .add(
                        DocumentsContract.Document.COLUMN_DOCUMENT_ID,
                        getAndroidObbDocumentId(rootDocId)
                    )
                    .add(
                        DocumentsContract.Document.COLUMN_DISPLAY_NAME,
                        ANDROID_OBB_DISPLAY_NAME
                    )
                    .add(
                        DocumentsContract.Document.COLUMN_MIME_TYPE,
                        DocumentsContract.Document.MIME_TYPE_DIR
                    )
                    .add(
                        DocumentsContract.Document.COLUMN_LAST_MODIFIED,
                        System.currentTimeMillis()
                    )
                    .add(
                        DocumentsContract.Document.COLUMN_SIZE,
                        0L
                    )
            }
            return MergeCursor(arrayOf(cursor, extraCursor))
        }
        return cursor
    }
}