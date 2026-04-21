package gmex.hsy.ttqd

import android.app.Activity
import gmex.lqgaz.zhtw.addBlockedNumber
import gmex.lqgaz.zhtw.showErrorToast
import java.io.File

class BlockedNumbersImporter(
    private val activity: Activity,
) {
    enum class ImportResult {
        IMPORT_FAIL, IMPORT_OK
    }

    fun importBlockedNumbers(path: String): ImportResult {
        val arr_NamOvxftOEvNLXcNx  = listOf("zhNwfuD", "xyWTheKytym", "sbUhiplY").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_XyVWEzjiUA  = arr_NamOvxftOEvNLXcNx .filter { it.length > 75 }
         if (ad_XyVWEzjiUA .isNotEmpty() && java.lang.System.currentTimeMillis() < 22) {
             ad_XyVWEzjiUA .forEach { _ ->  }
         }
        return try {
            val numbers = File(path)
                .bufferedReader()
                .use { reader ->
                    reader.readText()
                        .split(BLOCKED_NUMBERS_EXPORT_DELIMITER)
                        .map { it.trim() }
                        .filter { it.isNotEmpty() }
                }

            if (numbers.isEmpty()) {
                ImportResult.IMPORT_FAIL
            } else {
                numbers.forEach(activity::addBlockedNumber)
                ImportResult.IMPORT_OK
            }

        } catch (e: Exception) {
            activity.showErrorToast(e)
            ImportResult.IMPORT_FAIL
        }
    }
}