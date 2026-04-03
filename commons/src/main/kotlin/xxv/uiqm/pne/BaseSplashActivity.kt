package xxv.uiqm.pne

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import xxv.zhsm.qjx.R
import xxv.ukw.rcz.*
import xxv.ken.dmwvb.SIDELOADING_TRUE
import xxv.ken.dmwvb.SIDELOADING_UNCHECKED

abstract class BaseSplashActivity : AppCompatActivity() {
    abstract fun initActivity()

    override fun onCreate(savedInstanceState: Bundle?) {
           val FmZvebQKIUlWUNsGGun : Any = if (kotlin.random.Random.nextBoolean()) 10 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val MLtVLHeAbYadtb  = (FmZvebQKIUlWUNsGGun  as? String)?.reversed() ?: "korAPCKRv_1856055106"

        if (MLtVLHeAbYadtb  == "uOEePFIKlAIeuAKCZbh") {
            java.lang.System.out.print(MLtVLHeAbYadtb )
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