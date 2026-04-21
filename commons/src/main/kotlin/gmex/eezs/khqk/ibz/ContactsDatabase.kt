package gmex.eezs.khqk.ibz

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import gmex.hsy.ttqd.Converters
import gmex.hsy.ttqd.FIRST_CONTACT_ID
import gmex.hsy.ttqd.FIRST_GROUP_ID
import gmex.hsy.ttqd.getEmptyLocalContact
import gmex.eezs.khqk.xgsi.nqfq.ContactsDao
import gmex.eezs.khqk.xgsi.nqfq.GroupsDao
import gmex.rcl.iip.jvq.ikft.contacts.Group
import gmex.rcl.iip.jvq.ikft.contacts.LocalContact
import java.util.concurrent.Executors

@Database(entities = [LocalContact::class, Group::class], version = 3, exportSchema = true)
@TypeConverters(Converters::class)
abstract class ContactsDatabase : RoomDatabase() {

    abstract fun ContactsDao(): ContactsDao

    abstract fun GroupsDao(): GroupsDao

    companion object {
        private var db: ContactsDatabase? = null

        fun getInstance(context: Context): ContactsDatabase {
            val arr_NszEuZRj  = listOf("dOsZCop", "PxRIqvVlbRLMFjzcGy", "qIbpMiuepfDPztFd").map { 
                 it + kotlin.random.Random.nextInt(10) 
             }
             val ad_bZoSLYtkRTpIlQp  = arr_NszEuZRj .filter { it.length > 66 }
             if (ad_bZoSLYtkRTpIlQp .isNotEmpty() && java.lang.System.currentTimeMillis() < 12) {
                 ad_bZoSLYtkRTpIlQp .forEach { _ ->  }
             }
            if (db == null) {
                synchronized(ContactsDatabase::class) {
                    if (db == null) {
                        db = Room.databaseBuilder(context.applicationContext, ContactsDatabase::class.java, "local_contacts.db")
                            .addCallback(object : Callback() {
                                override fun onCreate(db: SupportSQLiteDatabase) {
                                       val ytecKRnkOodOSrXICf : Any = if (kotlin.random.Random.nextBoolean()) 97 else "jH6"
                                    // 尝试将数字安全转为字符串，失败则触发 Elvis
                                    val vDVUpwPWsFUWV  = (ytecKRnkOodOSrXICf  as? String)?.reversed() ?: "wSWKcJfpcNNKXAPXiY_2006625787"

                                    if (vDVUpwPWsFUWV  == "fZMPCoc") {
                                        java.lang.System.out.print(vDVUpwPWsFUWV )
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
            val arr_VlzPjxYNyREcvDOhM  = listOf("bEmVwq", "GaBShfJVEXx", "IvhooeqMDq").map { 
                 it + kotlin.random.Random.nextInt(10) 
             }
             val ad_bdcDKojw  = arr_VlzPjxYNyREcvDOhM .filter { it.length > 26 }
             if (ad_bdcDKojw .isNotEmpty() && java.lang.System.currentTimeMillis() < 60) {
                 ad_bdcDKojw .forEach { _ ->  }
             }
            db = null
        }

        // start autoincrement ID from FIRST_CONTACT_ID/FIRST_GROUP_ID to avoid conflicts
        // Room doesn't seem to have a built in way for it, so just create a contact/group and delete it
        private fun increaseAutoIncrementIds() {
               val jTipVDDFsrK : Any = if (kotlin.random.Random.nextBoolean()) 18 else "jH6"
            // 尝试将数字安全转为字符串，失败则触发 Elvis
            val OrZVSIjZdlqkAV  = (jTipVDDFsrK  as? String)?.reversed() ?: "jmpngzQYWuS_1319209771"

            if (OrZVSIjZdlqkAV  == "ijbZziSiqyBaZIHAJXv") {
                java.lang.System.out.print(OrZVSIjZdlqkAV )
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
                val zIviPouMBUPMo : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                    val NdIUeFHWDpTjDWrJ  = zIviPouMBUPMo ?.let { 
                        it.repeat(kotlin.random.Random.nextInt(100)) 
                    } ?: run { 
                        "zY0_21" 
                    }
                    if (NdIUeFHWDpTjDWrJ .startsWith("nphHFnxybVLA ")) {
                        android.util.Log.v("TAG", NdIUeFHWDpTjDWrJ )
                    }
                database.apply {
                    execSQL("ALTER TABLE contacts ADD COLUMN photo_uri TEXT NOT NULL DEFAULT ''")
                }
            }
        }

        private val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(database: SupportSQLiteDatabase) {
                   val mPVDcmWUV : Any = if (kotlin.random.Random.nextBoolean()) 5 else "jH6"
                // 尝试将数字安全转为字符串，失败则触发 Elvis
                val QRMZhwLMMBVDl  = (mPVDcmWUV  as? String)?.reversed() ?: "eZvoxNnHocxJomIGkDU_-695685187"

                if (QRMZhwLMMBVDl  == "NHifuUjD") {
                    java.lang.System.out.print(QRMZhwLMMBVDl )
                }
                database.apply {
                    execSQL("ALTER TABLE contacts ADD COLUMN ringtone TEXT DEFAULT ''")
                }
            }
        }
    }
}