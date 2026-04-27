package com.prestigemart.app.ui.composable.screen.settings

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.prestigemart.app.R
import com.prestigemart.app.ui.composable.shared.CardBase

@Composable
fun SettingsScreen(modifier: Modifier = Modifier) {
    SettingsContent(
        companyName = stringResource(R.string.company_name),
        appVersion = stringResource(R.string.app_version),
        website = stringResource(R.string.customer_support_link),
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
    )
}

@Composable
private fun SettingsContent(
    companyName: String,
    appVersion: String,
    website: String,
    modifier: Modifier = Modifier,
) {
    val uriHandler = LocalUriHandler.current

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(15.dp)
    ) {
        SettingsItem(
            iconResId = R.drawable.address_card_svgrepo_com,
            label = stringResource(R.string.settings_screen_company_label),
            content = companyName,
        )

        SettingsItem(
            iconResId = R.drawable.gear_alt_svgrepo_com,
            label = stringResource(R.string.settings_screen_version_label),
            content = appVersion,
        )

        SettingsItem(
            iconResId = R.drawable.browser_svgrepo_com,
            label = stringResource(R.string.settings_screen_customer_support_label),
            content = website,
            onClick = { uriHandler.openUri(website) }
        )

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = "© 2026 NCO Global. All rights reserved. \nDesigned for peak performance and athletic excellence.",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
        )
    }
}

@Composable
fun SettingsItem(
    modifier: Modifier = Modifier,
    @DrawableRes iconResId: Int? = null,
    iconDescription: String? = null,
    label: String? = null,
    content: String,
    onClick: (() -> Unit)? = null,
) {
    CardBase(
        modifier = modifier,
        onClick = onClick ?: {}
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(15.dp)
        ) {
            if (iconResId != null) {
                Icon(
                    painter = painterResource(id = iconResId),
                    contentDescription = iconDescription,
                    modifier = Modifier.size(24.dp),
                    tint = MaterialTheme.colorScheme.tertiary
                )
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                if (label != null) {
                    Text(
                        text = label,
                        color = MaterialTheme.colorScheme.onSurface,
                        style = MaterialTheme.typography.titleMedium
                    )
                }
                Text(
                    text = content,
                    color = if (onClick != null) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
        }
    }
}