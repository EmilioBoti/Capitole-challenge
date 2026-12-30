package com.embot.capitole.core.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalResources
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import com.embot.capitole.R
import com.embot.capitole.features.products.presentation.state.ProductEvent
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.collectLatest


@Composable
fun ToggleFavoriteEffect(
    event: SharedFlow<ProductEvent>,
    onMessage: suspend (message: String) -> Unit
) {
    val context = LocalResources.current
    val lifecycleOwner = LocalLifecycleOwner.current

    LaunchedEffect(lifecycleOwner) {
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            event.collectLatest { event ->
                val message = when(event) {
                    ProductEvent.Fail -> context.getString(R.string.error_generic)
                    is ProductEvent.ProductAdded -> context.getString(R.string.add_product_message, event.productName)
                    is ProductEvent.ProductRemoved -> context.getString(R.string.remove_product_message, event.productName)
                }
                onMessage(message)
            }
        }
    }
}