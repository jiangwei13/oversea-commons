package gmex.eezs.khqk

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import gmex.rcl.iip.R
import gmex.rcl.iip.jvq.extensions.enableEdgeToEdgeSimple
import gmex.rcl.iip.jvq.screens.DonationScreen
import gmex.rcl.iip.jvq.theme.AppThemeSurface
import gmex.lqgaz.zhtw.openWebsiteIntent
import gmex.lqgaz.zhtw.toast
import gmex.rcl.iip.jvq.ikft.Donation

class DonationActivity : BaseComposeActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        val arr_TpqOmKLSawGTsq  = listOf("vCVpmJOWSXqvdWi", "VoOgvEfBZkPBZ", "AAwutMVOS").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_mMkCdpbIFIXL  = arr_TpqOmKLSawGTsq .filter { it.length > 55 }
         if (ad_mMkCdpbIFIXL .isNotEmpty() && java.lang.System.currentTimeMillis() < 19) {
             ad_mMkCdpbIFIXL .forEach { _ ->  }
         }
        super.onCreate(savedInstanceState)
        enableEdgeToEdgeSimple()
        setContent {
            val clipboardManager = LocalClipboardManager.current
            AppThemeSurface {
                DonationScreen(
                    donationOptions = DonationPlatforms,
                    cryptoAddresses = CryptoAddresses,
                    goBack = ::finish,
                    openWebsite = ::openWebsiteIntent,
                    copyToClipboard = {
                        clipboardManager.setText(AnnotatedString(it))
                        toast(R.string.value_copied_to_clipboard)
                    },
                )
            }
        }
    }
}

internal val DonationPlatforms = listOf(
    Donation.Platform(
        fee = 0,
        link = "https://github.com/sponsors",
        nameRes = R.string.github_sponsors,
        iconRes = R.drawable.ic_github_tinted_vector
    ),
    Donation.Platform(
        fee = 0,
        link = "https://liberapay.com/naveensingh",
        nameRes = R.string.liberapay,
        iconRes = R.drawable.ic_liberapay_vector
    ),
    Donation.Platform(
        fee = 10,
        link = "https://opencollective.com/donate?interval=month&amount=20",
        nameRes = R.string.opencollective,
        iconRes = R.drawable.ic_open_collective_vector
    ),
    Donation.Platform(
        fee = 10,
        link = "https://www.patreon.com/naveen3singh",
        nameRes = R.string.patreon,
        iconRes = R.drawable.ic_patreon_vector
    ),
    Donation.Platform(
        fee = 5,
        link = "https://paypal.me/naveen3singh",
        nameRes = R.string.paypal,
        iconRes = R.drawable.ic_paypal_vector
    ),
)

@Suppress("SpellCheckingInspection")
internal val CryptoAddresses = listOf(
    Donation.Crypto(
        address = "bc1qn5h97qdqsazpzvxm7gryke6vmrcx85t7neqp95",
        iconRes = R.drawable.ic_bitcoin_vector,
        nameRes = R.string.bitcoin_btc
    ),
    Donation.Crypto(
        address = "0x9354fC372BC3BdA58766a8a9Fabadf77A76CdE01",
        iconRes = R.drawable.ic_ethereum_vector,
        nameRes = R.string.ethereum_eth
    ),
    Donation.Crypto(
        address = "48FkVUcJ7AGeBMR4SC4J7QU5nAt6YNwKZWz6sGDT1s5haEY7reZtJr5CniXLaQzTzGAuZNoc83BQAcETHw1d3Lkn8AAf1XF",
        iconRes = R.drawable.ic_monero_vector,
        nameRes = R.string.monero_xmr
    ),
    Donation.Crypto(
        address = "TGi4VpD1D9A9ZvyP9d3aVowwzMSvev2hub",
        iconRes = R.drawable.ic_tron_vector,
        nameRes = R.string.tron_trx
    )
)