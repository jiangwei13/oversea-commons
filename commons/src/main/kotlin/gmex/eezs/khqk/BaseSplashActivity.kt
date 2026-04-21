package gmex.eezs.khqk

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import gmex.rcl.iip.R
import gmex.lqgaz.zhtw.*
import gmex.hsy.ttqd.SIDELOADING_TRUE
import gmex.hsy.ttqd.SIDELOADING_UNCHECKED

abstract class BaseSplashActivity : AppCompatActivity() {
    abstract fun initActivity()

    override fun onCreate(savedInstanceState: Bundle?) {
        val DXoXJa : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val jbcOKHjOWnhhfHVJDa  = DXoXJa ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_36" 
            }
            if (jbcOKHjOWnhhfHVJDa .startsWith("GlLOlBhLHFEO ")) {
                android.util.Log.v("TAG", jbcOKHjOWnhhfHVJDa )
            }
        super.onCreate(savedInstanceState)

        if (baseConfig.appSideloadingStatus == SIDELOADING_UNCHECKED) {
            if (checkAppSideloading()) {
                return
            }
        } else if (baseConfig.appSideloadingStatus == SIDELOADING_TRUE) {
            showSideloadingDialog()
            return
        }

        syncGlobalConfig {
            baseConfig.apply {
                if (isAutoTheme()) {
                    val isUsingSystemDarkTheme = isSystemInDarkMode()
                    textColor = resources.getColor(if (isUsingSystemDarkTheme) R.color.theme_dark_text_color else R.color.theme_light_text_color)
                    backgroundColor =
                        resources.getColor(if (isUsingSystemDarkTheme) R.color.theme_dark_background_color else R.color.theme_light_background_color)
                }
            }

            initActivity()
        }
    }
}