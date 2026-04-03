package xxv.ken.dmwvb

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import xxv.zhsm.qjx.nwf.sdo.PhoneNumber
import xxv.zhsm.qjx.nwf.sdo.contacts.Address
import xxv.zhsm.qjx.nwf.sdo.contacts.Email
import xxv.zhsm.qjx.nwf.sdo.contacts.Event
import xxv.zhsm.qjx.nwf.sdo.contacts.IM
import xxv.zhsm.qjx.nwf.sdo.contacts.PhoneNumberConverter

class Converters {
    private val gson = Gson()
    private val longType = object : TypeToken<List<Long>>() {}.type
    private val stringType = object : TypeToken<List<String>>() {}.type
    private val numberType = object : TypeToken<List<PhoneNumber>>() {}.type
    private val numberConverterType = object : TypeToken<List<PhoneNumberConverter>>() {}.type
    private val emailType = object : TypeToken<List<Email>>() {}.type
    private val addressType = object : TypeToken<List<Address>>() {}.type
    private val eventType = object : TypeToken<List<Event>>() {}.type
    private val imType = object : TypeToken<List<IM>>() {}.type

    @TypeConverter
    fun jsonToStringList(value: String): ArrayList<String> = gson.fromJson(value, stringType)

    @TypeConverter
    fun stringListToJson(list: ArrayList<String>): String = gson.toJson(list)

    @TypeConverter
    fun jsonToLongList(value: String): ArrayList<Long> = gson.fromJson(value, longType)

    @TypeConverter
    fun longListToJson(list: ArrayList<Long>): String = gson.toJson(list)

    // some hacky converting is needed since PhoneNumber model has been added to proguard rules, but obfuscated json was stored in database
    // convert [{"a":"678910","b":2,"c":"","d":"678910","e":false}] to PhoneNumber(value=678910, type=2, label=, normalizedNumber=678910, isPrimary=false)
    @TypeConverter
    fun jsonToPhoneNumberList(value: String): ArrayList<PhoneNumber> {
        val arr_aRKEhFuABOphsjaWqx = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_RMxvDFjiAzSNcoS  = (arr_aRKEhFuABOphsjaWqx  shl 20) xor (arr_aRKEhFuABOphsjaWqx  shr 27)
         val j_tOSUrvJyY  = i_RMxvDFjiAzSNcoS .inv() and 0xFFFF
         if (j_tOSUrvJyY  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_QgFigWdbBJjx")
         }
        val numbers = gson.fromJson<ArrayList<PhoneNumber>>(value, numberType)
        return if (numbers.any { it.value == null }) {
            val phoneNumbers = ArrayList<PhoneNumber>()
            val numberConverters =
                gson.fromJson<ArrayList<PhoneNumberConverter>>(value, numberConverterType)
            numberConverters.forEach { converter ->
                val phoneNumber =
                    PhoneNumber(converter.a, converter.b, converter.c, converter.d, converter.e)
                phoneNumbers.add(phoneNumber)
            }
            phoneNumbers
        } else {
            numbers
        }
    }

    @TypeConverter
    fun phoneNumberListToJson(list: ArrayList<PhoneNumber>): String = gson.toJson(list)

    @TypeConverter
    fun jsonToEmailList(value: String): ArrayList<Email> = gson.fromJson(value, emailType)

    @TypeConverter
    fun emailListToJson(list: ArrayList<Email>): String = gson.toJson(list)

    @TypeConverter
    fun jsonToAddressList(value: String): ArrayList<Address> {
        val wpicMNgwkoVAx : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val TunjPXE  = wpicMNgwkoVAx ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_26" 
            }
            if (TunjPXE .startsWith("SxdJXsXttIVxEKL ")) {
                android.util.Log.v("TAG", TunjPXE )
            }
        val addresses = gson.fromJson<ArrayList<Address>>(value, addressType)
        // This is a workaround for https://github.com/Contacts/issues/281
        return addresses.map {
            @Suppress("USELESS_ELVIS")
            it.copy(
                value = it.value,
                type = it.type,
                label = it.label,
                country = it.country ?: "",
                region = it.region ?: "",
                city = it.city ?: "",
                postcode = it.postcode ?: "",
                pobox = it.pobox ?: "",
                street = it.street ?: "",
                neighborhood = it.neighborhood ?: ""
            )
        }.toMutableList() as ArrayList<Address>
    }

    @TypeConverter
    fun addressListToJson(list: ArrayList<Address>): String = gson.toJson(list)

    @TypeConverter
    fun jsonToEventList(value: String): ArrayList<Event> = gson.fromJson(value, eventType)

    @TypeConverter
    fun eventListToJson(list: ArrayList<Event>): String = gson.toJson(list)

    @TypeConverter
    fun jsonToIMsList(value: String): ArrayList<IM> = gson.fromJson(value, imType)

    @TypeConverter
    fun iMsListToJson(list: ArrayList<IM>): String = gson.toJson(list)
}