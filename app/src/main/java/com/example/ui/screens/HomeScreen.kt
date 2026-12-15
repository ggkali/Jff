package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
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
import com.example.data.CatalogRepository
import com.example.model.Category
import com.example.model.Product
import com.example.ui.DevMartUiState
import com.example.ui.theme.DarkBgBody
import com.example.ui.theme.EmeraldBuy
import com.example.ui.theme.LocalDevMartColors
import kotlinx.coroutines.delay

@Composable
fun HomeScreen(
    uiState: DevMartUiState,
    onSelectCategory: (String) -> Unit,
    onProductClick: (Product) -> Unit,
    onPageChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalDevMartColors.current
    val scrollState = rememberScrollState()

    LaunchedEffect(uiState.currentPage, uiState.activeCategory) {
        scrollState.animateScrollTo(0)
    }

    BoxWithConstraints(
        modifier = modifier.fillMaxSize()
    ) {
        val columns = if (maxWidth >= 720.dp) 3 else 2

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 16.dp)
                .padding(top = 8.dp, bottom = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier.widthIn(max = 880.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                BannerSlider(banners = uiState.banners)

                CategoryTwoRowStrip(
                    categories = uiState.categories,
                    activeCategory = uiState.activeCategory,
                    onSelectCategory = onSelectCategory
                )

                if (uiState.pagedProducts.isEmpty()) {
                    EmptyProductsCard()
                } else {
                    ProductTwoColumnGrid(
                        products = uiState.pagedProducts,
                        columns = columns,
                        onProductClick = onProductClick
                    )
                }

                PaginationBar(
                    currentPage = uiState.currentPage,
                    totalPages = uiState.totalPages,
                    onPageSelected = onPageChange
                )
            }
        }
    }
}

@Composable
private fun BannerSlider(banners: List<String>) {
    if (banners.isEmpty()) return
    val colors = LocalDevMartColors.current
    val pagerState = rememberPagerState(pageCount = { banners.size })

    LaunchedEffect(banners.size) {
        if (banners.size > 1) {
            while (true) {
                delay(3500)
                val next = (pagerState.currentPage + 1) % banners.size
                pagerState.animateScrollToPage(next)
            }
        }
    }

    val fallbackGradients = listOf(
        listOf(Color(0xFF2B2D42), Color(0xFF4B4E6D)),
        listOf(Color(0xFFEF233C), Color(0xFFD90429)),
        listOf(Color(0xFF0077B6), Color(0xFF0096C7))
    )

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(152.dp),
        shape = RoundedCornerShape(16.dp),
        shadowElevation = 6.dp,
        color = colors.bgPlaceholder
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.fillMaxSize()
            ) { page ->
                val gradientColors = fallbackGradients[page % fallbackGradients.size]
                val fallbackCopy = CatalogRepository.bannerFallbacks.getOrNull(page)
                SubcomposeAsyncImage(
                    model = banners[page],
                    contentDescription = "Banner ${page + 1}",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                    loading = {
                        BannerFallbackView(
                            title = fallbackCopy?.first ?: "DEVMARTZONE",
                            subtitle = fallbackCopy?.second ?: "",
                            gradientColors = gradientColors
                        )
                    },
                    error = {
                        BannerFallbackView(
                            title = fallbackCopy?.first ?: "DEVMARTZONE",
                            subtitle = fallbackCopy?.second ?: "",
                            gradientColors = gradientColors
                        )
                    }
                )
            }

            Row(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(7.dp)
            ) {
                repeat(banners.size) { idx ->
                    val isActive = pagerState.currentPage == idx
                    Box(
                        modifier = Modifier
                            .size(if (isActive) 9.dp else 7.dp)
                            .clip(CircleShape)
                            .background(
                                if (isActive) Color.White else Color.White.copy(alpha = 0.5f)
                            )
                    )
                }
            }
        }
    }
}

@Composable
private fun BannerFallbackView(
    title: String,
    subtitle: String,
    gradientColors: List<Color>
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.linearGradient(gradientColors))
            .padding(20.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = Color.White,
                textAlign = TextAlign.Center
            )
            if (subtitle.isNotBlank()) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.labelMedium,
                    color = Color.White.copy(alpha = 0.88f),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun CategoryTwoRowStrip(
    categories: List<Category>,
    activeCategory: String,
    onSelectCategory: (String) -> Unit
) {
    val colors = LocalDevMartColors.current

    LazyHorizontalGrid(
        rows = GridCells.Fixed(2),
        modifier = Modifier
            .fillMaxWidth()
            .height(92.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 2.dp)
    ) {
        items(categories, key = { it.value }) { category ->
            val isActive = category.value == activeCategory
            Surface(
                onClick = { onSelectCategory(category.value) },
                modifier = Modifier
                    .widthIn(min = 90.dp)
                    .height(40.dp)
                    .testTag("category_chip_${category.value}"),
                shape = RoundedCornerShape(11.dp),
                color = if (isActive) colors.accentIndigo else colors.bgCard,
                border = if (isActive) null else BorderStroke(1.2.dp, colors.borderSubtle),
                shadowElevation = if (isActive) 4.dp else 1.dp
            ) {
                Box(
                    modifier = Modifier.padding(horizontal = 14.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = category.label,
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold
                        ),
                        color = if (isActive) {
                            if (colors.isDark) DarkBgBody else Color.White
                        } else {
                            colors.textMain
                        },
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Composable
private fun ProductTwoColumnGrid(
    products: List<Product>,
    columns: Int,
    onProductClick: (Product) -> Unit
) {
    val rows = products.chunked(columns)
    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        rows.forEach { rowProducts ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                rowProducts.forEach { product ->
                    ProductGridCard(
                        product = product,
                        onClick = { onProductClick(product) },
                        modifier = Modifier.weight(1f)
                    )
                }
                repeat(columns - rowProducts.size) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun ProductGridCard(
    product: Product,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalDevMartColors.current

    Surface(
        onClick = onClick,
        modifier = modifier
            .heightIn(min = 248.dp)
            .testTag("product_card_${product.id}"),
        shape = RoundedCornerShape(14.dp),
        color = colors.bgCard,
        border = BorderStroke(1.dp, colors.borderSubtle),
        shadowElevation = 4.dp
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .background(colors.bgPlaceholder)
            ) {
                val imageUrl = product.images.firstOrNull().orEmpty()
                SubcomposeAsyncImage(
                    model = imageUrl,
                    contentDescription = product.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                    loading = {
                        ProductImagePlaceholder(title = product.title)
                    },
                    error = {
                        ProductImagePlaceholder(title = product.title)
                    }
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = product.title,
                    style = MaterialTheme.typography.titleMedium.copy(fontSize = 14.sp),
                    color = colors.textHeading,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.heightIn(min = 38.dp)
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = product.price,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    color = colors.priceColor,
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
private fun ProductImagePlaceholder(title: String) {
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
            )
            .padding(12.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                imageVector = Icons.Filled.MenuBook,
                contentDescription = null,
                tint = colors.accentIndigo,
                modifier = Modifier.size(30.dp)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                color = colors.textMuted,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun EmptyProductsCard() {
    val colors = LocalDevMartColors.current
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = colors.bgCard,
        border = BorderStroke(1.dp, colors.borderSubtle)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 36.dp, horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Filled.SearchOff,
                contentDescription = null,
                tint = colors.textMuted,
                modifier = Modifier.size(36.dp)
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = stringResource(R.string.empty_products),
                style = MaterialTheme.typography.bodyLarge,
                color = colors.textMuted,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun PaginationBar(
    currentPage: Int,
    totalPages: Int,
    onPageSelected: (Int) -> Unit
) {
    val colors = LocalDevMartColors.current
    val borderColor = if (colors.isDark) Color.White.copy(alpha = 0.55f) else colors.textHeading
    val pages = buildList<Int?> {
        val maxVisible = 4
        if (totalPages <= maxVisible + 2) {
            for (i in 1..totalPages) add(i)
        } else if (currentPage <= maxVisible) {
            for (i in 1..maxVisible) add(i)
            add(null)
            add(totalPages)
        } else if (currentPage > totalPages - maxVisible) {
            add(1)
            add(null)
            for (i in (totalPages - maxVisible + 1)..totalPages) add(i)
        } else {
            add(1)
            add(null)
            val start = (currentPage - 1).coerceAtLeast(2)
            val end = (start + maxVisible - 1).coerceAtMost(totalPages - 1)
            for (i in start..end) add(i)
            add(null)
            add(totalPages)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(6.dp))
                .border(1.dp, borderColor, RoundedCornerShape(6.dp)),
            verticalAlignment = Alignment.CenterVertically
        ) {
            pages.forEach { page ->
                if (page == null) {
                    Box(
                        modifier = Modifier
                            .height(40.dp)
                            .widthIn(min = 38.dp)
                            .padding(horizontal = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "…",
                            color = colors.textMuted,
                            fontSize = 15.sp
                        )
                    }
                } else {
                    val isActive = page == currentPage
                    Box(
                        modifier = Modifier
                            .height(40.dp)
                            .widthIn(min = 42.dp)
                            .background(if (isActive) colors.accentIndigo else Color.Transparent)
                            .clickable(enabled = !isActive) { onPageSelected(page) }
                            .padding(horizontal = 12.dp)
                            .testTag("pagination_page_$page"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = page.toString(),
                            color = if (isActive) Color.White else colors.textMuted,
                            fontWeight = if (isActive) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 15.sp
                        )
                    }
                }
                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .height(40.dp)
                        .background(borderColor)
                )
            }

            val canNext = currentPage < totalPages
            Box(
                modifier = Modifier
                    .height(40.dp)
                    .clickable(enabled = canNext) { onPageSelected(currentPage + 1) }
                    .padding(horizontal = 14.dp)
                    .testTag("pagination_next"),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.pagination_next),
                    color = if (canNext) colors.textMain else colors.textMuted.copy(alpha = 0.45f),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}
