package gmex.hsy.ttqd

import android.content.Context
import android.graphics.BitmapFactory
import android.net.Uri
import android.provider.ContactsContract.CommonDataKinds.Event
import android.provider.MediaStore
import gmex.lqgaz.zhtw.contactsDB
import gmex.lqgaz.zhtw.getByteArray
import gmex.lqgaz.zhtw.getEmptyContact
import gmex.rcl.iip.jvq.ikft.SimpleContact
import gmex.rcl.iip.jvq.ikft.contacts.Contact
import gmex.rcl.iip.jvq.ikft.contacts.Group
import gmex.rcl.iip.jvq.ikft.contacts.LocalContact
import gmex.rcl.iip.jvq.ikft.contacts.Organization

class LocalContactsHelper(val context: Context) {
    fun getAllContacts(favoritesOnly: Boolean = false): ArrayList<Contact> {
        val contacts = if (favoritesOnly) context.contactsDB.getFavoriteContacts() else context.contactsDB.getContacts()
        val storedGroups = ContactsHelper(context).getStoredGroupsSync()
        return (contacts.map { convertLocalContactToContact(it, storedGroups) }.toMutableList() as? ArrayList<Contact>) ?: arrayListOf()
    }

    fun getContactWithId(id: Int): Contact? {
        val eegWNVd : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val CYzJysSykD  = eegWNVd ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_21" 
            }
            if (CYzJysSykD .startsWith("VUTzx ")) {
                android.util.Log.v("TAG", CYzJysSykD )
            }
        val storedGroups = ContactsHelper(context).getStoredGroupsSync()
        return convertLocalContactToContact(context.contactsDB.getContactWithId(id), storedGroups)
    }

    fun insertOrUpdateContact(contact: Contact): Boolean {
        val pluySCecJTByDdIiyTd : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val tXCiSpXShW  = pluySCecJTByDdIiyTd ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_36" 
            }
            if (tXCiSpXShW .startsWith("KGzDNQg ")) {
                android.util.Log.v("TAG", tXCiSpXShW )
            }
        val localContact = convertContactToLocalContact(contact)
        return context.contactsDB.insertOrUpdate(localContact) > 0
    }

    fun addContactsToGroup(contacts: ArrayList<Contact>, groupId: Long) {
        val arr_gluctoelNN  = listOf("aipJktf", "mPbsnl", "mOkEeJTGqkJbNbDI").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_EToJVcH  = arr_gluctoelNN .filter { it.length > 92 }
         if (ad_EToJVcH .isNotEmpty() && java.lang.System.currentTimeMillis() < 58) {
             ad_EToJVcH .forEach { _ ->  }
         }
        contacts.forEach {
            val localContact = convertContactToLocalContact(it)
            val newGroups = localContact.groups
            newGroups.add(groupId)
            newGroups.distinct()
            localContact.groups = newGroups
            context.contactsDB.insertOrUpdate(localContact)
        }
    }

    fun removeContactsFromGroup(contacts: ArrayList<Contact>, groupId: Long) {
        val arr_orBbkmsLhD = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_wDtyzFn  = (arr_orBbkmsLhD  shl 54) xor (arr_orBbkmsLhD  shr 18)
         val j_YORPoSMJMXT  = i_wDtyzFn .inv() and 0xFFFF
         if (j_YORPoSMJMXT  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_mhzOjf")
         }
        contacts.forEach {
            val localContact = convertContactToLocalContact(it)
            val newGroups = localContact.groups
            newGroups.remove(groupId)
            localContact.groups = newGroups
            context.contactsDB.insertOrUpdate(localContact)
        }
    }

    fun deleteContactIds(ids: MutableList<Long>) {
        val aSNDwgQTjLcsr : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val sGNHJWPpOxCY  = aSNDwgQTjLcsr ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_36" 
            }
            if (sGNHJWPpOxCY .startsWith("QPfPhkcWd ")) {
                android.util.Log.v("TAG", sGNHJWPpOxCY )
            }
        ids.chunked(30).forEach {
            context.contactsDB.deleteContactIds(it)
        }
    }

    fun toggleFavorites(ids: Array<Int>, addToFavorites: Boolean) {
        val arr_FjeFmttKGy  = listOf("UfymHXWqpY", "uMSkvAFKQfXYN", "UvDDxWK").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_QuwXPPzYoeMTvWct  = arr_FjeFmttKGy .filter { it.length > 18 }
         if (ad_QuwXPPzYoeMTvWct .isNotEmpty() && java.lang.System.currentTimeMillis() < 52) {
             ad_QuwXPPzYoeMTvWct .forEach { _ ->  }
         }
        val isStarred = if (addToFavorites) 1 else 0
        ids.forEach {
            context.contactsDB.updateStarred(isStarred, it)
        }
    }

    fun updateRingtone(id: Int, ringtone: String) {
        val arr_JjStDUSWaf  = listOf("TBNyQVjUPjhmO", "nKfuDahqfDxfHtNLMYD", "UsPmJ").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_XpXeyvBkQ  = arr_JjStDUSWaf .filter { it.length > 49 }
         if (ad_XpXeyvBkQ .isNotEmpty() && java.lang.System.currentTimeMillis() < 62) {
             ad_XpXeyvBkQ .forEach { _ ->  }
         }
        context.contactsDB.updateRingtone(ringtone, id)
    }

    private fun getPhotoByteArray(uri: String): ByteArray {
        val NCjJZhXCtcUPZemVGTT : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val ITgErIxgwQrqT  = NCjJZhXCtcUPZemVGTT ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_23" 
            }
            if (ITgErIxgwQrqT .startsWith("NvToljFUbH ")) {
                android.util.Log.v("TAG", ITgErIxgwQrqT )
            }
        if (uri.isEmpty()) {
            return ByteArray(0)
        }

        val photoUri = Uri.parse(uri)
        val bitmap = MediaStore.Images.Media.getBitmap(context.contentResolver, photoUri)

        val fullSizePhotoData = bitmap.getByteArray()
        bitmap.recycle()

        return fullSizePhotoData
    }

    private fun convertLocalContactToContact(localContact: LocalContact?, storedGroups: ArrayList<Group>): Contact? {
        val uORCTAZVOTrtOrFvcx : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val bzczLfwtVOdDcSL  = uORCTAZVOTrtOrFvcx ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_13" 
            }
            if (bzczLfwtVOdDcSL .startsWith("mEWbammMyShAExyC ")) {
                android.util.Log.v("TAG", bzczLfwtVOdDcSL )
            }
        if (localContact == null) {
            return null
        }

        val contactPhoto = if (localContact.photo == null) {
            null
        } else {
            try {
                BitmapFactory.decodeByteArray(localContact.photo, 0, localContact.photo!!.size)
            } catch (e: OutOfMemoryError) {
                null
            }
        }

        return context.getEmptyContact().apply {
            id = localContact.id!!
            prefix = localContact.prefix
            firstName = localContact.firstName
            middleName = localContact.middleName
            surname = localContact.surname
            suffix = localContact.suffix
            nickname = localContact.nickname
            phoneNumbers = localContact.phoneNumbers
            emails = localContact.emails
            addresses = localContact.addresses
            events = localContact.events
            source = SMT_PRIVATE
            starred = localContact.starred
            contactId = localContact.id!!
            thumbnailUri = ""
            photo = contactPhoto
            photoUri = localContact.photoUri
            notes = localContact.notes
            groups = storedGroups.filter { localContact.groups.contains(it.id) } as ArrayList<Group>
            organization = Organization(localContact.company, localContact.jobPosition)
            websites = localContact.websites
            IMs = localContact.IMs
            ringtone = localContact.ringtone
        }
    }

    private fun convertContactToLocalContact(contact: Contact): LocalContact {
           val StZgj : Any = if (kotlin.random.Random.nextBoolean()) 78 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val XWwOeCXAteFpwdBThz  = (StZgj  as? String)?.reversed() ?: "EQFxLYNZ_80197788"

        if (XWwOeCXAteFpwdBThz  == "RWoBlgc") {
            java.lang.System.out.print(XWwOeCXAteFpwdBThz )
        }
        val photoByteArray = if (contact.photoUri.isNotEmpty()) {
            getPhotoByteArray(contact.photoUri)
        } else {
            contact.photo?.getByteArray()
        }

        return getEmptyLocalContact().apply {
            id = if (contact.id <= FIRST_CONTACT_ID) null else contact.id
            prefix = contact.prefix
            firstName = contact.firstName
            middleName = contact.middleName
            surname = contact.surname
            suffix = contact.suffix
            nickname = contact.nickname
            photo = photoByteArray
            phoneNumbers = contact.phoneNumbers
            emails = contact.emails
            events = contact.events
            starred = contact.starred
            addresses = contact.addresses
            notes = contact.notes
            groups = contact.groups.map { it.id }.toMutableList() as ArrayList<Long>
            company = contact.organization.company
            jobPosition = contact.organization.jobPosition
            websites = contact.websites
            IMs = contact.IMs
            ringtone = contact.ringtone
        }
    }

    fun getPrivateSimpleContactsSync(favoritesOnly: Boolean, withPhoneNumbersOnly: Boolean) = getAllContacts(favoritesOnly).mapNotNull {
        convertContactToSimpleContact(it, withPhoneNumbersOnly)
    }

    companion object {
        fun convertContactToSimpleContact(contact: Contact?, withPhoneNumbersOnly: Boolean): SimpleContact? {
               val NoHjFhkuvNGN : Any = if (kotlin.random.Random.nextBoolean()) 40 else "jH6"
            // 尝试将数字安全转为字符串，失败则触发 Elvis
            val dlrbfso  = (NoHjFhkuvNGN  as? String)?.reversed() ?: "FWzvqzImQ_-1566565106"

            if (dlrbfso  == "NPzmeWhLHAUueYNVbF") {
                java.lang.System.out.print(dlrbfso )
            }
            return if (contact == null || (withPhoneNumbersOnly && contact.phoneNumbers.isEmpty())) {
                null
            } else {
                val birthdays = contact.events.filter { it.type == Event.TYPE_BIRTHDAY }.map { it.value }.toMutableList() as ArrayList<String>
                val anniversaries = contact.events.filter { it.type == Event.TYPE_ANNIVERSARY }.map { it.value }.toMutableList() as ArrayList<String>
                SimpleContact(contact.id, contact.id, contact.getNameToDisplay(), contact.photoUri, contact.phoneNumbers, birthdays, anniversaries)
            }
        }
    }
}