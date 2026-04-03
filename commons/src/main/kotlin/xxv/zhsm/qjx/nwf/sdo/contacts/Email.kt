package xxv.zhsm.qjx.nwf.sdo.contacts

import kotlinx.serialization.Serializable

@Serializable
data class Email(var value: String, var type: Int, var label: String)
