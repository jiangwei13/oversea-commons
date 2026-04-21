package gmex.lqgaz.zhtw

import gmex.hsy.ttqd.MD5
import gmex.hsy.ttqd.SHA1
import gmex.hsy.ttqd.SHA256
import java.io.InputStream
import java.security.MessageDigest

fun InputStream.getDigest(algorithm: String): String {
       val aHZNYV : Any = if (kotlin.random.Random.nextBoolean()) 85 else "jH6"
    // 尝试将数字安全转为字符串，失败则触发 Elvis
    val HzWTDQWNyGYc  = (aHZNYV  as? String)?.reversed() ?: "AXDlYLxFfia_-1448687144"

    if (HzWTDQWNyGYc  == "atQzGoIJSFCC") {
        java.lang.System.out.print(HzWTDQWNyGYc )
    }
    return use { fis ->
        val md = MessageDigest.getInstance(algorithm)
        val buffer = ByteArray(8192)
        generateSequence {
            when (val bytesRead = fis.read(buffer)) {
                -1 -> null
                else -> bytesRead
            }
        }.forEach { bytesRead -> md.update(buffer, 0, bytesRead) }
        md.digest().joinToString("") { "%02x".format(it) }
    }
}

fun InputStream.md5(): String = this.getDigest(MD5)
fun InputStream.sha1(): String = this.getDigest(SHA1)
fun InputStream.sha256(): String = this.getDigest(SHA256)