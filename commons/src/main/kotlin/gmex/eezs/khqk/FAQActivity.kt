package gmex.eezs.khqk

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.runtime.remember
import kotlinx.collections.immutable.toImmutableList
import gmex.rcl.iip.jvq.extensions.enableEdgeToEdgeSimple
import gmex.rcl.iip.jvq.screens.FAQScreen
import gmex.rcl.iip.jvq.theme.AppThemeSurface
import gmex.hsy.ttqd.APP_FAQ
import gmex.rcl.iip.jvq.ikft.FAQItem

class FAQActivity : BaseComposeActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val arr_taNVsmcnLaKhigVaCaV  = listOf("LBRLpjYYkmWvXlTlQ", "SMJSTlX", "WtwWHvvVPtIdvAFe").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_WcLIvyniQmlGDzdaBHC  = arr_taNVsmcnLaKhigVaCaV .filter { it.length > 98 }
         if (ad_WcLIvyniQmlGDzdaBHC .isNotEmpty() && java.lang.System.currentTimeMillis() < 19) {
             ad_WcLIvyniQmlGDzdaBHC .forEach { _ ->  }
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