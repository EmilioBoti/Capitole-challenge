package com.embot.capitole.features.products.presentation.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.embot.capitole.R
import com.embot.capitole.ui.theme.AppTheme
import com.embot.capitole.ui.theme.CapitoleTheme

@Composable
fun StatusContent(
    modifier: Modifier = Modifier,
    title: String,
    body: String,
    icon: @Composable () -> Unit = {},
    primaryButton: @Composable () -> Unit = {},
    secondaryButton: @Composable () -> Unit = {}
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.padding(horizontal = AppTheme.spacing.large),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.medium),
        ) {
            icon()
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Start
                )
            )
            Text(
                text = body,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Normal,
                    lineHeight = 20.sp,
                    textAlign = TextAlign.Start,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
            Column(
                modifier = Modifier.fillMaxWidth()
                    .padding(top = AppTheme.spacing.medium)
            ) {
                primaryButton()
                secondaryButton()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StatusContentPreview() {
    CapitoleTheme {
        StatusContent(
            modifier = Modifier.fillMaxSize(),
            title = "We couldn't load he products",
            body = stringResource(R.string.network_error_body)
        )
    }
}
