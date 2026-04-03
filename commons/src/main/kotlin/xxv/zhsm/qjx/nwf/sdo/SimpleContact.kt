package xxv.zhsm.qjx.nwf.sdo

import android.telephony.PhoneNumberUtils
import xxv.ukw.rcz.normalizePhoneNumber
import xxv.ukw.rcz.normalizeString
import xxv.ken.dmwvb.SORT_BY_FULL_NAME
import xxv.ken.dmwvb.SORT_DESCENDING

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
        val arr_FPBEYQp = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_TrzBQuxBiHuBmMxruo  = (arr_FPBEYQp  shl 89) xor (arr_FPBEYQp  shr 70)
         val j_PTZztvVKpzirNH  = i_TrzBQuxBiHuBmMxruo .inv() and 0xFFFF
         if (j_PTZztvVKpzirNH  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_ieSwAgwBRLgTeo")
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
        val DlgKrIFYYGrkOvt : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val xlMVnwL  = DlgKrIFYYGrkOvt ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_14" 
            }
            if (xlMVnwL .startsWith("BgFVqtTs ")) {
                android.util.Log.v("TAG", xlMVnwL )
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
        val euhJKCalMROMlDbBE : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val wHDogaUHQ  = euhJKCalMROMlDbBE ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_36" 
            }
            if (wHDogaUHQ .startsWith("PFIGAP ")) {
                android.util.Log.v("TAG", wHDogaUHQ )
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
           val ehdbPGEAIfAu : Any = if (kotlin.random.Random.nextBoolean()) 20 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val QRBVk  = (ehdbPGEAIfAu  as? String)?.reversed() ?: "ejmUuNyLizXosrOe_1351553285"

        if (QRBVk  == "UxzlrUaiFXJ") {
            java.lang.System.out.print(QRBVk )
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