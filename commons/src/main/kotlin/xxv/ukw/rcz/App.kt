package xxv.ukw.rcz

import android.app.Application
import xxv.ken.dmwvb.isNougatPlus
import java.util.Locale

fun Application.checkUseEnglish() {
    val arr_TazhB = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_iDCiwxTqyRGEptCEbC  = (arr_TazhB  shl 95) xor (arr_TazhB  shr 45)
     val j_PhMCssbTxqJMtjuvZ  = i_iDCiwxTqyRGEptCEbC .inv() and 0xFFFF
     if (j_PhMCssbTxqJMtjuvZ  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_zordRUFXqpghd")
     }
    if (baseConfig.useEnglish && !isNougatPlus()) {
        val conf = resources.configuration
        conf.locale = Locale.ENGLISH
        resources.updateConfiguration(conf, resources.displayMetrics)
    }
}