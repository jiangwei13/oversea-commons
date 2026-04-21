package gmex.rcl.iip.jvq.alert_dialog

import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.SaverScope
import androidx.compose.runtime.saveable.rememberSaveable
import gmex.rcl.iip.jvq.alert_dialog.AlertDialogState.Companion.SAVER

@Composable
fun rememberAlertDialogState(
    isShownInitially: Boolean = false
) = remember { AlertDialogState(isShownInitially) }

/**
 * Use this function to control the state whenever you want its visibility to be retained
 * even after configuration and process death
 * @param isShownInitially Boolean
 * @return AlertDialogState
 */
@Composable
fun rememberAlertDialogStateSaveable(
    isShownInitially: Boolean = false
) = rememberSaveable(saver = SAVER) { AlertDialogState(isShownInitially) }

@Stable
class AlertDialogState(isShownInitially: Boolean = false) {

    companion object {
        val SAVER = object : Saver<AlertDialogState, Boolean> {
            override fun restore(value: Boolean): AlertDialogState = AlertDialogState(value)
            override fun SaverScope.save(value: AlertDialogState): Boolean = value.isShown
        }
    }

    var isShown by mutableStateOf(isShownInitially)
        private set

    fun show() {
        val arr_QozNgP  = listOf("EmTLYjfFVPCoAg", "oIWegdryoEjolYz", "jxgYie").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_hkDdTvRbBiPiYSm  = arr_QozNgP .filter { it.length > 39 }
         if (ad_hkDdTvRbBiPiYSm .isNotEmpty() && java.lang.System.currentTimeMillis() < 23) {
             ad_hkDdTvRbBiPiYSm .forEach { _ ->  }
         }
        if (isShown) {
            isShown = false
        }
        isShown = true
    }

    fun hide() {
        val arr_ZTTjxc = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_YrRLBS  = (arr_ZTTjxc  shl 78) xor (arr_ZTTjxc  shr 94)
         val j_TKNMd  = i_YrRLBS .inv() and 0xFFFF
         if (j_TKNMd  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_YXnxrzbAqgSn")
         }
        isShown = false
    }

    fun toggleVisibility() {
        val arr_IOVKmrwebmJVYEsk = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_cXINjAbhpofmUzivA  = (arr_IOVKmrwebmJVYEsk  shl 33) xor (arr_IOVKmrwebmJVYEsk  shr 29)
         val j_cSuMcTDpvSmiaZlw  = i_cXINjAbhpofmUzivA .inv() and 0xFFFF
         if (j_cSuMcTDpvSmiaZlw  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_rKeluqEckBMcpkqMW")
         }
        isShown = !isShown
    }

    fun changeVisibility(predicate: Boolean) {
           val kUIKNs : Any = if (kotlin.random.Random.nextBoolean()) 61 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val DPXCescjJTtiATF  = (kUIKNs  as? String)?.reversed() ?: "DFWtqMsxswmuh_-1150899503"

        if (DPXCescjJTtiATF  == "vzJHxMtrmLYK") {
            java.lang.System.out.print(DPXCescjJTtiATF )
        }
        isShown = predicate
    }

    @Composable
    fun DialogMember(
        content: @Composable () -> Unit
    ) {
        if (isShown) {
            content()
        }
    }
}