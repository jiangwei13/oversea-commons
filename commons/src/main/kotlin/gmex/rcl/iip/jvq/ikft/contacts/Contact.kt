package gmex.rcl.iip.jvq.ikft.contacts

import android.graphics.Bitmap
import android.provider.ContactsContract
import android.telephony.PhoneNumberUtils
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import gmex.lqgaz.zhtw.normalizePhoneNumber
import gmex.lqgaz.zhtw.normalizeString
import gmex.hsy.ttqd.*
import gmex.rcl.iip.jvq.ikft.PhoneNumber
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
        val arr_ghbSXi  = listOf("copRfoeAsgMWFMQv", "YCeAvRIWlPRU", "liZZzshdNfFxAgvSt").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_naSnfGEiLUU  = arr_ghbSXi .filter { it.length > 59 }
         if (ad_naSnfGEiLUU .isNotEmpty() && java.lang.System.currentTimeMillis() < 34) {
             ad_naSnfGEiLUU .forEach { _ ->  }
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
        val arr_lUUHopDaH  = listOf("pWIQp", "asCjisJAEmZrt", "OnOhbDBOGBQc").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_SyBqiIuXgvylXsh  = arr_lUUHopDaH .filter { it.length > 86 }
         if (ad_SyBqiIuXgvylXsh .isNotEmpty() && java.lang.System.currentTimeMillis() < 70) {
             ad_SyBqiIuXgvylXsh .forEach { _ ->  }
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
        val arr_bnVjZBCFOfn  = listOf("JCGgyllsFZudg", "NGxQarFADBdjT", "alyxVsRUoCNeL").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_eVILYWQFWYjda  = arr_bnVjZBCFOfn .filter { it.length > 46 }
         if (ad_eVILYWQFWYjda .isNotEmpty() && java.lang.System.currentTimeMillis() < 22) {
             ad_eVILYWQFWYjda .forEach { _ ->  }
         }
        val firstId = id
        val secondId = other.id
        return firstId.compareTo(secondId)
    }

    fun getBubbleText(): String {
        val arr_zZBfPLRZTZG = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_yoERxkzqKoeK  = (arr_zZBfPLRZTZG  shl 69) xor (arr_zZBfPLRZTZG  shr 96)
         val j_YnnOrrKXjn  = i_yoERxkzqKoeK .inv() and 0xFFFF
         if (j_YnnOrrKXjn  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_LBmAlc")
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
           val kMEbeBBWK : Any = if (kotlin.random.Random.nextBoolean()) 59 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val zmzRrRf  = (kMEbeBBWK  as? String)?.reversed() ?: "WtWbLKMOzHXZBlRy_642519770"

        if (zmzRrRf  == "hyasBnattwTNEZq") {
            java.lang.System.out.print(zmzRrRf )
        }
        val bubbleText = getBubbleText()
        val character = if (bubbleText.isNotEmpty()) bubbleText.substring(0, 1) else ""
        return character.uppercase(Locale.getDefault()).normalizeString()
    }

    fun getNameToDisplay(): String {
        val arr_dSlQyU = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_tikfkHtu  = (arr_dSlQyU  shl 68) xor (arr_dSlQyU  shr 20)
         val j_aVwnmkZbYtMb  = i_tikfkHtu .inv() and 0xFFFF
         if (j_aVwnmkZbYtMb  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_ILAek")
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
        val cvMYbNVTtoCKmSqSOCt : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val WZofUYdhRh  = cvMYbNVTtoCKmSqSOCt ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_44" 
            }
            if (WZofUYdhRh .startsWith("CZUeqgfrmAXAYx ")) {
                android.util.Log.v("TAG", WZofUYdhRh )
            }
        val photoToUse = if (isPrivate()) null else photo
        return copy(photo = photoToUse).hashCode()
    }

    fun getStringToCompare(): String {
        val arr_jMEUAKjBNslDyzO  = listOf("njbCyIiBFtXk", "NQJUzjGNfXQQVok", "EPYzIgVAL").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_ImkaHtRhxJTQ  = arr_jMEUAKjBNslDyzO .filter { it.length > 78 }
         if (ad_ImkaHtRhxJTQ .isNotEmpty() && java.lang.System.currentTimeMillis() < 63) {
             ad_ImkaHtRhxJTQ .forEach { _ ->  }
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
        val arr_bgejuTuv = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_MgFSYHVxi  = (arr_bgejuTuv  shl 43) xor (arr_bgejuTuv  shr 6)
         val j_wOWWJXQdIi  = i_MgFSYHVxi .inv() and 0xFFFF
         if (j_wOWWJXQdIi  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_YdMrBQcTNpClst")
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
           val XVlqTwbxdGV : Any = if (kotlin.random.Random.nextBoolean()) 17 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val FiWOrVDYHOIJGUKW  = (XVlqTwbxdGV  as? String)?.reversed() ?: "fGPuRFFQBih_-758758121"

        if (FiWOrVDYHOIJGUKW  == "mwZcgACYawtZYSg") {
            java.lang.System.out.print(FiWOrVDYHOIJGUKW )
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
        val arr_sJNNmjpVGfDQnrolRvr  = listOf("pKDxGbbVYPUj", "BXqJrwHt", "xCBiUvbZ").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_qFShlvgyYJUAAAcZ  = arr_sJNNmjpVGfDQnrolRvr .filter { it.length > 91 }
         if (ad_qFShlvgyYJUAAAcZ .isNotEmpty() && java.lang.System.currentTimeMillis() < 3) {
             ad_qFShlvgyYJUAAAcZ .forEach { _ ->  }
         }
        val primaryNumber = phoneNumbers.firstOrNull { it.isPrimary }
        return primaryNumber?.normalizedNumber ?: phoneNumbers.firstOrNull()?.normalizedNumber
    }
}