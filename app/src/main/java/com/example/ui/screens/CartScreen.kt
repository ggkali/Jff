package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.SubcomposeAsyncImage
import com.example.R
import com.example.model.CartItem
import com.example.model.formatRupiah
import com.example.model.parseRupiah
import com.example.ui.DevMartUiState
import com.example.ui.theme.EmeraldBuy
import com.example.ui.theme.LocalDevMartColors

@Composable
fun CartScreen(
    uiState: DevMartUiState,
    onBack: () -> Unit,
    onChangeQty: (String, Int) -> Unit,
    onRemoveItem: (String) -> Unit,
    onCheckoutWhatsApp: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalDevMartColors.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            modifier = Modifier
                .widthIn(max = 760.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = colors.bgCard,
            border = BorderStroke(1.dp, colors.borderSubtle),
            shadowElevation = 6.dp
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = stringResource(R.string.cart_title),
                        style = MaterialTheme.typography.headlineSmall,
                        color = colors.textHeading
                    )
                    Surface(
                        onClick = onBack,
                        modifier = Modifier.testTag("cart_back_button"),
                        shape = RoundedCornerShape(8.dp),
                        color = colors.bgCardElevated,
                        border = BorderStroke(1.dp, colors.borderSubtle)
                    ) {
                        Text(
                            text = stringResource(R.string.cart_back),
                            style = MaterialTheme.typography.labelMedium,
                            color = colors.textMain,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                HorizontalDivider(color = colors.borderSubtle)
                Spacer(modifier = Modifier.height(16.dp))

                if (uiState.cartItems.isEmpty()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.ShoppingCart,
                            contentDescription = null,
                            tint = colors.textMuted,
                            modifier = Modifier.size(40.dp)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = stringResource(R.string.cart_empty),
                            style = MaterialTheme.typography.titleMedium,
                            color = colors.textMuted,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = stringResource(R.string.cart_empty_hint),
                            style = MaterialTheme.typography.bodyMedium,
                            color = colors.textMuted.copy(alpha = 0.8f),
                            textAlign = TextAlign.Center
                        )
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        uiState.cartItems.forEach { item ->
                            CartItemCard(
                                item = item,
                                onDecrease = { onChangeQty(item.id, -1) },
                                onIncrease = { onChangeQty(item.id, 1) },
                                onRemove = { onRemoveItem(item.id) }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))
                HorizontalDivider(color = colors.borderSubtle)
                Spacer(modifier = Modifier.height(14.dp))

                // Footer
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = stringResource(R.string.cart_total_label),
                            style = MaterialTheme.typography.labelMedium,
                            color = colors.textMuted
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = formatRupiah(uiState.cartTotalAmount),
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold
                            ),
                            color = colors.priceColor,
                            modifier = Modifier.testTag("cart_total_text")
                        )
                    }

                    Button(
                        onClick = onCheckoutWhatsApp,
                        enabled = uiState.cartItems.isNotEmpty(),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("cart_checkout_button"),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = EmeraldBuy,
                            contentColor = Color.White
                        )
                    ) {
                        Text(
                            text = stringResource(R.string.cart_checkout),
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CartItemCard(
    item: CartItem,
    onDecrease: () -> Unit,
    onIncrease: () -> Unit,
    onRemove: () -> Unit
) {
    val colors = LocalDevMartColors.current
    val unitPrice = parseRupiah(item.price)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(colors.bgPlaceholder)
            .padding(12.dp)
            .testTag("cart_item_${item.id}")
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(colors.bgCard)
            ) {
                SubcomposeAsyncImage(
                    model = item.image,
                    contentDescription = item.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                    error = {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.MenuBook,
                                contentDescription = null,
                                tint = colors.accentIndigo,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = item.title,
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = colors.textHeading,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(8.dp))

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(7.dp))
                    .background(colors.priceColor.copy(alpha = 0.14f))
                    .clickable(onClick = onRemove)
                    .padding(horizontal = 10.dp, vertical = 7.dp)
                    .testTag("cart_remove_${item.id}")
            ) {
                Text(
                    text = stringResource(R.string.cart_remove),
                    color = colors.priceColor,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))
        HorizontalDivider(color = colors.borderSubtle)
        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "${formatRupiah(unitPrice)} × ${item.qty}",
                style = MaterialTheme.typography.labelLarge,
                color = colors.priceColor
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                QtyStepButton(
                    symbol = "-",
                    onClick = onDecrease,
                    testTag = "cart_dec_${item.id}"
                )
                Text(
                    text = item.qty.toString(),
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = colors.textHeading,
                    modifier = Modifier.widthIn(min = 20.dp),
                    textAlign = TextAlign.Center
                )
                QtyStepButton(
                    symbol = "+",
                    onClick = onIncrease,
                    testTag = "cart_inc_${item.id}"
                )
            }
        }
    }
}

@Composable
private fun QtyStepButton(
    symbol: String,
    onClick: () -> Unit,
    testTag: String
) {
    val colors = LocalDevMartColors.current
    Surface(
        onClick = onClick,
        modifier = Modifier
            .size(32.dp)
            .testTag(testTag),
        shape = RoundedCornerShape(7.dp),
        color = colors.bgCard,
        border = BorderStroke(1.dp, colors.borderSubtle)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = symbol,
                style = MaterialTheme.typography.titleMedium,
                color = colors.textHeading
            )
        }
    }
}
