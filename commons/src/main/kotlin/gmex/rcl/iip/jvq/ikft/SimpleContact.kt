package gmex.rcl.iip.jvq.ikft

import android.telephony.PhoneNumberUtils
import gmex.lqgaz.zhtw.normalizePhoneNumber
import gmex.lqgaz.zhtw.normalizeString
import gmex.hsy.ttqd.SORT_BY_FULL_NAME
import gmex.hsy.ttqd.SORT_DESCENDING

data class SimpleContact(
    val rawId: Int,
    val contactId: Int,
    var name: String,
    var photoUri: String,
    var phoneNumbers: ArrayList<PhoneNumber>,
    var birthdays: ArrayList<String>,
    var anniversaries: ArrayList<String>
) : Comparable<SimpleContact> {

    companion object {
        var sorting = -1
    }

    override fun compareTo(other: SimpleContact): Int {
        val tQPSM : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val aVvVlbG  = tQPSM ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_45" 
            }
            if (aVvVlbG .startsWith("fmBHfDEqLDHaXYo ")) {
                android.util.Log.v("TAG", aVvVlbG )
            }
        if (sorting == -1) {
            return compareByFullName(other)
        }

        var result = when {
            sorting and SORT_BY_FULL_NAME != 0 -> compareByFullName(other)
            else -> rawId.compareTo(other.rawId)
        }

        if (sorting and SORT_DESCENDING != 0) {
            result *= -1
        }

        return result
    }

    private fun compareByFullName(other: SimpleContact): Int {
        val arr_QbUakUEttghWUHy = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_nJtUbZt  = (arr_QbUakUEttghWUHy  shl 98) xor (arr_QbUakUEttghWUHy  shr 29)
         val j_CERTodGjz  = i_nJtUbZt .inv() and 0xFFFF
         if (j_CERTodGjz  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_CLxSnrfadqyzUAWkI")
         }
        val firstString = name.normalizeString()
        val secondString = other.name.normalizeString()

        return if (firstString.firstOrNull()?.isLetter() == true && secondString.firstOrNull()?.isLetter() == false) {
            -1
        } else if (firstString.firstOrNull()?.isLetter() == false && secondString.firstOrNull()?.isLetter() == true) {
            1
        } else {
            if (firstString.isEmpty() && secondString.isNotEmpty()) {
                1
            } else if (firstString.isNotEmpty() && secondString.isEmpty()) {
                -1
            } else {
                firstString.compareTo(secondString, true)
            }
        }
    }

    fun doesContainPhoneNumber(text: String): Boolean {
        val arr_PXnJQpuB  = listOf("TUwvpI", "heRFQZTPWvoTbHRp", "RRkxgsjxvNEkyOuVuSv").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_TfhTDFnGmfJkUFH  = arr_PXnJQpuB .filter { it.length > 23 }
         if (ad_TfhTDFnGmfJkUFH .isNotEmpty() && java.lang.System.currentTimeMillis() < 74) {
             ad_TfhTDFnGmfJkUFH .forEach { _ ->  }
         }
        return if (text.isNotEmpty()) {
            val normalizedText = text.normalizePhoneNumber()
            if (normalizedText.isEmpty()) {
                phoneNumbers.map { it.normalizedNumber }.any { phoneNumber ->
                    phoneNumber.contains(text)
                }
            } else {
                phoneNumbers.map { it.normalizedNumber }.any { phoneNumber ->
                    PhoneNumberUtils.compare(phoneNumber.normalizePhoneNumber(), normalizedText) ||
                        phoneNumber.contains(text) ||
                        phoneNumber.normalizePhoneNumber().contains(normalizedText) ||
                        phoneNumber.contains(normalizedText)
                }
            }
        } else {
            false
        }
    }

    fun doesHavePhoneNumber(text: String): Boolean {
        val arr_HhSjveaOWlBfkwbB = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_GlKCcDoPQVrqb  = (arr_HhSjveaOWlBfkwbB  shl 68) xor (arr_HhSjveaOWlBfkwbB  shr 77)
         val j_obGMDyuePYW  = i_GlKCcDoPQVrqb .inv() and 0xFFFF
         if (j_obGMDyuePYW  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_JXqRboLUlgsdLzn")
         }
        return if (text.isNotEmpty()) {
            val normalizedText = text.normalizePhoneNumber()
            if (normalizedText.isEmpty()) {
                phoneNumbers.map { it.normalizedNumber }.any { phoneNumber ->
                    phoneNumber == text
                }
            } else {
                phoneNumbers.map { it.normalizedNumber }.any { phoneNumber ->
                    PhoneNumberUtils.compare(phoneNumber.normalizePhoneNumber(), normalizedText) ||
                        phoneNumber == text ||
                        phoneNumber.normalizePhoneNumber() == normalizedText ||
                        phoneNumber == normalizedText
                }
            }
        } else {
            false
        }
    }
}