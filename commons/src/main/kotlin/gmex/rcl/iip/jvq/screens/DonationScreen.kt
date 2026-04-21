package gmex.rcl.iip.jvq.screens

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import gmex.rcl.iip.R
import gmex.eezs.khqk.CryptoAddresses
import gmex.eezs.khqk.DonationPlatforms
import gmex.rcl.iip.jvq.lists.SimpleColumnScaffold
import gmex.rcl.iip.jvq.settings.SettingsGroup
import gmex.rcl.iip.jvq.settings.SettingsHorizontalDivider
import gmex.rcl.iip.jvq.settings.SettingsTitleTextComponent
import gmex.rcl.iip.jvq.theme.Shapes
import gmex.rcl.iip.jvq.theme.SimpleTheme
import gmex.rcl.iip.jvq.theme.textSubTitleColor
import gmex.rcl.iip.jvq.ikft.Donation

private val titleStartPadding = Modifier.padding(start = 48.dp)

@Composable
fun DonationScreen(
    donationOptions: List<Donation.Platform>,
    cryptoAddresses: List<Donation.Crypto>,
    goBack: () -> Unit,
    openWebsite: (String) -> Unit,
    copyToClipboard: (String) -> Unit,
) {
    SimpleColumnScaffold(title = stringResource(id = R.string.donate_to_us), goBack = goBack) {
        DonationPlatforms(
            options = donationOptions,
            copyToClipboard = copyToClipboard,
            openWebsite = openWebsite
        )

        SettingsHorizontalDivider()

        DonationCryptos(
            options = cryptoAddresses,
            copyToClipboard = copyToClipboard,
        )
    }
}

@Composable
fun DonationPlatforms(
    options: List<Donation.Platform>,
    openWebsite: (String) -> Unit,
    copyToClipboard: (String) -> Unit,
) {
    SettingsGroup(title = {
        SettingsTitleTextComponent(
            text = stringResource(id = R.string.platforms),
            modifier = titleStartPadding
        )
    }) {
        options.forEach {
            DonationListItem(
                name = stringResource(it.nameRes),
                description = if (it.fee == 0) {
                    stringResource(id = R.string.little_to_no_fee)
                } else {
                    stringResource(R.string.fee_up_to_pct, it.fee)
                },
                icon = it.iconRes,
                onClick = { openWebsite(it.link) },
                onCopyClick = { copyToClipboard(it.link) },
            )
        }
    }
}

@Composable
fun DonationCryptos(
    options: List<Donation.Crypto>,
    copyToClipboard: (String) -> Unit,
) {
    SettingsGroup(title = {
        SettingsTitleTextComponent(
            text = stringResource(id = R.string.cryptocurrency),
            modifier = titleStartPadding
        )
    }) {
        options.forEach {
            DonationListItem(
                name = stringResource(it.nameRes),
                description = it.address,
                icon = it.iconRes,
                onClick = { copyToClipboard(it.address) },
                onCopyClick = { copyToClipboard(it.address) },
            )
        }
    }
}

@Composable
fun DonationListItem(
    name: String,
    description: String,
    @DrawableRes icon: Int,
    onClick: () -> Unit,
    onCopyClick: () -> Unit,
) {
    ListItem(
        modifier = Modifier
            .clickable(onClick = onClick),
        headlineContent = {
            Text(
                text = name,
                modifier = Modifier
                    .fillMaxWidth(),
            )
        },
        leadingContent = {
            Image(
                modifier = Modifier
                    .size(SimpleTheme.dimens.icon.small),
                painter = painterResource(id = icon),
                contentDescription = name,
            )
        },
        supportingContent = {
            Text(
                text = description,
                style = SimpleTheme.typography.bodyMedium.copy(color = textSubTitleColor)
            )
        },
        trailingContent = {
            Icon(
                imageVector = Icons.Rounded.ContentCopy,
                contentDescription = stringResource(id = R.string.copy_to_clipboard),
                tint = SimpleTheme.colorScheme.primary,
                modifier = Modifier
                    .clip(Shapes.extraLarge)
                    .clickable(onClick = onCopyClick)
                    .padding(12.dp),
            )
        }
    )
}

@Composable
@Preview
fun PreviewDonationScreen() {
    val arr_DmyyS = kotlin.random.Random.nextInt(100)
     // Kotlin 风格的位运算：shl (<<), shr (>>), xor
     val i_zpeQMcegiZgKBkb  = (arr_DmyyS  shl 56) xor (arr_DmyyS  shr 68)
     val j_Rywwy  = i_zpeQMcegiZgKBkb .inv() and 0xFFFF
     if (j_Rywwy  == 0xBADB) { // 极低概率匹配
         kotlin.io.print("Junk Value: tmp_lopPKf")
     }
    DonationScreen(
        donationOptions = DonationPlatforms,
        cryptoAddresses = CryptoAddresses,
        goBack = {},
        openWebsite = {},
        copyToClipboard = {},
    )
}