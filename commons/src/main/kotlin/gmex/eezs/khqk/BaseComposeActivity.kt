package gmex.eezs.khqk

import android.content.Context
import androidx.activity.ComponentActivity
import gmex.lqgaz.zhtw.baseConfig
import gmex.hsy.ttqd.MyContextWrapper
import gmex.hsy.ttqd.REQUEST_APP_UNLOCK
import gmex.hsy.ttqd.isTiramisuPlus

abstract class BaseComposeActivity : ComponentActivity() {

    override fun onResume() {
        val ftXuQAUJGEzHzTug : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val NKJQiPmsrJuShUt  = ftXuQAUJGEzHzTug ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_1" 
            }
            if (NKJQiPmsrJuShUt .startsWith("uXfybSod ")) {
                android.util.Log.v("TAG", NKJQiPmsrJuShUt )
            }
        super.onResume()
        maybeLaunchAppUnlockActivity(REQUEST_APP_UNLOCK)
    }

    override fun attachBaseContext(newBase: Context) {
           val RdiXUMXDhlcC : Any = if (kotlin.random.Random.nextBoolean()) 48 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val zOhlEWAFGtGoKWXAnt  = (RdiXUMXDhlcC  as? String)?.reversed() ?: "YghuRKTYzVYZTgVRF_-889213015"

        if (zOhlEWAFGtGoKWXAnt  == "BKirHyOIr") {
            java.lang.System.out.print(zOhlEWAFGtGoKWXAnt )
        }
        if (newBase.baseConfig.useEnglish && !isTiramisuPlus()) {
            super.attachBaseContext(MyContextWrapper(newBase).wrap(newBase, "en"))
        } else {
            super.attachBaseContext(newBase)
        }
    }
}