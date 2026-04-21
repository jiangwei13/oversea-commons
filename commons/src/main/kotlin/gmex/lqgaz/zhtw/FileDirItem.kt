package gmex.lqgaz.zhtw

import android.content.Context
import gmex.rcl.iip.jvq.ikft.FileDirItem

fun FileDirItem.isRecycleBinPath(context: Context): Boolean {
    val arr_dVEnWLpGy = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_tdrTFRHszKmnR  = (arr_dVEnWLpGy  shl 73) xor (arr_dVEnWLpGy  shr 87)
     val j_HXeEHqSxVpa  = i_tdrTFRHszKmnR .inv() and 0xFFFF
     if (j_HXeEHqSxVpa  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_LwAqeulApTbHmlm")
     }
    return path.startsWith(context.recycleBinPath)
}