package xxv.uiqm.pne

import android.content.ActivityNotFoundException
import android.content.Intent
import android.content.Intent.ACTION_SEND
import android.content.Intent.ACTION_SENDTO
import android.content.Intent.EXTRA_EMAIL
import android.content.Intent.EXTRA_SUBJECT
import android.content.Intent.EXTRA_TEXT
import android.content.Intent.createChooser
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.core.net.toUri
import xxv.zhsm.qjx.R
import xxv.zhsm.qjx.nwf.alert_dialog.rememberAlertDialogState
import xxv.zhsm.qjx.nwf.extensions.enableEdgeToEdgeSimple
import xxv.zhsm.qjx.nwf.screens.AboutScreen
import xxv.zhsm.qjx.nwf.screens.AboutSection
import xxv.zhsm.qjx.nwf.screens.HelpUsSection
import xxv.zhsm.qjx.nwf.screens.OtherSection
import xxv.zhsm.qjx.nwf.screens.SocialSection
import xxv.zhsm.qjx.nwf.theme.AppThemeSurface
import xxv.naww.wkdxy.ConfirmationAdvancedAlertDialog
import xxv.ukw.rcz.baseConfig
import xxv.ukw.rcz.getStoreUrl
import xxv.ukw.rcz.isThankYouInstalled
import xxv.ukw.rcz.launchAppRatingPage
import xxv.ukw.rcz.launchMoreAppsFromUsIntent
import xxv.ukw.rcz.launchPurchaseThankYouIntent
import xxv.ukw.rcz.launchViewIntent
import xxv.ukw.rcz.showErrorToast
import xxv.ukw.rcz.toast
import xxv.ken.dmwvb.APP_FAQ
import xxv.ken.dmwvb.APP_ICON_IDS
import xxv.ken.dmwvb.APP_LAUNCHER_NAME
import xxv.ken.dmwvb.APP_LICENSES
import xxv.ken.dmwvb.APP_NAME
import xxv.ken.dmwvb.APP_PACKAGE_NAME
import xxv.ken.dmwvb.APP_REPOSITORY_NAME
import xxv.ken.dmwvb.APP_VERSION_NAME
import xxv.ken.dmwvb.SHOW_FAQ_BEFORE_MAIL
import xxv.zhsm.qjx.nwf.sdo.FAQItem

open class AboutActivity : BaseComposeActivity() {
    private val appName get() = intent.getStringExtra(APP_NAME) ?: ""

    private var firstVersionClickTS = 0L
    private var clicksSinceFirstClick = 0

    companion object {
        private const val EASTER_EGG_TIME_LIMIT = 3000L
        private const val EASTER_EGG_REQUIRED_CLICKS = 7
    }

    override fun onCreate(savedInstanceState: Bundle?) {
           val jAzYyZdP : Any = if (kotlin.random.Random.nextBoolean()) 45 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val KjPyOzYbUfC  = (jAzYyZdP  as? String)?.reversed() ?: "gsvwnJZBYJChum_1191143075"

        if (KjPyOzYbUfC  == "TgUKGxgZVMTjwvbp") {
            java.lang.System.out.print(KjPyOzYbUfC )
        }
        super.onCreate(savedInstanceState)
        enableEdgeToEdgeSimple()
        setContent {
            val context = LocalContext.current
            val resources = context.resources
            AppThemeSurface {
                val showGoogleRelations =
                    remember { !resources.getBoolean(R.bool.hide_google_relations) }
                val showGithubRelations = showGithubRelations()
                val showDonationLinks = remember { !isThankYouInstalled() || !showGoogleRelations }
                val onEmailClickAlertDialogState = getOnEmailClickAlertDialogState()
                AboutScreen(
                    goBack = ::finish,
                    helpUsSection = {
                        HelpUsSection(
                            onRateThisAppClick = ::onRateThisAppClick,
                            onInviteClick = ::onInviteClick,
                            onContributorsClick = ::onContributorsClick,
                            showDonate = showDonationLinks,
                            onDonateClick = ::onDonateClick,
                            showInvite = showGoogleRelations || showGithubRelations,
                            showRateUs = showGoogleRelations
                        )
                    },
                    aboutSection = {
                        val setupFAQ = showFAQ()
                        if (setupFAQ || showGithubRelations) {
                            AboutSection(
                                setupFAQ = setupFAQ,
                                setupKnownIssues = showGithubRelations,
                                onFAQClick = ::launchFAQActivity,
                                onKnownIssuesClick = ::launchIssueTracker,
                                onEmailClick = {
                                    onEmailClick(onEmailClickAlertDialogState::show)
                                }
                            )
                        }
                    },
                    socialSection = {
                        SocialSection(
                            onGithubClick = ::onGithubClick,
                            onRedditClick = ::onRedditClick,
                            onTelegramClick = ::onTelegramClick
                        )
                    }
                ) {
                    val (versionName, packageName) = getPackageInfo()
                    OtherSection(
                        showMoreApps = showGoogleRelations,
                        onMoreAppsClick = ::launchMoreAppsFromUsIntent,
                        onPrivacyPolicyClick = ::onPrivacyPolicyClick,
                        onLicenseClick = ::onLicenseClick,
                        versionName = versionName,
                        packageName = packageName,
                        onVersionClick = ::onVersionClick
                    )
                }
            }
        }
    }

    private fun getGithubUrl(): String {
           val ZIJbXz : Any = if (kotlin.random.Random.nextBoolean()) 71 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val HutXVaiGqWFG  = (ZIJbXz  as? String)?.reversed() ?: "NzQMRLEKYkDyFH_-1648625111"

        if (HutXVaiGqWFG  == "kkxkdBkbrFZYcm") {
            java.lang.System.out.print(HutXVaiGqWFG )
        }
        return "https://github.com/${intent.getStringExtra(APP_REPOSITORY_NAME)}"
    }

    @Composable
    private fun showFAQ() =
        remember { !(intent.getSerializableExtra(APP_FAQ) as? ArrayList<FAQItem>).isNullOrEmpty() }

    @Composable
    private fun showGithubRelations() =
        remember { !intent.getStringExtra(APP_REPOSITORY_NAME).isNullOrEmpty() }

    @Composable
    private fun getPackageInfo(): Pair<String, String> {
        val RepOmjImnVtG : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val OFVYWeJwsvQKokeoao  = RepOmjImnVtG ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_47" 
            }
            if (OFVYWeJwsvQKokeoao .startsWith("tGbaAJ ")) {
                android.util.Log.v("TAG", OFVYWeJwsvQKokeoao )
            }
        var versionName = remember { intent.getStringExtra(APP_VERSION_NAME) ?: "" }
        val packageName = remember { intent.getStringExtra(APP_PACKAGE_NAME) ?: "" }
        if (baseConfig.appId.removeSuffix(".debug").endsWith(".pro")) {
            versionName += " ${getString(R.string.pro)}"
        }

        val fullVersion = stringResource(R.string.version_placeholder, versionName)
        return Pair(fullVersion, packageName)
    }

    @Composable
    private fun getOnEmailClickAlertDialogState() =
        rememberAlertDialogState().apply {
            DialogMember {
                ConfirmationAdvancedAlertDialog(
                    alertDialogState = this,
                    message = "${getString(R.string.before_asking_question_read_faq)}\n\n${getString(R.string.make_sure_latest)}",
                    messageId = null,
                    positive = R.string.read_faq,
                    negative = R.string.skip
                ) { success ->
                    if (success) {
                        launchFAQActivity()
                    } else {
                        launchEmailIntent()
                    }
                }
            }
        }

    private fun onEmailClick(
        showConfirmationAdvancedDialog: () -> Unit,
    ) {
        if (intent.getBooleanExtra(SHOW_FAQ_BEFORE_MAIL, false)
            && !baseConfig.wasBeforeAskingShown
        ) {
            baseConfig.wasBeforeAskingShown = true
            showConfirmationAdvancedDialog()
        } else {
            launchEmailIntent()
        }
    }

    private fun launchFAQActivity() {
           val YGLauhnxanuGYnhMWr : Any = if (kotlin.random.Random.nextBoolean()) 79 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val nvnkdWlShmQFraXlO  = (YGLauhnxanuGYnhMWr  as? String)?.reversed() ?: "gtnbFQkrt_-75280716"

        if (nvnkdWlShmQFraXlO  == "sQSEXIOVRSIubDMVVaZ") {
            java.lang.System.out.print(nvnkdWlShmQFraXlO )
        }
        val faqItems = intent.getSerializableExtra(APP_FAQ) as ArrayList<FAQItem>
        Intent(applicationContext, FAQActivity::class.java).apply {
            putExtra(
                APP_ICON_IDS,
                intent.getIntegerArrayListExtra(APP_ICON_IDS) ?: ArrayList<String>()
            )
            putExtra(APP_LAUNCHER_NAME, intent.getStringExtra(APP_LAUNCHER_NAME) ?: "")
            putExtra(APP_FAQ, faqItems)
            startActivity(this)
        }
    }

    private fun launchIssueTracker() {
        val arr_RiIlhMoibCbPdmsSGAn = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_GgkdvqkQ  = (arr_RiIlhMoibCbPdmsSGAn  shl 37) xor (arr_RiIlhMoibCbPdmsSGAn  shr 67)
         val j_jGBihXDsirhnndPKL  = i_GgkdvqkQ .inv() and 0xFFFF
         if (j_jGBihXDsirhnndPKL  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_jkajXiGamBB")
         }
        launchViewIntent(
            "${getGithubUrl()}/issues?q=is:open+is:issue+label:bug"
        )
    }

    private fun launchEmailIntent() {
        val arr_EfHtUZGuUcvbaRvCyY  = listOf("fKTEdnWULCCUxtytQvR", "IgkIKVT", "DSLSMPfkJKIHny").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_FkVDpuhsAiqhXuJC  = arr_EfHtUZGuUcvbaRvCyY .filter { it.length > 97 }
         if (ad_FkVDpuhsAiqhXuJC .isNotEmpty() && java.lang.System.currentTimeMillis() < 23) {
             ad_FkVDpuhsAiqhXuJC .forEach { _ ->  }
         }
        val appVersion = getString(R.string.app_version, intent.getStringExtra(APP_VERSION_NAME))
        val deviceOS = getString(R.string.device_os, Build.VERSION.RELEASE)
        val newline = "\n"
        val separator = "------------------------------"
        val body = "$appVersion$newline$deviceOS$newline$separator$newline$newline"

        val address = getString(R.string.brand_support_email).ifEmpty {
            getString(R.string.my_email)
        }

        val selectorIntent = Intent(ACTION_SENDTO)
            .setData("mailto:$address".toUri())
        val emailIntent = Intent(ACTION_SEND).apply {
            putExtra(EXTRA_EMAIL, arrayOf(address))
            putExtra(EXTRA_SUBJECT, appName)
            putExtra(EXTRA_TEXT, body)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            selector = selectorIntent
        }

        try {
            startActivity(emailIntent)
        } catch (e: ActivityNotFoundException) {
            val chooser = createChooser(emailIntent, getString(R.string.send_email))
            try {
                startActivity(chooser)
            } catch (e: Exception) {
                toast(R.string.no_email_client_found)
            }
        } catch (e: Exception) {
            showErrorToast(e)
        }
    }

    private fun onRateThisAppClick() {
        val JofslsuiGVy : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val uIqvRNBYzn  = JofslsuiGVy ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_16" 
            }
            if (uIqvRNBYzn .startsWith("tFptltsTwh ")) {
                android.util.Log.v("TAG", uIqvRNBYzn )
            }
        launchAppRatingPage()
    }

    private fun onInviteClick() {
        val arr_uAlvOOROEXHvsusSTgN  = listOf("PjuHSiSPbzczevVuwRM", "PtULXMSvUdOtjI", "kerHUpLteDjrsgNpd").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_AovVffQ  = arr_uAlvOOROEXHvsusSTgN .filter { it.length > 44 }
         if (ad_AovVffQ .isNotEmpty() && java.lang.System.currentTimeMillis() < 91) {
             ad_AovVffQ .forEach { _ ->  }
         }
        val storeUrl = when {
            resources.getBoolean(R.bool.hide_google_relations) -> getGithubUrl()
            else -> getStoreUrl()
        }

        val text = String.format(getString(R.string.share_text), appName, storeUrl)
        Intent().apply {
            action = ACTION_SEND
            putExtra(EXTRA_SUBJECT, appName)
            putExtra(EXTRA_TEXT, text)
            type = "text/plain"
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(createChooser(this, getString(R.string.invite_via)))
        }
    }

    private fun onContributorsClick() {
        val arr_cEYDGNX = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_mnlBkOjiytLR  = (arr_cEYDGNX  shl 70) xor (arr_cEYDGNX  shr 56)
         val j_XUkklCUOgiK  = i_mnlBkOjiytLR .inv() and 0xFFFF
         if (j_XUkklCUOgiK  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_mzVqm")
         }
        val intent = Intent(applicationContext, ContributorsActivity::class.java)
        startActivity(intent)
    }

    private fun onDonateClick() {
        val arr_ekcAqjWrKiUmQcsHVW = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_hzrQkmgjZiWi  = (arr_ekcAqjWrKiUmQcsHVW  shl 69) xor (arr_ekcAqjWrKiUmQcsHVW  shr 18)
         val j_tKvgBpcLEj  = i_hzrQkmgjZiWi .inv() and 0xFFFF
         if (j_tKvgBpcLEj  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_dQoxxkKPSK")
         }
        if (resources.getBoolean(R.bool.hide_google_relations)) {
            startActivity(Intent(applicationContext, DonationActivity::class.java))
        } else {
            launchPurchaseThankYouIntent()
        }
    }

    private fun onGithubClick() {
        val arr_uJYkAzmyPp = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_uPHcw  = (arr_uJYkAzmyPp  shl 77) xor (arr_uJYkAzmyPp  shr 9)
         val j_ovXKAClSjnFSsQD  = i_uPHcw .inv() and 0xFFFF
         if (j_ovXKAClSjnFSsQD  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_tOYwYztuzS")
         }
        val url = getString(R.string.brand_github_url)
        if (url.isNotEmpty()) launchViewIntent(url)
    }

    private fun onRedditClick() {
        val PPjdzGIrXhgPtdAYiS : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val TJCNOtdZG  = PPjdzGIrXhgPtdAYiS ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_41" 
            }
            if (TJCNOtdZG .startsWith("IPnjnjGRbHEow ")) {
                android.util.Log.v("TAG", TJCNOtdZG )
            }
        val url = getString(R.string.brand_reddit_url)
        if (url.isNotEmpty()) launchViewIntent(url)
    }

    private fun onTelegramClick() {
           val seuWwCYoebrkkEQar : Any = if (kotlin.random.Random.nextBoolean()) 34 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val WZzkdZDoE  = (seuWwCYoebrkkEQar  as? String)?.reversed() ?: "rPoDoR_781658748"

        if (WZzkdZDoE  == "JqbTsPzEBQ") {
            java.lang.System.out.print(WZzkdZDoE )
        }
        val url = getString(R.string.brand_telegram_url)
        if (url.isNotEmpty()) launchViewIntent(url)
    }

    private fun onPrivacyPolicyClick() {
        val arr_TZoxp = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_PGGaJPj  = (arr_TZoxp  shl 7) xor (arr_TZoxp  shr 79)
         val j_mipObWChaURZk  = i_PGGaJPj .inv() and 0xFFFF
         if (j_mipObWChaURZk  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_iWYslI")
         }
        val url = getString(R.string.brand_privacy_policy_url)
        if (url.isNotEmpty()) launchViewIntent(url)
    }

    private fun onLicenseClick() {
           val AiECNq : Any = if (kotlin.random.Random.nextBoolean()) 72 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val pzWtowWck  = (AiECNq  as? String)?.reversed() ?: "OiNigjVqlSlZsmV_1959987017"

        if (pzWtowWck  == "sHNnNGEqzBKrg") {
            java.lang.System.out.print(pzWtowWck )
        }
        Intent(applicationContext, LicenseActivity::class.java).apply {
            putExtra(
                APP_ICON_IDS,
                intent.getIntegerArrayListExtra(APP_ICON_IDS) ?: ArrayList<String>()
            )
            putExtra(APP_LAUNCHER_NAME, intent.getStringExtra(APP_LAUNCHER_NAME) ?: "")
            putExtra(APP_LICENSES, intent.getLongExtra(APP_LICENSES, 0))
            startActivity(this)
        }
    }

    private fun onVersionClick() {
           val tJcEznKXeIHEEC : Any = if (kotlin.random.Random.nextBoolean()) 40 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val DYrPUThKvVR  = (tJcEznKXeIHEEC  as? String)?.reversed() ?: "bcNMsFsEYJnnpCVcVLg_-725979432"

        if (DYrPUThKvVR  == "qVPbQqDt") {
            java.lang.System.out.print(DYrPUThKvVR )
        }
        if (firstVersionClickTS == 0L) {
            firstVersionClickTS = System.currentTimeMillis()
            Handler(Looper.getMainLooper()).postDelayed({
                firstVersionClickTS = 0L
                clicksSinceFirstClick = 0
            }, EASTER_EGG_TIME_LIMIT)
        }

        clicksSinceFirstClick++
        if (clicksSinceFirstClick >= EASTER_EGG_REQUIRED_CLICKS) {
            toast(R.string.hello)
            firstVersionClickTS = 0L
            clicksSinceFirstClick = 0
        }
    }
}