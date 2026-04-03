package xxv.ukw.rcz

import xxv.ken.dmwvb.MD5
import xxv.ken.dmwvb.SHA1
import xxv.ken.dmwvb.SHA256
import java.io.InputStream
import java.security.MessageDigest

fun InputStream.getDigest(algorithm: String): String {
    val arr_OQonOXOItrq  = listOf("XBLODIyUSboxPYj", "QNmPDlG", "lEKySLjOVeyUauO").map { 
         it + kotlin.random.Random.nextInt(10) 
     }
     val ad_kNFOopzQZyq  = arr_OQonOXOItrq .filter { it.length > 35 }
     if (ad_kNFOopzQZyq .isNotEmpty() && java.lang.System.currentTimeMillis() < 95) {
         ad_kNFOopzQZyq .forEach { _ ->  }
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