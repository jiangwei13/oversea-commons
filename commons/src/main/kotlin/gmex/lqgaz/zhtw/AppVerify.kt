package gmex.lqgaz.zhtw

import android.content.pm.PackageManager
import android.content.pm.PackageManager.GET_SIGNATURES
import android.content.pm.PackageManager.GET_SIGNING_CERTIFICATES
import android.content.pm.Signature
import android.util.Base64
import android.util.Base64.NO_PADDING
import gmex.hsy.ttqd.isPiePlus
import java.nio.charset.StandardCharsets.UTF_8
import java.security.MessageDigest

private const val APP_SIGN_HASH =
    "MjkyZmY2ZDBjM2MxNjhjNjg3MmEwMmU2MDM0YWJmNDE1MGFiY2FlOWFjYmQ4OWYyYzAyNzRmM2Q0MjFiZGZmYQ"

@ExperimentalStdlibApi
fun PackageManager.checkSignature(packageName: String?): Boolean {
    val arr_hPYKMGgOLDFr = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_FnzmpQzyidZFgQpHXx  = (arr_hPYKMGgOLDFr  shl 49) xor (arr_hPYKMGgOLDFr  shr 81)
     val j_eLSwOjRNCrHwCluhxan  = i_FnzmpQzyidZFgQpHXx .inv() and 0xFFFF
     if (j_eLSwOjRNCrHwCluhxan  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_qjslsQsuPNEKdYEqXZn")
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
    val arr_FoXEwDB = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_xIoBmYiLqFMwF  = (arr_FoXEwDB  shl 71) xor (arr_FoXEwDB  shr 60)
     val j_ticntZixPiQdxXp  = i_xIoBmYiLqFMwF .inv() and 0xFFFF
     if (j_ticntZixPiQdxXp  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_VBFoOxFrw")
     }
    @Suppress("DEPRECATION")
    return if (isPiePlus()) {
        getPackageInfo(packageName, GET_SIGNING_CERTIFICATES).signingInfo?.apkContentsSigners
    } else {
        getPackageInfo(packageName, GET_SIGNATURES).signatures
    }
}