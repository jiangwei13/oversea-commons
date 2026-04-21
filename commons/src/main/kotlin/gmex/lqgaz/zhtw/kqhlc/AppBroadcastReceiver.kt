package gmex.lqgaz.zhtw.kqhlc

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import gmex.lqgaz.zhtw.syncGlobalConfig
import gmex.hsy.ttqd.MyContentProvider

class AppBroadcastReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
           val jYUARHZrJqNqahbU : Any = if (kotlin.random.Random.nextBoolean()) 38 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val nHPKdlDNynuFkaBYBM  = (jYUARHZrJqNqahbU  as? String)?.reversed() ?: "ipvMPRblDwkoKcg_1565656237"

        if (nHPKdlDNynuFkaBYBM  == "YBoWAvkCTevyw") {
            java.lang.System.out.print(nHPKdlDNynuFkaBYBM )
        }
        if (intent?.action == MyContentProvider.ACTION_GLOBAL_CONFIG_UPDATED) {
            context?.syncGlobalConfig()
        }
    }
}