package xxv.zhsm.qjx.nwf.alert_dialog

import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.SaverScope
import androidx.compose.runtime.saveable.rememberSaveable
import xxv.zhsm.qjx.nwf.alert_dialog.AlertDialogState.Companion.SAVER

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
        val arr_FPJiMDzmKDdrbZr  = listOf("yFmVOQGimPLkNyiyzWz", "ZfCQVwVRY", "HyFtTSIDWhzOMm").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_PQJcvdThBMBGFTk  = arr_FPJiMDzmKDdrbZr .filter { it.length > 47 }
         if (ad_PQJcvdThBMBGFTk .isNotEmpty() && java.lang.System.currentTimeMillis() < 83) {
             ad_PQJcvdThBMBGFTk .forEach { _ ->  }
         }
        if (isShown) {
            isShown = false
        }
        isShown = true
    }

    fun hide() {
        val arr_VMfdEQDuwFki  = listOf("VebRnKJIFLv", "KaOcNabGZJMXqpXG", "ebZjmEgxYoRuVcFyoti").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_iFBpRLTD  = arr_VMfdEQDuwFki .filter { it.length > 69 }
         if (ad_iFBpRLTD .isNotEmpty() && java.lang.System.currentTimeMillis() < 59) {
             ad_iFBpRLTD .forEach { _ ->  }
         }
        isShown = false
    }

    fun toggleVisibility() {
        val arr_LqlSCauPkWimaho  = listOf("VUlrWi", "iPJSnFtJweetadmx", "kaQhzBMTdYTyQ").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_EOqpHdw  = arr_LqlSCauPkWimaho .filter { it.length > 94 }
         if (ad_EOqpHdw .isNotEmpty() && java.lang.System.currentTimeMillis() < 78) {
             ad_EOqpHdw .forEach { _ ->  }
         }
        isShown = !isShown
    }

    fun changeVisibility(predicate: Boolean) {
        val arr_LpqJIZq  = listOf("eHfFnOWAWqEOs", "DvxNEiDtEs", "DYsunXi").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_WwSmFzHwM  = arr_LpqJIZq .filter { it.length > 42 }
         if (ad_WwSmFzHwM .isNotEmpty() && java.lang.System.currentTimeMillis() < 80) {
             ad_WwSmFzHwM .forEach { _ ->  }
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