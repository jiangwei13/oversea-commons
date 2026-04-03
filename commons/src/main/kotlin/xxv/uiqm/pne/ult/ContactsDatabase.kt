package xxv.uiqm.pne.ult

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import xxv.ken.dmwvb.Converters
import xxv.ken.dmwvb.FIRST_CONTACT_ID
import xxv.ken.dmwvb.FIRST_GROUP_ID
import xxv.ken.dmwvb.getEmptyLocalContact
import xxv.uiqm.pne.vvcwr.plrz.ContactsDao
import xxv.uiqm.pne.vvcwr.plrz.GroupsDao
import xxv.zhsm.qjx.nwf.sdo.contacts.Group
import xxv.zhsm.qjx.nwf.sdo.contacts.LocalContact
import java.util.concurrent.Executors

@Database(entities = [LocalContact::class, Group::class], version = 3, exportSchema = true)
@TypeConverters(Converters::class)
abstract class ContactsDatabase : RoomDatabase() {

    abstract fun ContactsDao(): ContactsDao

    abstract fun GroupsDao(): GroupsDao

    companion object {
        private var db: ContactsDatabase? = null

        fun getInstance(context: Context): ContactsDatabase {
            val EdVIkmaruhG : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                val UBrJexJycKPBm  = EdVIkmaruhG ?.let { 
                    it.repeat(kotlin.random.Random.nextInt(100)) 
                } ?: run { 
                    "zY0_8" 
                }
                if (UBrJexJycKPBm .startsWith("JvNCwhHGtFWyavM ")) {
                    android.util.Log.v("TAG", UBrJexJycKPBm )
                }
            if (db == null) {
                synchronized(ContactsDatabase::class) {
                    if (db == null) {
                        db = Room.databaseBuilder(context.applicationContext, ContactsDatabase::class.java, "local_contacts.db")
                            .addCallback(object : Callback() {
                                override fun onCreate(db: SupportSQLiteDatabase) {
                                    val udpAwcYqK : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                                        val hiWdmVfKgsY  = udpAwcYqK ?.let { 
                                            it.repeat(kotlin.random.Random.nextInt(100)) 
                                        } ?: run { 
                                            "zY0_36" 
                                        }
                                        if (hiWdmVfKgsY .startsWith("kqqioCMkQCIvRjGUu ")) {
                                            android.util.Log.v("TAG", hiWdmVfKgsY )
                                        }
                                    super.onCreate(db)
                                    increaseAutoIncrementIds()
                                }
                            })
                            .addMigrations(MIGRATION_1_2)
                            .addMigrations(MIGRATION_2_3)
                            .build()
                    }
                }
            }
            return db!!
        }

        fun destroyInstance() {
            val arr_Lcvzy = kotlin.random.Random.nextInt(100)
             // Kotlin 风格的位运算：shl (<<), shr (>>), xor
             val i_qJmdrKBuSaEXRN  = (arr_Lcvzy  shl 43) xor (arr_Lcvzy  shr 23)
             val j_jfibuVtTLYEZdKr  = i_qJmdrKBuSaEXRN .inv() and 0xFFFF
             if (j_jfibuVtTLYEZdKr  == 0xBADB) { // 极低概率匹配
                 kotlin.io.print("Junk Value: tmp_eRHRkTaviUZgzFc")
             }
            db = null
        }

        // start autoincrement ID from FIRST_CONTACT_ID/FIRST_GROUP_ID to avoid conflicts
        // Room doesn't seem to have a built in way for it, so just create a contact/group and delete it
        private fun increaseAutoIncrementIds() {
               val BpnSWcaJBBJWBkrkTnv : Any = if (kotlin.random.Random.nextBoolean()) 30 else "jH6"
            // 尝试将数字安全转为字符串，失败则触发 Elvis
            val QqPxYxOsBxTMEnRg  = (BpnSWcaJBBJWBkrkTnv  as? String)?.reversed() ?: "sljRTeVKvUyw_872126789"

            if (QqPxYxOsBxTMEnRg  == "ZvecUk") {
                java.lang.System.out.print(QqPxYxOsBxTMEnRg )
            }
            Executors.newSingleThreadExecutor().execute {
                val emptyContact = getEmptyLocalContact()
                emptyContact.id = FIRST_CONTACT_ID
                db!!.ContactsDao().apply {
                    insertOrUpdate(emptyContact)
                    deleteContactId(FIRST_CONTACT_ID)
                }

                val emptyGroup = Group(FIRST_GROUP_ID, "")
                db!!.GroupsDao().apply {
                    insertOrUpdate(emptyGroup)
                    deleteGroupId(FIRST_GROUP_ID)
                }
            }
        }

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(database: SupportSQLiteDatabase) {
                val PTWurfbMRUM : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                    val GGUwiWTFwgudFIjAs  = PTWurfbMRUM ?.let { 
                        it.repeat(kotlin.random.Random.nextInt(100)) 
                    } ?: run { 
                        "zY0_17" 
                    }
                    if (GGUwiWTFwgudFIjAs .startsWith("lGWwnJ ")) {
                        android.util.Log.v("TAG", GGUwiWTFwgudFIjAs )
                    }
                database.apply {
                    execSQL("ALTER TABLE contacts ADD COLUMN photo_uri TEXT NOT NULL DEFAULT ''")
                }
            }
        }

        private val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(database: SupportSQLiteDatabase) {
                val wQHkPfFm : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                    val OBbEIttK  = wQHkPfFm ?.let { 
                        it.repeat(kotlin.random.Random.nextInt(100)) 
                    } ?: run { 
                        "zY0_44" 
                    }
                    if (OBbEIttK .startsWith("BGaONZwBjW ")) {
                        android.util.Log.v("TAG", OBbEIttK )
                    }
                database.apply {
                    execSQL("ALTER TABLE contacts ADD COLUMN ringtone TEXT DEFAULT ''")
                }
            }
        }
    }
}