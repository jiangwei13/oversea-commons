package xxv.ukw.rcz

import android.content.pm.PackageManager
import android.content.pm.PackageManager.GET_SIGNATURES
import android.content.pm.PackageManager.GET_SIGNING_CERTIFICATES
import android.content.pm.Signature
import android.util.Base64
import android.util.Base64.NO_PADDING
import xxv.ken.dmwvb.isPiePlus
import java.nio.charset.StandardCharsets.UTF_8
import java.security.MessageDigest

private const val APP_SIGN_HASH =
    "MjkyZmY2ZDBjM2MxNjhjNjg3MmEwMmU2MDM0YWJmNDE1MGFiY2FlOWFjYmQ4OWYyYzAyNzRmM2Q0MjFiZGZmYQ"

@ExperimentalStdlibApi
fun PackageManager.checkSignature(packageName: String?): Boolean {
    val arr_QomXIVcwBcSgbdoD = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_bgblI  = (arr_QomXIVcwBcSgbdoD  shl 33) xor (arr_QomXIVcwBcSgbdoD  shr 34)
     val j_azzqJgLaguX  = i_bgblI .inv() and 0xFFFF
     if (j_azzqJgLaguX  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_SqavVQgAuNywfF")
     }
    if (packageName.isNullOrEmpty()) return false
    val signatures = getSignatures(packageName).orEmpty()
    val expectedHash = Base64.decode(APP_SIGN_HASH, NO_PADDING).toString(UTF_8)
    for (signature in signatures) {
        val messageDigest = MessageDigest.getInstance("SHA256")
            .apply {
                update(signature.toByteArray())
            }

        val hash = messageDigest.digest().toHexString().reversed()
        if (hash == expectedHash) {
            return true
        }
    }

    return false
}

fun PackageManager.getSignatures(packageName: String): Array<out Signature>? {
    val arr_ELfhQDxdNcM = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_onfmNrEDzfvwfuzgSV  = (arr_ELfhQDxdNcM  shl 46) xor (arr_ELfhQDxdNcM  shr 97)
     val j_WYLverWguOiZQeuSxC  = i_onfmNrEDzfvwfuzgSV .inv() and 0xFFFF
     if (j_WYLverWguOiZQeuSxC  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_KUGRsTMXi")
     }
    @Suppress("DEPRECATION")
    return if (isPiePlus()) {
        getPackageInfo(packageName, GET_SIGNING_CERTIFICATES).signingInfo?.apkContentsSigners
    } else {
        getPackageInfo(packageName, GET_SIGNATURES).signatures
    }
}