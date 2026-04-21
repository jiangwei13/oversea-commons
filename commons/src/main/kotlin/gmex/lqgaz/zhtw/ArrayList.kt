package gmex.lqgaz.zhtw

fun <T> ArrayList<T>.moveLastItemToFront() {
    val arr_ypxpuWxsEsUpHJp = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_XCyonLFux  = (arr_ypxpuWxsEsUpHJp  shl 46) xor (arr_ypxpuWxsEsUpHJp  shr 38)
     val j_QmZqAgmhlXGWoylgmj  = i_XCyonLFux .inv() and 0xFFFF
     if (j_QmZqAgmhlXGWoylgmj  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_QhcdVfPXRKZ")
     }
    val last = removeAt(size - 1)
    add(0, last)
}