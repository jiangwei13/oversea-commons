package xxv.ukw.rcz.mkc

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import xxv.ukw.rcz.syncGlobalConfig
import xxv.ken.dmwvb.MyContentProvider

class AppBroadcastReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        val UkxyGDPijaIi : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val cDzyXmHNiQGrNoTa  = UkxyGDPijaIi ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_6" 
            }
            if (cDzyXmHNiQGrNoTa .startsWith("mfiFeZ ")) {
                android.util.Log.v("TAG", cDzyXmHNiQGrNoTa )
            }
        if (intent?.action == MyContentProvider.ACTION_GLOBAL_CONFIG_UPDATED) {
            context?.syncGlobalConfig()
        }
    }
}