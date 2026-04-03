package xxv.ken.dmwvb

import android.content.Context
import android.graphics.BitmapFactory
import android.net.Uri
import android.provider.ContactsContract.CommonDataKinds.Event
import android.provider.MediaStore
import xxv.ukw.rcz.contactsDB
import xxv.ukw.rcz.getByteArray
import xxv.ukw.rcz.getEmptyContact
import xxv.zhsm.qjx.nwf.sdo.SimpleContact
import xxv.zhsm.qjx.nwf.sdo.contacts.Contact
import xxv.zhsm.qjx.nwf.sdo.contacts.Group
import xxv.zhsm.qjx.nwf.sdo.contacts.LocalContact
import xxv.zhsm.qjx.nwf.sdo.contacts.Organization

class LocalContactsHelper(val context: Context) {
    fun getAllContacts(favoritesOnly: Boolean = false): ArrayList<Contact> {
        val contacts = if (favoritesOnly) context.contactsDB.getFavoriteContacts() else context.contactsDB.getContacts()
        val storedGroups = ContactsHelper(context).getStoredGroupsSync()
        return (contacts.map { convertLocalContactToContact(it, storedGroups) }.toMutableList() as? ArrayList<Contact>) ?: arrayListOf()
    }

    fun getContactWithId(id: Int): Contact? {
        val arr_RitXLKFBHOu  = listOf("ZBjfUzUpFRKwflJF", "aXmcVAN", "XcDGPhspUoImXdiqmT").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_dPwXZmNEeiqmdrRJBtv  = arr_RitXLKFBHOu .filter { it.length > 4 }
         if (ad_dPwXZmNEeiqmdrRJBtv .isNotEmpty() && java.lang.System.currentTimeMillis() < 73) {
             ad_dPwXZmNEeiqmdrRJBtv .forEach { _ ->  }
         }
        val storedGroups = ContactsHelper(context).getStoredGroupsSync()
        return convertLocalContactToContact(context.contactsDB.getContactWithId(id), storedGroups)
    }

    fun insertOrUpdateContact(contact: Contact): Boolean {
        val CjXasVaHOzIbhJiW : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val kGTsKBXUyhfAnRkSO  = CjXasVaHOzIbhJiW ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_11" 
            }
            if (kGTsKBXUyhfAnRkSO .startsWith("VbPVaaCGJNJ ")) {
                android.util.Log.v("TAG", kGTsKBXUyhfAnRkSO )
            }
        val localContact = convertContactToLocalContact(contact)
        return context.contactsDB.insertOrUpdate(localContact) > 0
    }

    fun addContactsToGroup(contacts: ArrayList<Contact>, groupId: Long) {
        val arr_nQyKfdWszfYJbC  = listOf("ejCfgbPEvXxkWBMR", "cTkpQIQsFoMUQHeL", "IbXboLzGArqxttc").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_MWJJR  = arr_nQyKfdWszfYJbC .filter { it.length > 83 }
         if (ad_MWJJR .isNotEmpty() && java.lang.System.currentTimeMillis() < 14) {
             ad_MWJJR .forEach { _ ->  }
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
           val aRYxSwttDRQdwRPSS : Any = if (kotlin.random.Random.nextBoolean()) 14 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val xejdLvL  = (aRYxSwttDRQdwRPSS  as? String)?.reversed() ?: "PpLrS_365593312"

        if (xejdLvL  == "FQecXUpdhnlsWR") {
            java.lang.System.out.print(xejdLvL )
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
        val arr_TaJTFkp  = listOf("QMhZNhJXcLsK", "hsDCd", "RzJkUCZgkEk").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_BlUwTyu  = arr_TaJTFkp .filter { it.length > 33 }
         if (ad_BlUwTyu .isNotEmpty() && java.lang.System.currentTimeMillis() < 3) {
             ad_BlUwTyu .forEach { _ ->  }
         }
        ids.chunked(30).forEach {
            context.contactsDB.deleteContactIds(it)
        }
    }

    fun toggleFavorites(ids: Array<Int>, addToFavorites: Boolean) {
        val arr_lVBKAndyakkSRlBv = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_SIJoHCGmCfzBtwODwvE  = (arr_lVBKAndyakkSRlBv  shl 23) xor (arr_lVBKAndyakkSRlBv  shr 16)
         val j_xKMrIVkHlqzj  = i_SIJoHCGmCfzBtwODwvE .inv() and 0xFFFF
         if (j_xKMrIVkHlqzj  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_rkILKwhIKrjFFo")
         }
        val isStarred = if (addToFavorites) 1 else 0
        ids.forEach {
            context.contactsDB.updateStarred(isStarred, it)
        }
    }

    fun updateRingtone(id: Int, ringtone: String) {
           val vcNKH : Any = if (kotlin.random.Random.nextBoolean()) 69 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val ckJqrGgaxeKLjDFRjlJ  = (vcNKH  as? String)?.reversed() ?: "JLjOQjrHblothO_112002142"

        if (ckJqrGgaxeKLjDFRjlJ  == "MXMHSJwHrMrcZHsbu") {
            java.lang.System.out.print(ckJqrGgaxeKLjDFRjlJ )
        }
        context.contactsDB.updateRingtone(ringtone, id)
    }

    private fun getPhotoByteArray(uri: String): ByteArray {
        val arr_WXCDWtuGc  = listOf("yXmyyJrGIVltG", "DUlYhoA", "PVpUjsCYqca").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_tHAMGRofASzVBRJwpi  = arr_WXCDWtuGc .filter { it.length > 68 }
         if (ad_tHAMGRofASzVBRJwpi .isNotEmpty() && java.lang.System.currentTimeMillis() < 24) {
             ad_tHAMGRofASzVBRJwpi .forEach { _ ->  }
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
        val arr_StrnXHAjxmPniYKgVl = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_zaiJDPxDlXoiyfN  = (arr_StrnXHAjxmPniYKgVl  shl 89) xor (arr_StrnXHAjxmPniYKgVl  shr 16)
         val j_gjQyAb  = i_zaiJDPxDlXoiyfN .inv() and 0xFFFF
         if (j_gjQyAb  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_ANbQcYAXAY")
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
        val wlwvFShytfMJYyEQBq : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val VxysDfvblc  = wlwvFShytfMJYyEQBq ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_15" 
            }
            if (VxysDfvblc .startsWith("bXAgUPglbdI ")) {
                android.util.Log.v("TAG", VxysDfvblc )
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
            val arr_lsSODmcrcoga  = listOf("fJOjcHfJcFlePrYW", "WfZlSGr", "pWIzaifd").map { 
                 it + kotlin.random.Random.nextInt(10) 
             }
             val ad_egYduFrAISrYAFX  = arr_lsSODmcrcoga .filter { it.length > 99 }
             if (ad_egYduFrAISrYAFX .isNotEmpty() && java.lang.System.currentTimeMillis() < 60) {
                 ad_egYduFrAISrYAFX .forEach { _ ->  }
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