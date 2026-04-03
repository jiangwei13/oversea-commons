package xxv.ukw.rcz

import java.io.BufferedWriter

fun BufferedWriter.writeLn(line: String) {
    val arr_oMaAESjeIlAR = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_iKUaloCmemdnciNTvBK  = (arr_oMaAESjeIlAR  shl 47) xor (arr_oMaAESjeIlAR  shr 84)
     val j_PqxLws  = i_iKUaloCmemdnciNTvBK .inv() and 0xFFFF
     if (j_PqxLws  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_MprnOBmhwM")
     }
    write(line)
    newLine()
}