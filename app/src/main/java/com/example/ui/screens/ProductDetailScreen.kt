package com.example.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.SubcomposeAsyncImage
import com.example.R
import com.example.model.Product
import com.example.ui.theme.EmeraldBuy
import com.example.ui.theme.LocalDevMartColors
import kotlinx.coroutines.delay

@Composable
fun ProductDetailScreen(
    product: Product,
    onBack: () -> Unit,
    onAddToCart: (Product) -> Unit,
    onBuyWhatsApp: (Product) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalDevMartColors.current
    var selectedImageIndex by remember(product.id) { mutableIntStateOf(0) }
    var justAdded by remember(product.id) { mutableStateOf(false) }

    LaunchedEffect(justAdded) {
        if (justAdded) {
            delay(1500)
            justAdded = false
        }
    }

    val cartButtonBg by animateColorAsState(
        targetValue = if (justAdded) EmeraldBuy else Color.Transparent,
        label = "cartButtonBg"
    )
    val cartButtonBorder by animateColorAsState(
        targetValue = if (justAdded) EmeraldBuy else colors.accentIndigo,
        label = "cartButtonBorder"
    )
    val cartButtonContentColor by animateColorAsState(
        targetValue = if (justAdded) Color.White else colors.accentIndigo,
        label = "cartButtonContent"
    )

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
            Column {
                // Gallery container
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(colors.bgPlaceholder)
                        .padding(14.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(270.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(colors.bgCard)
                    ) {
                        val activeUrl = product.images.getOrElse(selectedImageIndex) {
                            product.images.firstOrNull().orEmpty()
                        }
                        SubcomposeAsyncImage(
                            model = activeUrl,
                            contentDescription = product.title,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize(),
                            loading = {
                                DetailImageFallback(product.title)
                            },
                            error = {
                                DetailImageFallback(product.title)
                            }
                        )

                        Surface(
                            onClick = onBack,
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .padding(10.dp)
                                .minimumInteractiveComponentSize()
                                .size(42.dp)
                                .testTag("detail_back_button"),
                            shape = CircleShape,
                            color = Color.Black.copy(alpha = 0.55f)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = stringResource(R.string.cd_back),
                                    tint = Color.White,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }

                    if (product.images.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.Center
                        ) {
                            product.images.forEachIndexed { index, imgUrl ->
                                val isSelected = index == selectedImageIndex
                                Box(
                                    modifier = Modifier
                                        .padding(horizontal = 4.dp)
                                        .size(58.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .border(
                                            width = 2.dp,
                                            color = if (isSelected) colors.accentIndigo else Color.Transparent,
                                            shape = RoundedCornerShape(10.dp)
                                        )
                                        .background(colors.bgCard)
                                        .clickable { selectedImageIndex = index }
                                        .testTag("detail_thumb_$index")
                                ) {
                                    SubcomposeAsyncImage(
                                        model = imgUrl,
                                        contentDescription = "${product.title} thumbnail ${index + 1}",
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.fillMaxSize(),
                                        error = { DetailImageFallback(product.title) }
                                    )
                                }
                            }
                        }
                    }
                }

                // Detail Body
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = product.title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = colors.textHeading
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = product.price,
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        ),
                        color = colors.priceColor
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                    HorizontalDivider(color = colors.borderSubtle)
                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = stringResource(R.string.detail_section_desc).uppercase(),
                        style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 0.8.sp),
                        color = colors.textMuted
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = product.desc,
                        style = MaterialTheme.typography.bodyLarge,
                        color = colors.textMain
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedButton(
                            onClick = {
                                onAddToCart(product)
                                justAdded = true
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("detail_add_cart_button"),
                            shape = RoundedCornerShape(11.dp),
                            border = BorderStroke(2.dp, cartButtonBorder),
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = cartButtonBg,
                                contentColor = cartButtonContentColor
                            )
                        ) {
                            Icon(
                                imageVector = if (justAdded) Icons.Filled.Check else Icons.Filled.ShoppingCart,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (justAdded) {
                                    stringResource(R.string.detail_added_to_cart)
                                } else {
                                    stringResource(R.string.detail_add_to_cart)
                                },
                                style = MaterialTheme.typography.labelLarge
                            )
                        }

                        Button(
                            onClick = { onBuyWhatsApp(product) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("detail_buy_whatsapp_button"),
                            shape = RoundedCornerShape(11.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = EmeraldBuy,
                                contentColor = Color.White
                            )
                        ) {
                            Text(
                                text = stringResource(R.string.detail_buy_whatsapp),
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
private fun DetailImageFallback(title: String) {
    val colors = LocalDevMartColors.current
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    listOf(
                        colors.accentIndigo.copy(alpha = 0.16f),
                        colors.accentPink.copy(alpha = 0.14f)
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                imageVector = Icons.Filled.MenuBook,
                contentDescription = null,
                tint = colors.accentIndigo,
                modifier = Modifier.size(44.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = colors.textMuted
            )
        }
    }
}
