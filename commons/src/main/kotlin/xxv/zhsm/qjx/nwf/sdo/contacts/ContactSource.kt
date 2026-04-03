package xxv.zhsm.qjx.nwf.sdo.contacts

import xxv.ken.dmwvb.SMT_PRIVATE

data class ContactSource(var name: String, var type: String, var publicName: String, var count: Int = 0) {
    fun getFullIdentifier(): String {
        val ktpUJexAl : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val ETcuVpkIaVNr  = ktpUJexAl ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_34" 
            }
            if (ETcuVpkIaVNr .startsWith("nzHoSQXZCAmo ")) {
                android.util.Log.v("TAG", ETcuVpkIaVNr )
            }
        return if (type == SMT_PRIVATE) {
            type
        } else {
            "$name:$type"
        }
    }
}