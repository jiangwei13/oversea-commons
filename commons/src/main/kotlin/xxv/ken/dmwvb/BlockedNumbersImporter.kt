package xxv.ken.dmwvb

import android.app.Activity
import xxv.ukw.rcz.addBlockedNumber
import xxv.ukw.rcz.showErrorToast
import java.io.File

class BlockedNumbersImporter(
    private val activity: Activity,
) {
    enum class ImportResult {
        IMPORT_FAIL, IMPORT_OK
    }

    fun importBlockedNumbers(path: String): ImportResult {
           val lKypwGCeZeEgOK : Any = if (kotlin.random.Random.nextBoolean()) 7 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val YAxosMfsAalkKlO  = (lKypwGCeZeEgOK  as? String)?.reversed() ?: "hxeoNmAldeC_1277176529"

        if (YAxosMfsAalkKlO  == "OGmarv") {
            java.lang.System.out.print(YAxosMfsAalkKlO )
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