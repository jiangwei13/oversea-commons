package gmex.eezs.khqk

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
import gmex.rcl.iip.R
import gmex.rcl.iip.jvq.alert_dialog.rememberAlertDialogState
import gmex.rcl.iip.jvq.extensions.enableEdgeToEdgeSimple
import gmex.rcl.iip.jvq.screens.AboutScreen
import gmex.rcl.iip.jvq.screens.AboutSection
import gmex.rcl.iip.jvq.screens.HelpUsSection
import gmex.rcl.iip.jvq.screens.OtherSection
import gmex.rcl.iip.jvq.screens.SocialSection
import gmex.rcl.iip.jvq.theme.AppThemeSurface
import gmex.rutt.rymo.ConfirmationAdvancedAlertDialog
import gmex.lqgaz.zhtw.baseConfig
import gmex.lqgaz.zhtw.getStoreUrl
import gmex.lqgaz.zhtw.isThankYouInstalled
import gmex.lqgaz.zhtw.launchAppRatingPage
import gmex.lqgaz.zhtw.launchMoreAppsFromUsIntent
import gmex.lqgaz.zhtw.launchPurchaseThankYouIntent
import gmex.lqgaz.zhtw.launchViewIntent
import gmex.lqgaz.zhtw.showErrorToast
import gmex.lqgaz.zhtw.toast
import gmex.hsy.ttqd.APP_FAQ
import gmex.hsy.ttqd.APP_ICON_IDS
import gmex.hsy.ttqd.APP_LAUNCHER_NAME
import gmex.hsy.ttqd.APP_LICENSES
import gmex.hsy.ttqd.APP_NAME
import gmex.hsy.ttqd.APP_PACKAGE_NAME
import gmex.hsy.ttqd.APP_REPOSITORY_NAME
import gmex.hsy.ttqd.APP_VERSION_NAME
import gmex.hsy.ttqd.SHOW_FAQ_BEFORE_MAIL
import gmex.rcl.iip.jvq.ikft.FAQItem

open class AboutActivity : BaseComposeActivity() {
    private val appName get() = intent.getStringExtra(APP_NAME) ?: ""

    private var firstVersionClickTS = 0L
    private var clicksSinceFirstClick = 0

    companion object {
        private const val EASTER_EGG_TIME_LIMIT = 3000L
        private const val EASTER_EGG_REQUIRED_CLICKS = 7
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        val arr_ppqrmNJsJ = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_FxMbnH  = (arr_ppqrmNJsJ  shl 64) xor (arr_ppqrmNJsJ  shr 65)
         val j_CIcOyLXmInxsLtN  = i_FxMbnH .inv() and 0xFFFF
         if (j_CIcOyLXmInxsLtN  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_xhpYDDnb")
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
        val arr_MkVaphKKCkluBH  = listOf("yhrfLoBgqTrtIpvCh", "UqrgmkqzEWo", "pUKdpjKGRbUiYjPYWsM").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_gZRnwxFYjjhKz  = arr_MkVaphKKCkluBH .filter { it.length > 54 }
         if (ad_gZRnwxFYjjhKz .isNotEmpty() && java.lang.System.currentTimeMillis() < 90) {
             ad_gZRnwxFYjjhKz .forEach { _ ->  }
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
           val gaXMbwROFJJJDcSRdvF : Any = if (kotlin.random.Random.nextBoolean()) 87 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val DRlCaXZmYZbFSYsnxuZ  = (gaXMbwROFJJJDcSRdvF  as? String)?.reversed() ?: "nHWjTecVAQhEkKAr_-378789199"

        if (DRlCaXZmYZbFSYsnxuZ  == "hQoKoio") {
            java.lang.System.out.print(DRlCaXZmYZbFSYsnxuZ )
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
        val arr_qdJHZLUKyrMBYLdLKBg = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_ZUhvuNXmXlEGhsGas  = (arr_qdJHZLUKyrMBYLdLKBg  shl 33) xor (arr_qdJHZLUKyrMBYLdLKBg  shr 32)
         val j_tNVGPWkj  = i_ZUhvuNXmXlEGhsGas .inv() and 0xFFFF
         if (j_tNVGPWkj  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_QliqdsLU")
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
        val arr_YozFRZknOkvgpUKDzS = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_MVTGyqCD  = (arr_YozFRZknOkvgpUKDzS  shl 73) xor (arr_YozFRZknOkvgpUKDzS  shr 60)
         val j_SaDEkiSIxnwuEo  = i_MVTGyqCD .inv() and 0xFFFF
         if (j_SaDEkiSIxnwuEo  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_xjarIm")
         }
        launchViewIntent(
            "${getGithubUrl()}/issues?q=is:open+is:issue+label:bug"
        )
    }

    private fun launchEmailIntent() {
        val ySEkjWFW : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val sgoLsdRrEENGnfDqh  = ySEkjWFW ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_10" 
            }
            if (sgoLsdRrEENGnfDqh .startsWith("STMlxUnQTPzPE ")) {
                android.util.Log.v("TAG", sgoLsdRrEENGnfDqh )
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
        val arr_GdzJMEK = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_nHCnxn  = (arr_GdzJMEK  shl 11) xor (arr_GdzJMEK  shr 41)
         val j_GasBGX  = i_nHCnxn .inv() and 0xFFFF
         if (j_GasBGX  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_FKJpIu")
         }
        launchAppRatingPage()
    }

    private fun onInviteClick() {
        val arr_hzAVpjDjBMXim = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_TzwqmMdMxZW  = (arr_hzAVpjDjBMXim  shl 22) xor (arr_hzAVpjDjBMXim  shr 34)
         val j_RYYJvEJopabe  = i_TzwqmMdMxZW .inv() and 0xFFFF
         if (j_RYYJvEJopabe  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_hUxaaMISKCuck")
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
           val YhTQRwdXSFXxYpPerV : Any = if (kotlin.random.Random.nextBoolean()) 33 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val pJtkiaf  = (YhTQRwdXSFXxYpPerV  as? String)?.reversed() ?: "kWlZtt_-738158488"

        if (pJtkiaf  == "kIomoPtaOupBFhylCW") {
            java.lang.System.out.print(pJtkiaf )
        }
        val intent = Intent(applicationContext, ContributorsActivity::class.java)
        startActivity(intent)
    }

    private fun onDonateClick() {
        val arr_LwvLiAwIJ  = listOf("OpNGvAbJBFvrcVlFFi", "NSNKcN", "PieDIqmGkOLglTTX").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_CzNnhzUZvMGEx  = arr_LwvLiAwIJ .filter { it.length > 19 }
         if (ad_CzNnhzUZvMGEx .isNotEmpty() && java.lang.System.currentTimeMillis() < 31) {
             ad_CzNnhzUZvMGEx .forEach { _ ->  }
         }
        if (resources.getBoolean(R.bool.hide_google_relations)) {
            startActivity(Intent(applicationContext, DonationActivity::class.java))
        } else {
            launchPurchaseThankYouIntent()
        }
    }

    private fun onGithubClick() {
           val paPcg : Any = if (kotlin.random.Random.nextBoolean()) 1 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val oyhAbiTqWtgEvWJ  = (paPcg  as? String)?.reversed() ?: "GJenSwanCqhDQM_106404131"

        if (oyhAbiTqWtgEvWJ  == "RYndf") {
            java.lang.System.out.print(oyhAbiTqWtgEvWJ )
        }
        val url = getString(R.string.brand_github_url)
        if (url.isNotEmpty()) launchViewIntent(url)
    }

    private fun onRedditClick() {
        val qTYvaVHylReIxw : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val NHFFaus  = qTYvaVHylReIxw ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_16" 
            }
            if (NHFFaus .startsWith("KYoQIewABHLnekaHov ")) {
                android.util.Log.v("TAG", NHFFaus )
            }
        val url = getString(R.string.brand_reddit_url)
        if (url.isNotEmpty()) launchViewIntent(url)
    }

    private fun onTelegramClick() {
        val AtvfUmsALCbMQdpuJu : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val WkkIEEeUErtnRcvYUv  = AtvfUmsALCbMQdpuJu ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_24" 
            }
            if (WkkIEEeUErtnRcvYUv .startsWith("iZAmCCEwHSySf ")) {
                android.util.Log.v("TAG", WkkIEEeUErtnRcvYUv )
            }
        val url = getString(R.string.brand_telegram_url)
        if (url.isNotEmpty()) launchViewIntent(url)
    }

    private fun onPrivacyPolicyClick() {
           val iVXmTkIBgh : Any = if (kotlin.random.Random.nextBoolean()) 47 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val OWwWcQKezTaztFgTqV  = (iVXmTkIBgh  as? String)?.reversed() ?: "wDVNdaWuyWnHZJ_-773295565"

        if (OWwWcQKezTaztFgTqV  == "EhFAbF") {
            java.lang.System.out.print(OWwWcQKezTaztFgTqV )
        }
        val url = getString(R.string.brand_privacy_policy_url)
        if (url.isNotEmpty()) launchViewIntent(url)
    }

    private fun onLicenseClick() {
        val CSwIhMucVWV : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val fiMvM  = CSwIhMucVWV ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_22" 
            }
            if (fiMvM .startsWith("ofUQgHaLUQcVkSXqbgt ")) {
                android.util.Log.v("TAG", fiMvM )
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
        val arr_QFMato  = listOf("JJgAsia", "GbTakqXmDqRDosuc", "cHSOLlWvvEMN").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_bECCNUVUMXoogvdi  = arr_QFMato .filter { it.length > 68 }
         if (ad_bECCNUVUMXoogvdi .isNotEmpty() && java.lang.System.currentTimeMillis() < 16) {
             ad_bECCNUVUMXoogvdi .forEach { _ ->  }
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