package com.embot.capitole.features.profile.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.embot.capitole.R
import com.embot.capitole.core.data.models.app.Address
import com.embot.capitole.core.data.models.app.UserProfile
import com.embot.capitole.core.presentation.components.CPButton
import com.embot.capitole.core.presentation.components.Loader
import com.embot.capitole.features.products.presentation.component.StatusContent
import com.embot.capitole.features.profile.presentation.state.ProfileUIState
import com.embot.capitole.ui.theme.AppTheme
import com.embot.capitole.ui.theme.CapitoleTheme

@Composable
fun ProfileScreen(
    paddingValues: PaddingValues,
    viewModel: ProfileViewModel = hiltViewModel(),
    navigateToFavorite: () -> Unit
) {

    val state = viewModel.state.collectAsStateWithLifecycle()
    val itemsCounts by viewModel.itemsCounts.collectAsStateWithLifecycle()

    ProfileContent(
        paddingValues = paddingValues,
        state = state,
        itemsCounts = itemsCounts,
        onRetry = viewModel::onRetry,
        navigateToFavorite = navigateToFavorite
    )
}

@Composable
fun ProfileContent(
    paddingValues: PaddingValues,
    state: State<ProfileUIState>,
    itemsCounts: Int,
    onRetry: () -> Unit,
    navigateToFavorite: () -> Unit,
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .background(color = MaterialTheme.colorScheme.background)
            .padding(
                start = paddingValues.calculateStartPadding(LayoutDirection.Rtl) + AppTheme.spacing.large,
                end = paddingValues.calculateEndPadding(LayoutDirection.Ltr) + AppTheme.spacing.large,
            ),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.medium)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    top = paddingValues.calculateTopPadding()
                )
        ) {
            Text(
                text = stringResource(R.string.profile_title),
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.Bold
                )
            )
        }

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.medium)
        ) {
            Text(
                text = "$itemsCounts",
                style = MaterialTheme.typography.displayLarge.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 140.sp
                )
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = stringResource(R.string.favorite_items),
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Normal
                    )
                )
                TextButton(
                    onClick = navigateToFavorite
                ) {
                    Text(
                        text = stringResource(R.string.view_favorites),
                        textDecoration = TextDecoration.Underline,
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.SemiBold,
                        )
                    )
                }
            }
        }
        when(val state = state.value) {
            ProfileUIState.Failure -> {
                StatusContent(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = AppTheme.spacing.extraLarge),
                    title = stringResource(R.string.profile_error_title),
                    body = stringResource(R.string.network_error_body),
                    primaryButton = {
                        CPButton(
                            modifier = Modifier.fillMaxWidth(),
                            text = stringResource(R.string.try_again),
                            colors = ButtonDefaults.buttonColors(
                                contentColor = MaterialTheme.colorScheme.surface,
                                containerColor = MaterialTheme.colorScheme.onSurface,
                            ),
                            onClick = onRetry
                        )
                    }
                )
            }
            ProfileUIState.Loading -> Loader(modifier = Modifier.fillMaxWidth().weight(1f))
            is ProfileUIState.Success -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = AppTheme.spacing.large),
                    verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.large)
                ) {
                    ProfileField(
                        modifier = Modifier.fillMaxWidth(),
                        title = stringResource(R.string.email_label),
                        text = state.user.email
                    )
                    ProfileField(
                        modifier = Modifier.fillMaxWidth(),
                        title = stringResource(R.string.phone_label),
                        text = state.user.phone
                    )
                    state.user.address?.let {
                        ProfileField(
                            modifier = Modifier.fillMaxWidth(),
                            title = stringResource(R.string.address_label),
                            text = it.getLocation()
                        )
                    }
                }
            }
        }

    }
}

@Composable
fun ProfileField(
    modifier: Modifier = Modifier,
    title: String,
    text: String
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.small)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelMedium.copy(
                fontWeight = FontWeight.Normal
            )
        )
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge.copy(
                fontWeight = FontWeight.Medium,
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ProfilePreview() {
    val user = UserProfile(
        id = 3243,
        username = "Ebot",
        firstname = "Emilio",
        lastname = "Botier",
        email = "Botier@gmail.com",
        phone = "873517634",
        address = Address(
            city = "mesa",
            street = "vally view ln",
            number = 1342,
            zipcode = "96378-0245"
        )
    )

    CapitoleTheme {
        ProfileContent(
            paddingValues = PaddingValues(),
            state = remember { mutableStateOf(ProfileUIState.Success(user = user)) },
            itemsCounts = 6,
            onRetry = {},
            navigateToFavorite = {},
        )
    }
}
