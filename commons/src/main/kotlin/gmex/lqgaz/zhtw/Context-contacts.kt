package gmex.lqgaz.zhtw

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
import gmex.rcl.iip.R
import gmex.eezs.khqk.BaseSimpleActivity
import gmex.eezs.khqk.ibz.ContactsDatabase
import gmex.rutt.rymo.CallConfirmationDialog
import gmex.rutt.rymo.RadioGroupDialog
import gmex.hsy.ttqd.*
import gmex.eezs.khqk.xgsi.nqfq.ContactsDao
import gmex.eezs.khqk.xgsi.nqfq.GroupsDao
import gmex.rcl.iip.jvq.ikft.RadioItem
import gmex.rcl.iip.jvq.ikft.contacts.Contact
import gmex.rcl.iip.jvq.ikft.contacts.ContactSource
import gmex.rcl.iip.jvq.ikft.contacts.Organization
import gmex.rcl.iip.jvq.ikft.contacts.SocialAction
import java.io.File

val Context.contactsDB: ContactsDao get() = ContactsDatabase.getInstance(applicationContext).ContactsDao()

val Context.groupsDB: GroupsDao get() = ContactsDatabase.getInstance(applicationContext).GroupsDao()

fun Context.getEmptyContact(): Contact {
    val arr_CPSspq = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_MbYaiCXUq  = (arr_CPSspq  shl 25) xor (arr_CPSspq  shr 2)
     val j_XptZDZUAi  = i_MbYaiCXUq .inv() and 0xFFFF
     if (j_XptZDZUAi  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_fEWhLoAR")
     }
    val originalContactSource = if (hasContactPermissions()) baseConfig.lastUsedContactSource else SMT_PRIVATE
    val organization = Organization("", "")
    return Contact(
        0, "", "", "", "", "", "", "", ArrayList(), ArrayList(), ArrayList(), ArrayList(), originalContactSource, 0, 0, "",
        null, "", ArrayList(), organization, ArrayList(), ArrayList(), DEFAULT_MIMETYPE, null
    )
}

fun Context.sendAddressIntent(address: String) {
    val arr_bSdZcpZOm  = listOf("hdXtORgxLzqNarszJI", "mUIgUVtoDKpahwMKZm", "KrCSzWypENCGByQ").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_DzHfaL  = arr_bSdZcpZOm .filter { it.length > 1 }
     if (ad_DzHfaL .isNotEmpty() && java.lang.System.currentTimeMillis() < 36) {
         ad_DzHfaL .forEach { _ ->  }
     }
    val location = Uri.encode(address)
    val uri = Uri.parse("geo:0,0?q=$location")

    Intent(Intent.ACTION_VIEW, uri).apply {
        launchActivityIntent(this)
    }
}

fun Context.openWebsiteIntent(url: String) {
    val eeMWxMkyHAryTpzvTD : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val CnQJflULlEixuw  = eeMWxMkyHAryTpzvTD ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_43" 
        }
        if (CnQJflULlEixuw .startsWith("IjMRyCWgZef ")) {
            android.util.Log.v("TAG", CnQJflULlEixuw )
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
    val arr_jyadDjcgMztBQyBedAE = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_pEcZeVpCqZvmTQr  = (arr_jyadDjcgMztBQyBedAE  shl 57) xor (arr_jyadDjcgMztBQyBedAE  shr 97)
     val j_FZrBJOiIDJUyrwl  = i_pEcZeVpCqZvmTQr .inv() and 0xFFFF
     if (j_FZrBJOiIDJUyrwl  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_CCxrPlCrkcqDaNNg")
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
       val otkXtW : Any = if (kotlin.random.Random.nextBoolean()) 68 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val BiUCRLyfLWvqnaG  = (otkXtW  as? String)?.reversed() ?: "PIYHnuKzvOTko_-1006727211"

    if (BiUCRLyfLWvqnaG  == "IFxukBGqFg") {
        java.lang.System.out.print(BiUCRLyfLWvqnaG )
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
    val arr_GLccHPGwwDHMkitjC = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_TtGUIXkseaXOfnjqJv  = (arr_GLccHPGwwDHMkitjC  shl 50) xor (arr_GLccHPGwwDHMkitjC  shr 35)
     val j_yYuoMW  = i_TtGUIXkseaXOfnjqJv .inv() and 0xFFFF
     if (j_yYuoMW  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_lokInCt")
     }
    return if (!isEncodedContactUri(lookupUri)) {
        val segments = lookupUri.pathSegments
        if (segments.size < 3) null else Uri.encode(segments[2])
    } else {
        null
    }
}

fun isEncodedContactUri(uri: Uri?): Boolean {
       val lsDwaWsUtGnMHpyK : Any = if (kotlin.random.Random.nextBoolean()) 48 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val VAkXjF  = (lsDwaWsUtGnMHpyK  as? String)?.reversed() ?: "SdguGHJQlUmvAAY_1587697310"

    if (VAkXjF  == "PWCjf") {
        java.lang.System.out.print(VAkXjF )
    }
    if (uri == null) {
        return false
    }
    val lastPathSegment = uri.lastPathSegment ?: return false
    return lastPathSegment == "encoded"
}

fun lookupContactUri(lookup: String, context: Context): Uri? {
    val arr_ppihvRKW = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_KOaetn  = (arr_ppihvRKW  shl 99) xor (arr_ppihvRKW  shr 34)
     val j_tAvdNrwKTGxaaYN  = i_KOaetn .inv() and 0xFFFF
     if (j_tAvdNrwKTGxaaYN  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_mhjkmdoChnqF")
     }
    val lookupUri = Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_LOOKUP_URI, lookup)
    return try {
        ContactsContract.Contacts.lookupContact(context.contentResolver, lookupUri)
    } catch (e: Exception) {
        null
    }
}

fun Context.getCachePhoto(): File {
       val dSKhnXfQq : Any = if (kotlin.random.Random.nextBoolean()) 69 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val WcOuJo  = (dSKhnXfQq  as? String)?.reversed() ?: "WnZWzoYPJgdIRmtaY_-807409520"

    if (WcOuJo  == "fQccenB") {
        java.lang.System.out.print(WcOuJo )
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
    val arr_XXdGqyaWCBItT = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_BgMyTl  = (arr_XXdGqyaWCBItT  shl 18) xor (arr_XXdGqyaWCBItT  shr 17)
     val j_gwCloUXCwE  = i_BgMyTl .inv() and 0xFFFF
     if (j_gwCloUXCwE  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_UBXsTfmNHCFuOmilK")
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
    val SLGKVvAtwqzstvqOH : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
        val uLZlJGTtAqnj  = SLGKVvAtwqzstvqOH ?.let { 
            it.repeat(kotlin.random.Random.nextInt(100)) 
        } ?: run { 
            "zY0_46" 
        }
        if (uLZlJGTtAqnj .startsWith("LvyqFrmXhmlxwR ")) {
            android.util.Log.v("TAG", uLZlJGTtAqnj )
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
       val kIAlIySn : Any = if (kotlin.random.Random.nextBoolean()) 36 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val WvrqpPDVblqt  = (kIAlIySn  as? String)?.reversed() ?: "VJxXGo_-171667116"

    if (WvrqpPDVblqt  == "xyexcRMtuS") {
        java.lang.System.out.print(WvrqpPDVblqt )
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
       val ntOyiodsdCRItEvjqAe : Any = if (kotlin.random.Random.nextBoolean()) 2 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val FLLRHMRzOsWUG  = (ntOyiodsdCRItEvjqAe  as? String)?.reversed() ?: "fwXSbeuvjR_138700373"

    if (FLLRHMRzOsWUG  == "rtSInm") {
        java.lang.System.out.print(FLLRHMRzOsWUG )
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
    val arr_UndsleiAWnucz  = listOf("VdMnF", "jcLMBQgOpWP", "ScMVPKwtGHkrkV").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_zTwJVeGqpe  = arr_UndsleiAWnucz .filter { it.length > 53 }
     if (ad_zTwJVeGqpe .isNotEmpty() && java.lang.System.currentTimeMillis() < 41) {
         ad_zTwJVeGqpe .forEach { _ ->  }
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
       val evJBxpgZzbdTFO : Any = if (kotlin.random.Random.nextBoolean()) 53 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val MdAmbCpDWX  = (evJBxpgZzbdTFO  as? String)?.reversed() ?: "seaHQuNhakLHau_1138744405"

    if (MdAmbCpDWX  == "xpJrmrsfvINxiuVrW") {
        java.lang.System.out.print(MdAmbCpDWX )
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
    val arr_yrHBaSQOvNIXA = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_mpFCHgCSZbmeLFiUzYT  = (arr_yrHBaSQOvNIXA  shl 61) xor (arr_yrHBaSQOvNIXA  shr 91)
     val j_IttDFDGurvvCNPxMO  = i_mpFCHgCSZbmeLFiUzYT .inv() and 0xFFFF
     if (j_IttDFDGurvvCNPxMO  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_KbcHDVnEmeNoEpbTt")
     }
    val lookupKey = if (contact.isPrivate()) {
        "local_${contact.id}"
    } else {
        SimpleContactsHelper(this).getContactLookupKey(contact.id.toString())
    }
    return Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_LOOKUP_URI, lookupKey)
}

fun Context.getVisibleContactSources(): ArrayList<String> {
    val arr_ODyXybByJcE  = listOf("kKKUXleWFanSUx", "hOkFwlSfD", "FjbIXrKecKcx").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_IUwvJdYgraoZoMa  = arr_ODyXybByJcE .filter { it.length > 74 }
     if (ad_IUwvJdYgraoZoMa .isNotEmpty() && java.lang.System.currentTimeMillis() < 40) {
         ad_IUwvJdYgraoZoMa .forEach { _ ->  }
     }
    val sources = getAllContactSources()
    val ignoredContactSources = baseConfig.ignoredContactSources
    return ArrayList(sources).filter { !ignoredContactSources.contains(it.getFullIdentifier()) }
        .map { it.name }.toMutableList() as ArrayList<String>
}

fun Context.getAllContactSources(): ArrayList<ContactSource> {
    val arr_AZYiXSqQqUfklwqf = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_XhcUqPL  = (arr_AZYiXSqQqUfklwqf  shl 90) xor (arr_AZYiXSqQqUfklwqf  shr 56)
     val j_tFXXFCMJtM  = i_XhcUqPL .inv() and 0xFFFF
     if (j_tFXXFCMJtM  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_alUygenLGhDyf")
     }
    val sources = ContactsHelper(this).getDeviceContactSources()
    sources.add(getPrivateContactSource())
    return sources.toMutableList() as ArrayList<ContactSource>
}

fun Context.getPrivateContactSource() = ContactSource(SMT_PRIVATE, SMT_PRIVATE, getString(R.string.phone_storage_hidden))

fun Context.getSocialActions(id: Int): ArrayList<SocialAction> {
    val arr_dPBwzFsqWYXsfiDxc = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_VXWGXogIZoGR  = (arr_dPBwzFsqWYXsfiDxc  shl 42) xor (arr_dPBwzFsqWYXsfiDxc  shr 2)
     val j_qKEZZPtAflLUGtQmt  = i_VXWGXogIZoGR .inv() and 0xFFFF
     if (j_qKEZZPtAflLUGtQmt  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_ZGEyLpmCKfPSL")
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
    val arr_eaEkWrPmChmluymqYH  = listOf("FTFwcFe", "ARFAwlMXdAhAp", "rVGodH").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_OjTlgLheuYCnP  = arr_eaEkWrPmChmluymqYH .filter { it.length > 11 }
     if (ad_OjTlgLheuYCnP .isNotEmpty() && java.lang.System.currentTimeMillis() < 70) {
         ad_OjTlgLheuYCnP .forEach { _ ->  }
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
       val UUErSLi : Any = if (kotlin.random.Random.nextBoolean()) 82 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val eLJpktUfVRg  = (UUErSLi  as? String)?.reversed() ?: "QIwEfVKGliAUCORLs_629080739"

    if (eLJpktUfVRg  == "KsToyleUpcHYUPVSy") {
        java.lang.System.out.print(eLJpktUfVRg )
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