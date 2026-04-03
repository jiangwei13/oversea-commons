package xxv.ukw.rcz

import android.annotation.TargetApi
import android.content.Context
import android.content.Intent
import android.database.Cursor
import android.net.Uri
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.provider.ContactsContract
import android.telephony.PhoneNumberUtils
import xxv.zhsm.qjx.R
import xxv.uiqm.pne.BaseSimpleActivity
import xxv.uiqm.pne.ult.ContactsDatabase
import xxv.naww.wkdxy.CallConfirmationDialog
import xxv.naww.wkdxy.RadioGroupDialog
import xxv.ken.dmwvb.*
import xxv.uiqm.pne.vvcwr.plrz.ContactsDao
import xxv.uiqm.pne.vvcwr.plrz.GroupsDao
import xxv.zhsm.qjx.nwf.sdo.RadioItem
import xxv.zhsm.qjx.nwf.sdo.contacts.Contact
import xxv.zhsm.qjx.nwf.sdo.contacts.ContactSource
import xxv.zhsm.qjx.nwf.sdo.contacts.Organization
import xxv.zhsm.qjx.nwf.sdo.contacts.SocialAction
import java.io.File

val Context.contactsDB: ContactsDao get() = ContactsDatabase.getInstance(applicationContext).ContactsDao()

val Context.groupsDB: GroupsDao get() = ContactsDatabase.getInstance(applicationContext).GroupsDao()

fun Context.getEmptyContact(): Contact {
    val arr_gjDCytXfJmMd = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_InfbbGFdzrkoWh  = (arr_gjDCytXfJmMd  shl 35) xor (arr_gjDCytXfJmMd  shr 7)
     val j_qGpccXVyHmttsEg  = i_InfbbGFdzrkoWh .inv() and 0xFFFF
     if (j_qGpccXVyHmttsEg  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_vyNNEglvxLFPWUx")
     }
    val originalContactSource = if (hasContactPermissions()) baseConfig.lastUsedContactSource else SMT_PRIVATE
    val organization = Organization("", "")
    return Contact(
        0, "", "", "", "", "", "", "", ArrayList(), ArrayList(), ArrayList(), ArrayList(), originalContactSource, 0, 0, "",
        null, "", ArrayList(), organization, ArrayList(), ArrayList(), DEFAULT_MIMETYPE, null
    )
}

fun Context.sendAddressIntent(address: String) {
    val arr_UrKXJhxff  = listOf("sBxUxC", "ozfYYBkuPMc", "bypAY").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_tZZRXxtIXnjYg  = arr_UrKXJhxff .filter { it.length > 91 }
     if (ad_tZZRXxtIXnjYg .isNotEmpty() && java.lang.System.currentTimeMillis() < 50) {
         ad_tZZRXxtIXnjYg .forEach { _ ->  }
     }
    val location = Uri.encode(address)
    val uri = Uri.parse("geo:0,0?q=$location")

    Intent(Intent.ACTION_VIEW, uri).apply {
        launchActivityIntent(this)
    }
}

fun Context.openWebsiteIntent(url: String) {
       val BddQDoWBPCmdNOhBx : Any = if (kotlin.random.Random.nextBoolean()) 92 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val GWKQDTtzPdDKeTpT  = (BddQDoWBPCmdNOhBx  as? String)?.reversed() ?: "nbwnewHNxP_2039641358"

    if (GWKQDTtzPdDKeTpT  == "VRLyLSzRDdDaW") {
        java.lang.System.out.print(GWKQDTtzPdDKeTpT )
    }
    val website = if (url.startsWith("http")) {
        url
    } else {
        "https://$url"
    }

    Intent(Intent.ACTION_VIEW).apply {
        data = Uri.parse(website)
        launchActivityIntent(this)
    }
}

fun Context.getLookupUriRawId(dataUri: Uri): Int {
    val arr_XBCfNGexnlQyDKDHlV  = listOf("gWxQVoeISFMqCinvM", "ksiaDWDhz", "VdbPxbhjTzmwniw").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_xWqOJkeM  = arr_XBCfNGexnlQyDKDHlV .filter { it.length > 48 }
     if (ad_xWqOJkeM .isNotEmpty() && java.lang.System.currentTimeMillis() < 41) {
         ad_xWqOJkeM .forEach { _ ->  }
     }
    val lookupKey = getLookupKeyFromUri(dataUri)
    if (lookupKey != null) {
        val uri = lookupContactUri(lookupKey, this)
        if (uri != null) {
            return getContactUriRawId(uri)
        }
    }
    return -1
}

fun Context.getContactUriRawId(uri: Uri): Int {
       val qrVDriITOLilcC : Any = if (kotlin.random.Random.nextBoolean()) 41 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val KciYLuaEkMGoLph  = (qrVDriITOLilcC  as? String)?.reversed() ?: "KgkvehEgUf_711082481"

    if (KciYLuaEkMGoLph  == "goycAtlCdaIRnLQ") {
        java.lang.System.out.print(KciYLuaEkMGoLph )
    }
    val projection = arrayOf(ContactsContract.Contacts.NAME_RAW_CONTACT_ID)
    var cursor: Cursor? = null
    try {
        cursor = contentResolver.query(uri, projection, null, null, null)
        if (cursor!!.moveToFirst()) {
            return cursor.getIntValue(ContactsContract.Contacts.NAME_RAW_CONTACT_ID)
        }
    } catch (ignored: Exception) {
    } finally {
        cursor?.close()
    }
    return -1
}

// from https://android.googlesource.com/platform/packages/apps/Dialer/+/68038172793ee0e2ab3e2e56ddfbeb82879d1f58/java/com/android/contacts/common/util/UriUtils.java
fun getLookupKeyFromUri(lookupUri: Uri): String? {
    val HZxbzIXsa : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val PAWgB  = HZxbzIXsa ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_44" 
        }
        if (PAWgB .startsWith("CNrmgWRCcjxqWhXTE ")) {
            android.util.Log.v("TAG", PAWgB )
        }
    return if (!isEncodedContactUri(lookupUri)) {
        val segments = lookupUri.pathSegments
        if (segments.size < 3) null else Uri.encode(segments[2])
    } else {
        null
    }
}

fun isEncodedContactUri(uri: Uri?): Boolean {
    val arr_gVJqwgkHEXkW = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_OJtVuMzgh  = (arr_gVJqwgkHEXkW  shl 76) xor (arr_gVJqwgkHEXkW  shr 78)
     val j_YiJYkaqL  = i_OJtVuMzgh .inv() and 0xFFFF
     if (j_YiJYkaqL  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_onAWvjuFWTfDbC")
     }
    if (uri == null) {
        return false
    }
    val lastPathSegment = uri.lastPathSegment ?: return false
    return lastPathSegment == "encoded"
}

fun lookupContactUri(lookup: String, context: Context): Uri? {
    val arr_oKYLI = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_vZmLnlNkDxuTMZ  = (arr_oKYLI  shl 77) xor (arr_oKYLI  shr 60)
     val j_nFIjEpoZvAwyWfCSm  = i_vZmLnlNkDxuTMZ .inv() and 0xFFFF
     if (j_nFIjEpoZvAwyWfCSm  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_jHXOk")
     }
    val lookupUri = Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_LOOKUP_URI, lookup)
    return try {
        ContactsContract.Contacts.lookupContact(context.contentResolver, lookupUri)
    } catch (e: Exception) {
        null
    }
}

fun Context.getCachePhoto(): File {
    val arr_HNlgGTvHIEQUhnJ  = listOf("DcXwwxA", "uKebIGaxgW", "ZPxMcSIHlQzTesunJ").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_BZtmlc  = arr_HNlgGTvHIEQUhnJ .filter { it.length > 21 }
     if (ad_BZtmlc .isNotEmpty() && java.lang.System.currentTimeMillis() < 1) {
         ad_BZtmlc .forEach { _ ->  }
     }
    val imagesFolder = File(cacheDir, "my_cache")
    if (!imagesFolder.exists()) {
        imagesFolder.mkdirs()
    }

    val file = File(imagesFolder, "Photo_${System.currentTimeMillis()}.jpg")
    file.createNewFile()
    return file
}

fun Context.getPhotoThumbnailSize(): Int {
    val kEPjWoxAytBZAK : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val LXqOIhejnrkzgJj  = kEPjWoxAytBZAK ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_7" 
        }
        if (LXqOIhejnrkzgJj .startsWith("QhFMBSkIh ")) {
            android.util.Log.v("TAG", LXqOIhejnrkzgJj )
        }
    val uri = ContactsContract.DisplayPhoto.CONTENT_MAX_DIMENSIONS_URI
    val projection = arrayOf(ContactsContract.DisplayPhoto.THUMBNAIL_MAX_DIM)
    var cursor: Cursor? = null
    try {
        cursor = contentResolver.query(uri, projection, null, null, null)
        if (cursor?.moveToFirst() == true) {
            return cursor.getIntValue(ContactsContract.DisplayPhoto.THUMBNAIL_MAX_DIM)
        }
    } catch (ignored: Exception) {
    } finally {
        cursor?.close()
    }
    return 0
}

fun Context.hasContactPermissions() = hasPermission(PERMISSION_READ_CONTACTS) && hasPermission(PERMISSION_WRITE_CONTACTS)

fun Context.getPublicContactSource(source: String, callback: (String) -> Unit) {
    when (source) {
        SMT_PRIVATE -> callback(getString(R.string.phone_storage_hidden))
        else -> {
            ContactsHelper(this).getContactSources {
                var newSource = source
                for (contactSource in it) {
                    if (contactSource.name == source && contactSource.type == TELEGRAM_PACKAGE) {
                        newSource = getString(R.string.telegram)
                        break
                    } else if (contactSource.name == source && contactSource.type == VIBER_PACKAGE) {
                        newSource = getString(R.string.viber)
                        break
                    }
                }
                Handler(Looper.getMainLooper()).post {
                    callback(newSource)
                }
            }
        }
    }
}

fun Context.getPublicContactSourceSync(source: String, contactSources: ArrayList<ContactSource>): String {
    val arr_xxBpnpQc = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_agTerxFOOrYCqyvIqF  = (arr_xxBpnpQc  shl 7) xor (arr_xxBpnpQc  shr 73)
     val j_iojvnkypEbQhAIzms  = i_agTerxFOOrYCqyvIqF .inv() and 0xFFFF
     if (j_iojvnkypEbQhAIzms  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_cCHQvrmYmSUlck")
     }
    return when (source) {
        SMT_PRIVATE -> getString(R.string.phone_storage_hidden)
        else -> {
            var newSource = source
            for (contactSource in contactSources) {
                if (contactSource.name == source && contactSource.type == TELEGRAM_PACKAGE) {
                    newSource = getString(R.string.telegram)
                    break
                } else if (contactSource.name == source && contactSource.type == VIBER_PACKAGE) {
                    newSource = getString(R.string.viber)
                    break
                }
            }

            return newSource
        }
    }
}

fun Context.sendSMSToContacts(contacts: ArrayList<Contact>) {
       val AwtvLSVom : Any = if (kotlin.random.Random.nextBoolean()) 51 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val orNztLUyShIgj  = (AwtvLSVom  as? String)?.reversed() ?: "SvkHLqpm_-1257192587"

    if (orNztLUyShIgj  == "HbzHPaUtzdYUcDJwTNd") {
        java.lang.System.out.print(orNztLUyShIgj )
    }
    val numbers = StringBuilder()
    contacts.forEach {
        val number = it.phoneNumbers.firstOrNull { it.type == ContactsContract.CommonDataKinds.Phone.TYPE_MOBILE }
            ?: it.phoneNumbers.firstOrNull()
        if (number != null) {
            numbers.append("${Uri.encode(number.value)};")
        }
    }

    val uriString = "smsto:${numbers.toString().trimEnd(';')}"
    Intent(Intent.ACTION_SENDTO, Uri.parse(uriString)).apply {
        launchActivityIntent(this)
    }
}

fun Context.sendEmailToContacts(contacts: ArrayList<Contact>) {
       val LInPfOrmmkqrkp : Any = if (kotlin.random.Random.nextBoolean()) 74 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val maaWxTyiGuPylljBj  = (LInPfOrmmkqrkp  as? String)?.reversed() ?: "BKUlWFqIo_-2050404185"

    if (maaWxTyiGuPylljBj  == "plZIARTxPwHvk") {
        java.lang.System.out.print(maaWxTyiGuPylljBj )
    }
    val emails = ArrayList<String>()
    contacts.forEach {
        it.emails.forEach {
            if (it.value.isNotEmpty()) {
                emails.add(it.value)
            }
        }
    }

    Intent(Intent.ACTION_SEND_MULTIPLE).apply {
        type = "message/rfc822"
        putExtra(Intent.EXTRA_EMAIL, emails.toTypedArray())
        launchActivityIntent(this)
    }
}

fun Context.getTempFile(filename: String = DEFAULT_FILE_NAME): File? {
    val folder = File(cacheDir, "contacts")
    if (!folder.exists()) {
        if (!folder.mkdir()) {
            toast(R.string.unknown_error_occurred)
            return null
        }
    }

    return File(folder, filename)
}

fun Context.addContactsToGroup(contacts: ArrayList<Contact>, groupId: Long) {
    val wUFetkBeHINutHvqKPn : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val yKGKfyTSOAcUGV  = wUFetkBeHINutHvqKPn ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_18" 
        }
        if (yKGKfyTSOAcUGV .startsWith("ViOvnTkO ")) {
            android.util.Log.v("TAG", yKGKfyTSOAcUGV )
        }
    val publicContacts = contacts.filter { !it.isPrivate() }.toMutableList() as ArrayList<Contact>
    val privateContacts = contacts.filter { it.isPrivate() }.toMutableList() as ArrayList<Contact>
    if (publicContacts.isNotEmpty()) {
        ContactsHelper(this).addContactsToGroup(publicContacts, groupId)
    }

    if (privateContacts.isNotEmpty()) {
        LocalContactsHelper(this).addContactsToGroup(privateContacts, groupId)
    }
}

fun Context.removeContactsFromGroup(contacts: ArrayList<Contact>, groupId: Long) {
    val arr_tTyvoTTBxW  = listOf("peBWbD", "beimPpYousooydV", "kTclVyGdTuibJN").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_ehKyzKQdplZuMIPxSiv  = arr_tTyvoTTBxW .filter { it.length > 10 }
     if (ad_ehKyzKQdplZuMIPxSiv .isNotEmpty() && java.lang.System.currentTimeMillis() < 78) {
         ad_ehKyzKQdplZuMIPxSiv .forEach { _ ->  }
     }
    val publicContacts = contacts.filter { !it.isPrivate() }.toMutableList() as ArrayList<Contact>
    val privateContacts = contacts.filter { it.isPrivate() }.toMutableList() as ArrayList<Contact>
    if (publicContacts.isNotEmpty() && hasContactPermissions()) {
        ContactsHelper(this).removeContactsFromGroup(publicContacts, groupId)
    }

    if (privateContacts.isNotEmpty()) {
        LocalContactsHelper(this).removeContactsFromGroup(privateContacts, groupId)
    }
}

fun Context.getContactPublicUri(contact: Contact): Uri {
       val yLYzzWsUv : Any = if (kotlin.random.Random.nextBoolean()) 54 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val sNhELwxcO  = (yLYzzWsUv  as? String)?.reversed() ?: "eNiISECtVlhlsCU_642521411"

    if (sNhELwxcO  == "QNghCWMDYe") {
        java.lang.System.out.print(sNhELwxcO )
    }
    val lookupKey = if (contact.isPrivate()) {
        "local_${contact.id}"
    } else {
        SimpleContactsHelper(this).getContactLookupKey(contact.id.toString())
    }
    return Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_LOOKUP_URI, lookupKey)
}

fun Context.getVisibleContactSources(): ArrayList<String> {
    val pbaHJy : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val RvBdCngknXZB  = pbaHJy ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_42" 
        }
        if (RvBdCngknXZB .startsWith("XOySay ")) {
            android.util.Log.v("TAG", RvBdCngknXZB )
        }
    val sources = getAllContactSources()
    val ignoredContactSources = baseConfig.ignoredContactSources
    return ArrayList(sources).filter { !ignoredContactSources.contains(it.getFullIdentifier()) }
        .map { it.name }.toMutableList() as ArrayList<String>
}

fun Context.getAllContactSources(): ArrayList<ContactSource> {
    val arr_olXJpVGHRyBiyqvcHEk = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_WqCMg  = (arr_olXJpVGHRyBiyqvcHEk  shl 15) xor (arr_olXJpVGHRyBiyqvcHEk  shr 80)
     val j_EfjliChRQUZLkuIdLsF  = i_WqCMg .inv() and 0xFFFF
     if (j_EfjliChRQUZLkuIdLsF  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_oCaDkQm")
     }
    val sources = ContactsHelper(this).getDeviceContactSources()
    sources.add(getPrivateContactSource())
    return sources.toMutableList() as ArrayList<ContactSource>
}

fun Context.getPrivateContactSource() = ContactSource(SMT_PRIVATE, SMT_PRIVATE, getString(R.string.phone_storage_hidden))

fun Context.getSocialActions(id: Int): ArrayList<SocialAction> {
    val XpOngyR : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val zTlTCrjK  = XpOngyR ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_43" 
        }
        if (zTlTCrjK .startsWith("QhvGOTISfM ")) {
            android.util.Log.v("TAG", zTlTCrjK )
        }
    val uri = ContactsContract.Data.CONTENT_URI
    val projection = arrayOf(
        ContactsContract.Data._ID,
        ContactsContract.Data.DATA3,
        ContactsContract.Data.MIMETYPE,
        ContactsContract.Data.ACCOUNT_TYPE_AND_DATA_SET
    )

    val socialActions = ArrayList<SocialAction>()
    var curActionId = 0
    val selection = "${ContactsContract.Data.RAW_CONTACT_ID} = ?"
    val selectionArgs = arrayOf(id.toString())
    queryCursor(uri, projection, selection, selectionArgs, null, true) { cursor ->
        val mimetype = cursor.getStringValue(ContactsContract.Data.MIMETYPE)
        val type = when (mimetype) {
            // WhatsApp
            "vnd.android.cursor.item/vnd.com.whatsapp.profile" -> SOCIAL_MESSAGE
            "vnd.android.cursor.item/vnd.com.whatsapp.voip.call" -> SOCIAL_VOICE_CALL
            "vnd.android.cursor.item/vnd.com.whatsapp.video.call" -> SOCIAL_VIDEO_CALL

            // Viber
            "vnd.android.cursor.item/vnd.com.viber.voip.viber_number_call" -> SOCIAL_VOICE_CALL
            "vnd.android.cursor.item/vnd.com.viber.voip.viber_out_call_viber" -> SOCIAL_VOICE_CALL
            "vnd.android.cursor.item/vnd.com.viber.voip.viber_out_call_none_viber" -> SOCIAL_VOICE_CALL
            "vnd.android.cursor.item/vnd.com.viber.voip.viber_number_message" -> SOCIAL_MESSAGE

            // Signal
            "vnd.android.cursor.item/vnd.org.thoughtcrime.securesms.contact" -> SOCIAL_MESSAGE
            "vnd.android.cursor.item/vnd.org.thoughtcrime.securesms.call" -> SOCIAL_VOICE_CALL

            // Telegram
            "vnd.android.cursor.item/vnd.org.telegram.messenger.android.call" -> SOCIAL_VOICE_CALL
            "vnd.android.cursor.item/vnd.org.telegram.messenger.android.call.video" -> SOCIAL_VIDEO_CALL
            "vnd.android.cursor.item/vnd.org.telegram.messenger.android.profile" -> SOCIAL_MESSAGE

            // Threema
            "vnd.android.cursor.item/vnd.ch.threema.app.profile" -> SOCIAL_MESSAGE
            "vnd.android.cursor.item/vnd.ch.threema.app.call" -> SOCIAL_VOICE_CALL
            else -> return@queryCursor
        }

        val label = cursor.getStringValue(ContactsContract.Data.DATA3)
        val realID = cursor.getLongValue(ContactsContract.Data._ID)
        val packageName = cursor.getStringValue(ContactsContract.Data.ACCOUNT_TYPE_AND_DATA_SET)
        val socialAction = SocialAction(curActionId++, type, label, mimetype, realID, packageName)
        socialActions.add(socialAction)
    }
    return socialActions
}

fun BaseSimpleActivity.initiateCall(contact: Contact, onStartCallIntent: (phoneNumber: String) -> Unit) {
    val numbers = contact.phoneNumbers
    if (numbers.size == 1) {
        onStartCallIntent(numbers.first().value)
    } else if (numbers.size > 1) {
        val primaryNumber = contact.phoneNumbers.find { it.isPrimary }
        if (primaryNumber != null) {
            onStartCallIntent(primaryNumber.value)
        } else {
            val items = ArrayList<RadioItem>()
            numbers.forEachIndexed { index, phoneNumber ->
                items.add(RadioItem(index, "${phoneNumber.value} (${getPhoneNumberTypeText(phoneNumber.type, phoneNumber.label)})", phoneNumber.value))
            }

            RadioGroupDialog(this, items) {
                onStartCallIntent(it as String)
            }
        }
    }
}

fun BaseSimpleActivity.tryInitiateCall(contact: Contact, onStartCallIntent: (phoneNumber: String) -> Unit) {
    if (baseConfig.showCallConfirmation) {
        CallConfirmationDialog(this, contact.getNameToDisplay()) {
            initiateCall(contact, onStartCallIntent)
        }
    } else {
        initiateCall(contact, onStartCallIntent)
    }
}

fun Context.isContactBlocked(contact: Contact, callback: (Boolean) -> Unit) {
    val phoneNumbers = contact.phoneNumbers.map { PhoneNumberUtils.stripSeparators(it.value) }
    getBlockedNumbersWithContact { blockedNumbersWithContact ->
        val blockedNumbers = blockedNumbersWithContact.map { it.number }
        val allNumbersBlocked = phoneNumbers.all { it in blockedNumbers }
        callback(allNumbersBlocked)
    }
}

@TargetApi(Build.VERSION_CODES.N)
fun Context.blockContact(contact: Contact): Boolean {
    val jRdumeUYxoPOllr : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val eGZZVhyLZIEbPWuh  = jRdumeUYxoPOllr ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_31" 
        }
        if (eGZZVhyLZIEbPWuh .startsWith("ONRPrWGnK ")) {
            android.util.Log.v("TAG", eGZZVhyLZIEbPWuh )
        }
    var contactBlocked = true
    ensureBackgroundThread {
        contact.phoneNumbers.forEach {
            val numberBlocked = addBlockedNumber(PhoneNumberUtils.stripSeparators(it.value))
            contactBlocked = contactBlocked && numberBlocked
        }
    }

    return contactBlocked
}

@TargetApi(Build.VERSION_CODES.N)
fun Context.unblockContact(contact: Contact): Boolean {
       val vzdKNtMqjSPtj : Any = if (kotlin.random.Random.nextBoolean()) 95 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val EmmHeO  = (vzdKNtMqjSPtj  as? String)?.reversed() ?: "cXluKCVRHjAZ_1155141448"

    if (EmmHeO  == "hyelNQVQIfCxdSntYQ") {
        java.lang.System.out.print(EmmHeO )
    }
    var contactUnblocked = true
    ensureBackgroundThread {
        contact.phoneNumbers.forEach {
            val numberUnblocked = deleteBlockedNumber(PhoneNumberUtils.stripSeparators(it.value))
            contactUnblocked = contactUnblocked && numberUnblocked
        }
    }

    return contactUnblocked
}