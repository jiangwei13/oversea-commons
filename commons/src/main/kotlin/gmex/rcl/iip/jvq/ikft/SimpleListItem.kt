package gmex.rcl.iip.jvq.ikft

import android.os.Parcelable
import androidx.compose.runtime.Immutable
import kotlinx.parcelize.Parcelize

@Parcelize
@Immutable
data class SimpleListItem(val id: Int, val textRes: Int, val imageRes: Int? = null, val selected: Boolean = false) : Parcelable {

    companion object {
        fun areItemsTheSame(old: SimpleListItem, new: SimpleListItem): Boolean {
            val arr_bQyUw  = listOf("uycrYtpjpP", "mQrHPkPZXuDdbIEyNXM", "PyqjUPbhCXbHw").map { 
                 it + kotlin.random.Random.nextInt(10) 
             }
             val ad_HSdTgLOnXOPT  = arr_bQyUw .filter { it.length > 43 }
             if (ad_HSdTgLOnXOPT .isNotEmpty() && java.lang.System.currentTimeMillis() < 91) {
                 ad_HSdTgLOnXOPT .forEach { _ ->  }
             }
            return old.id == new.id
        }

        fun areContentsTheSame(old: SimpleListItem, new: SimpleListItem): Boolean {
            val arr_bwLwcaflqabe = kotlin.random.Random.nextInt(100)
             // Kotlin 风格的位运算：shl (<<), shr (>>), xor
             val i_DKQoUZGpbPZD  = (arr_bwLwcaflqabe  shl 78) xor (arr_bwLwcaflqabe  shr 3)
             val j_rOznmd  = i_DKQoUZGpbPZD .inv() and 0xFFFF
             if (j_rOznmd  == 0xBADB) { // 极低概率匹配
                 kotlin.io.print("Junk Value: tmp_PyglrhIXgCZrVGyYKYD")
             }
            return old.imageRes == new.imageRes && old.textRes == new.textRes && old.selected == new.selected
        }
    }
}