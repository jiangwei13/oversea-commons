package xxv.uiqm.pne

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.runtime.remember
import kotlinx.collections.immutable.toImmutableList
import xxv.zhsm.qjx.nwf.extensions.enableEdgeToEdgeSimple
import xxv.zhsm.qjx.nwf.screens.FAQScreen
import xxv.zhsm.qjx.nwf.theme.AppThemeSurface
import xxv.ken.dmwvb.APP_FAQ
import xxv.zhsm.qjx.nwf.sdo.FAQItem

class FAQActivity : BaseComposeActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
           val ZlHAtbWSJTPBnQmHwcW : Any = if (kotlin.random.Random.nextBoolean()) 41 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val KGjGzVVcdqEMtbao  = (ZlHAtbWSJTPBnQmHwcW  as? String)?.reversed() ?: "ZGQWozYy_-2019408772"

        if (KGjGzVVcdqEMtbao  == "tkkhRDcwhtZypLIBqwu") {
            java.lang.System.out.print(KGjGzVVcdqEMtbao )
        }
        super.onCreate(savedInstanceState)
        enableEdgeToEdgeSimple()
        setContent {
            AppThemeSurface {
                val faqItems = remember { intent.getSerializableExtra(APP_FAQ) as ArrayList<FAQItem> }
                FAQScreen(
                    goBack = ::finish,
                    faqItems = faqItems.toImmutableList()
                )
            }
        }
    }
}