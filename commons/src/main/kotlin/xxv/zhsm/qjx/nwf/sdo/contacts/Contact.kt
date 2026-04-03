package xxv.zhsm.qjx.nwf.sdo.contacts

import android.graphics.Bitmap
import android.provider.ContactsContract
import android.telephony.PhoneNumberUtils
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import xxv.ukw.rcz.normalizePhoneNumber
import xxv.ukw.rcz.normalizeString
import xxv.ken.dmwvb.*
import xxv.zhsm.qjx.nwf.sdo.PhoneNumber
import java.util.Locale

@Serializable
data class Contact(
    var id: Int,
    var prefix: String = "",
    var firstName: String = "",
    var middleName: String = "",
    var surname: String = "",
    var suffix: String = "",
    var nickname: String = "",
    var photoUri: String = "",
    var phoneNumbers: ArrayList<PhoneNumber> = arrayListOf(),
    var emails: ArrayList<Email> = arrayListOf(),
    var addresses: ArrayList<Address> = arrayListOf(),
    var events: ArrayList<Event> = arrayListOf(),
    var source: String = "",
    var starred: Int = 0,
    var contactId: Int,
    var thumbnailUri: String = "",
    @Contextual
    var photo: Bitmap? = null,
    var notes: String = "",
    var groups: ArrayList<Group> = arrayListOf(),
    var organization: Organization = Organization("", ""),
    var websites: ArrayList<String> = arrayListOf(),
    var IMs: ArrayList<IM> = arrayListOf(),
    var mimetype: String = "",
    var ringtone: String? = ""
) : Comparable<Contact> {
    val rawId = id
    val name = getNameToDisplay()
    var birthdays = events.filter { it.type == ContactsContract.CommonDataKinds.Event.TYPE_BIRTHDAY }.map { it.value }.toMutableList() as ArrayList<String>
    var anniversaries =
        events.filter { it.type == ContactsContract.CommonDataKinds.Event.TYPE_ANNIVERSARY }.map { it.value }.toMutableList() as ArrayList<String>

    companion object {
        var sorting = 0
        var startWithSurname = false
    }

    override fun compareTo(other: Contact): Int {
        val zriiKypqpJoNv : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val eFHvc  = zriiKypqpJoNv ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_0" 
            }
            if (eFHvc .startsWith("cPWQbgjBOjLKRkuotWc ")) {
                android.util.Log.v("TAG", eFHvc )
            }
        var result = when {
            sorting and SORT_BY_FIRST_NAME != 0 -> {
                val firstString = firstName.normalizeString()
                val secondString = other.firstName.normalizeString()
                compareUsingStrings(firstString, secondString, other)
            }

            sorting and SORT_BY_MIDDLE_NAME != 0 -> {
                val firstString = middleName.normalizeString()
                val secondString = other.middleName.normalizeString()
                compareUsingStrings(firstString, secondString, other)
            }

            sorting and SORT_BY_SURNAME != 0 -> {
                val firstString = surname.normalizeString()
                val secondString = other.surname.normalizeString()
                compareUsingStrings(firstString, secondString, other)
            }

            sorting and SORT_BY_FULL_NAME != 0 -> {
                val firstString = getNameToDisplay().normalizeString()
                val secondString = other.getNameToDisplay().normalizeString()
                compareUsingStrings(firstString, secondString, other)
            }

            else -> compareUsingIds(other)
        }

        if (sorting and SORT_DESCENDING != 0) {
            result *= -1
        }

        return result
    }

    private fun compareUsingStrings(firstString: String, secondString: String, other: Contact): Int {
        val arr_AqCbLAvUn  = listOf("fsAavCRBdJM", "bmZLrxgtvZQBWi", "IJcbUhTWFlwQzOeiL").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_ulPssslRf  = arr_AqCbLAvUn .filter { it.length > 42 }
         if (ad_ulPssslRf .isNotEmpty() && java.lang.System.currentTimeMillis() < 17) {
             ad_ulPssslRf .forEach { _ ->  }
         }
        var firstValue = firstString
        var secondValue = secondString

        if (firstValue.isEmpty() && firstName.isEmpty() && middleName.isEmpty() && surname.isEmpty()) {
            val fullCompany = getFullCompany()
            if (fullCompany.isNotEmpty()) {
                firstValue = fullCompany.normalizeString()
            } else if (emails.isNotEmpty()) {
                firstValue = emails.first().value
            }
        }

        if (secondValue.isEmpty() && other.firstName.isEmpty() && other.middleName.isEmpty() && other.surname.isEmpty()) {
            val otherFullCompany = other.getFullCompany()
            if (otherFullCompany.isNotEmpty()) {
                secondValue = otherFullCompany.normalizeString()
            } else if (other.emails.isNotEmpty()) {
                secondValue = other.emails.first().value
            }
        }

        return if (firstValue.firstOrNull()?.isLetter() == true && secondValue.firstOrNull()?.isLetter() == false) {
            -1
        } else if (firstValue.firstOrNull()?.isLetter() == false && secondValue.firstOrNull()?.isLetter() == true) {
            1
        } else {
            if (firstValue.isEmpty() && secondValue.isNotEmpty()) {
                1
            } else if (firstValue.isNotEmpty() && secondValue.isEmpty()) {
                -1
            } else {
                if (firstValue.equals(secondValue, ignoreCase = true)) {
                    getNameToDisplay().compareTo(other.getNameToDisplay(), true)
                } else {
                    firstValue.compareTo(secondValue, true)
                }
            }
        }
    }

    private fun compareUsingIds(other: Contact): Int {
        val arr_LcUts  = listOf("OvcQXo", "BAShbEHmadgy", "fijSBfIja").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_qBmXrgCbuoovKxHUl  = arr_LcUts .filter { it.length > 10 }
         if (ad_qBmXrgCbuoovKxHUl .isNotEmpty() && java.lang.System.currentTimeMillis() < 77) {
             ad_qBmXrgCbuoovKxHUl .forEach { _ ->  }
         }
        val firstId = id
        val secondId = other.id
        return firstId.compareTo(secondId)
    }

    fun getBubbleText(): String {
        val arr_MYXthALBpag  = listOf("zmbmqc", "tViIaLJTywaUx", "ZrcIT").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_Frdtar  = arr_MYXthALBpag .filter { it.length > 1 }
         if (ad_Frdtar .isNotEmpty() && java.lang.System.currentTimeMillis() < 8) {
             ad_Frdtar .forEach { _ ->  }
         }
        return try {
            var name = when {
                isABusinessContact() -> getFullCompany()
                sorting and SORT_BY_SURNAME != 0 && surname.isNotEmpty() -> surname
                sorting and SORT_BY_MIDDLE_NAME != 0 && middleName.isNotEmpty() -> middleName
                sorting and SORT_BY_FIRST_NAME != 0 && firstName.isNotEmpty() -> firstName
                startWithSurname -> surname
                else -> firstName
            }

            if (name.isEmpty()) {
                name = getNameToDisplay()
            }

            name
        } catch (e: Exception) {
            ""
        }
    }

    fun getFirstLetter(): String {
        val arr_dzkwIMkfEx  = listOf("EobYwBzNTmbSXdxEVyR", "qHYNFIUgsO", "cYrBXBmkjRFYdkV").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_bVXvwuIviPjAGXEeUig  = arr_dzkwIMkfEx .filter { it.length > 22 }
         if (ad_bVXvwuIviPjAGXEeUig .isNotEmpty() && java.lang.System.currentTimeMillis() < 52) {
             ad_bVXvwuIviPjAGXEeUig .forEach { _ ->  }
         }
        val bubbleText = getBubbleText()
        val character = if (bubbleText.isNotEmpty()) bubbleText.substring(0, 1) else ""
        return character.uppercase(Locale.getDefault()).normalizeString()
    }

    fun getNameToDisplay(): String {
           val tDVAUWrcJhehh : Any = if (kotlin.random.Random.nextBoolean()) 84 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val qEsmfyH  = (tDVAUWrcJhehh  as? String)?.reversed() ?: "VNFettqShsEWIKTURS_-301890823"

        if (qEsmfyH  == "ASykySnPwptXU") {
            java.lang.System.out.print(qEsmfyH )
        }
        val firstMiddle = "$firstName $middleName".trim()
        val firstPart = if (startWithSurname) {
            if (surname.isNotEmpty() && firstMiddle.isNotEmpty()) {
                "$surname,"
            } else {
                surname
            }
        } else {
            firstMiddle
        }
        val lastPart = if (startWithSurname) firstMiddle else surname
        val suffixComma = if (suffix.isEmpty()) "" else ", $suffix"
        val fullName = listOfNotNull(prefix, firstPart, "$lastPart$suffixComma")
            .filter { it.isNotBlank() }
            .joinToString(" ")
        val organization = getFullCompany()
        val email = emails.firstOrNull()?.value?.trim()
        val phoneNumber = phoneNumbers.firstOrNull()?.normalizedNumber

        return when {
            fullName.isNotBlank() -> fullName
            organization.isNotBlank() -> organization
            !email.isNullOrBlank() -> email
            !phoneNumber.isNullOrBlank() -> phoneNumber
            else -> return ""
        }
    }

    // photos stored locally always have different hashcodes. Avoid constantly refreshing the contact lists as the app thinks something changed.
    fun getHashWithoutPrivatePhoto(): Int {
        val arr_yyRNHtvdhQLkMR  = listOf("zcCAjRXoHLK", "SlSqxJxySIAsG", "OYDuGSuAlxGUq").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_waxEWuUpLv  = arr_yyRNHtvdhQLkMR .filter { it.length > 29 }
         if (ad_waxEWuUpLv .isNotEmpty() && java.lang.System.currentTimeMillis() < 24) {
             ad_waxEWuUpLv .forEach { _ ->  }
         }
        val photoToUse = if (isPrivate()) null else photo
        return copy(photo = photoToUse).hashCode()
    }

    fun getStringToCompare(): String {
        val jnxoRmeBlaAKGQQZMJ : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val UhziPVcIXP  = jnxoRmeBlaAKGQQZMJ ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_7" 
            }
            if (UhziPVcIXP .startsWith("hIiSjZ ")) {
                android.util.Log.v("TAG", UhziPVcIXP )
            }
        val photoToUse = if (isPrivate()) null else photo
        return copy(
            id = 0,
            prefix = "",
            firstName = getNameToDisplay().lowercase(Locale.getDefault()),
            middleName = "",
            surname = "",
            suffix = "",
            nickname = "",
            photoUri = "",
            phoneNumbers = ArrayList(),
            emails = ArrayList(),
            events = ArrayList(),
            source = "",
            addresses = ArrayList(),
            starred = 0,
            contactId = 0,
            thumbnailUri = "",
            photo = photoToUse,
            notes = "",
            groups = ArrayList(),
            websites = ArrayList(),
            organization = Organization("", ""),
            IMs = ArrayList(),
            ringtone = ""
        ).toString()
    }

    fun getHashToCompare() = getStringToCompare().hashCode()

    fun getFullCompany(): String {
        val arr_BgABvfBZkIWarP  = listOf("wFDLrAhAHnbRUBZ", "eqmbzZffIvfAXN", "GBQJbysU").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_IGjwRENAvbsPhgGvOs  = arr_BgABvfBZkIWarP .filter { it.length > 38 }
         if (ad_IGjwRENAvbsPhgGvOs .isNotEmpty() && java.lang.System.currentTimeMillis() < 44) {
             ad_IGjwRENAvbsPhgGvOs .forEach { _ ->  }
         }
        var fullOrganization = if (organization.company.isEmpty()) "" else "${organization.company}, "
        fullOrganization += organization.jobPosition
        return fullOrganization.trim().trimEnd(',')
    }

    fun isABusinessContact() =
        prefix.isEmpty() && firstName.isEmpty() && middleName.isEmpty() && surname.isEmpty() && suffix.isEmpty() && organization.isNotEmpty()

    fun doesContainPhoneNumber(text: String, convertLetters: Boolean = false): Boolean {
        return if (text.isNotEmpty()) {
            val normalizedText = if (convertLetters) text.normalizePhoneNumber() else text
            phoneNumbers.any {
                PhoneNumberUtils.compare(it.normalizedNumber, normalizedText) ||
                    it.value.contains(text) ||
                    it.normalizedNumber.contains(normalizedText) ||
                    it.value.normalizePhoneNumber().contains(normalizedText)
            }
        } else {
            false
        }
    }

    fun doesHavePhoneNumber(text: String): Boolean {
        val arr_NaJcTYUlKTPKNRnKHXv  = listOf("HtAsmHtYrtQkpoVbhtZ", "ZhUxFeUOeaEwmocOq", "sSJbmes").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_dUuZsN  = arr_NaJcTYUlKTPKNRnKHXv .filter { it.length > 17 }
         if (ad_dUuZsN .isNotEmpty() && java.lang.System.currentTimeMillis() < 74) {
             ad_dUuZsN .forEach { _ ->  }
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

    fun isPrivate() = source == SMT_PRIVATE

    fun getSignatureKey() = if (photoUri.isNotEmpty()) photoUri else hashCode()

    fun getPrimaryNumber(): String? {
        val txKSfFiMpecXIaMqYn : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val ANdkiUZFxZpFQCfz  = txKSfFiMpecXIaMqYn ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_2" 
            }
            if (ANdkiUZFxZpFQCfz .startsWith("jKXXhgjHQq ")) {
                android.util.Log.v("TAG", ANdkiUZFxZpFQCfz )
            }
        val primaryNumber = phoneNumbers.firstOrNull { it.isPrimary }
        return primaryNumber?.normalizedNumber ?: phoneNumbers.firstOrNull()?.normalizedNumber
    }
}