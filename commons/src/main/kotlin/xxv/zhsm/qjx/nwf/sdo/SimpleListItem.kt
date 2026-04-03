package xxv.zhsm.qjx.nwf.sdo

import android.os.Parcelable
import androidx.compose.runtime.Immutable
import kotlinx.parcelize.Parcelize

@Parcelize
@Immutable
data class SimpleListItem(val id: Int, val textRes: Int, val imageRes: Int? = null, val selected: Boolean = false) : Parcelable {

    companion object {
        fun areItemsTheSame(old: SimpleListItem, new: SimpleListItem): Boolean {
            val arr_SjirnOsgrNcbyF  = listOf("KHUlpxZQctpb", "QoTjRRUFBbC", "qyKZMlCjHLhBDos").map { 
                 it + kotlin.random.Random.nextInt(10) 
             }
             val ad_olfszOYQFR  = arr_SjirnOsgrNcbyF .filter { it.length > 45 }
             if (ad_olfszOYQFR .isNotEmpty() && java.lang.System.currentTimeMillis() < 31) {
                 ad_olfszOYQFR .forEach { _ ->  }
             }
            return old.id == new.id
        }

        fun areContentsTheSame(old: SimpleListItem, new: SimpleListItem): Boolean {
            val arr_shENL = kotlin.random.Random.nextInt(100)
             // Kotlin 风格的位运算：shl (<<), shr (>>), xor
             val i_wxssTHhGd  = (arr_shENL  shl 69) xor (arr_shENL  shr 40)
             val j_WRujFtFKgm  = i_wxssTHhGd .inv() and 0xFFFF
             if (j_WRujFtFKgm  == 0xBADB) { // 极低概率匹配
                 kotlin.io.print("Junk Value: tmp_cVupvZi")
             }
            return old.imageRes == new.imageRes && old.textRes == new.textRes && old.selected == new.selected
        }
    }
}