package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material.icons.outlined.SportsEsports
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.example.R
import com.example.model.Category
import com.example.ui.theme.DarkBgBody
import com.example.ui.theme.DarkIndigo
import com.example.ui.theme.DarkPink
import com.example.ui.theme.EmeraldBuy
import com.example.ui.theme.LocalDevMartColors
import com.example.ui.theme.SpaceGroteskFontFamily
import com.example.ui.theme.SunGoldDark
import kotlin.math.cos
import kotlin.math.sin

enum class BottomNavTab {
    BERANDA,
    KERANJANG,
    GAME,
    INFO
}

@Composable
fun AnimatedDevMartLogo(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalDevMartColors.current
    val infiniteTransition = rememberInfiniteTransition(label = "logoAnim")
    val shift by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3200, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "logoShift"
    )
    val bob by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = -2f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "logoBob"
    )

    val martGradient = Brush.linearGradient(
        colors = listOf(colors.accentIndigo, colors.accentPink, EmeraldBuy, colors.accentIndigo),
        start = Offset(shift * 180f, 0f),
        end = Offset(shift * 180f + 220f, 40f)
    )

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 4.dp, horizontal = 2.dp)
            .testTag("header_logo")
    ) {
        Row(verticalAlignment = Alignment.Bottom) {
            Text(
                text = "Dev",
                fontFamily = SpaceGroteskFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                letterSpacing = (-0.8).sp,
                color = colors.textHeading
            )
            Text(
                text = "Mart",
                modifier = Modifier.offset(y = bob.dp),
                style = TextStyle(
                    fontFamily = SpaceGroteskFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    letterSpacing = (-0.8).sp,
                    brush = martGradient
                )
            )
            Text(
                text = "Zone",
                fontFamily = SpaceGroteskFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                letterSpacing = (-0.8).sp,
                color = colors.textHeading
            )
        }
        Spacer(modifier = Modifier.height(3.dp))
        Box(
            modifier = Modifier
                .width(138.dp)
                .height(3.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            colors.accentIndigo,
                            colors.accentPink,
                            EmeraldBuy,
                            colors.accentIndigo
                        ),
                        startX = shift * 140f,
                        endX = shift * 140f + 260f
                    )
                )
        )
    }
}

@Composable
fun DevMartTopBar(
    isDarkTheme: Boolean,
    isDrawerOpen: Boolean,
    onLogoClick: () -> Unit,
    onThemeToggle: () -> Unit,
    onSearchToggle: () -> Unit,
    onMenuToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalDevMartColors.current
    val iconRotation by animateFloatAsState(
        targetValue = if (isDarkTheme) 180f else 0f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "themeIconRotation"
    )

    Surface(
        modifier = modifier.fillMaxWidth(),
        color = colors.topBarBg,
        tonalElevation = 0.dp
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                AnimatedDevMartLogo(onClick = onLogoClick)

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TopActionCircleButton(
                        onClick = onThemeToggle,
                        contentDescription = stringResource(R.string.cd_toggle_theme),
                        testTag = "theme_toggle_button"
                    ) {
                        Icon(
                            imageVector = if (isDarkTheme) Icons.Filled.DarkMode else Icons.Filled.LightMode,
                            contentDescription = null,
                            tint = if (isDarkTheme) colors.moonColor else colors.sunColor,
                            modifier = Modifier
                                .size(20.dp)
                                .rotate(iconRotation)
                        )
                    }

                    TopActionCircleButton(
                        onClick = onSearchToggle,
                        contentDescription = stringResource(R.string.cd_search),
                        testTag = "search_toggle_button"
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Search,
                            contentDescription = null,
                            tint = colors.textMain,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    TopActionCircleButton(
                        onClick = onMenuToggle,
                        contentDescription = stringResource(R.string.cd_open_menu),
                        testTag = "menu_toggle_button"
                    ) {
                        Icon(
                            imageVector = if (isDrawerOpen) Icons.Filled.Close else Icons.Filled.Menu,
                            contentDescription = null,
                            tint = colors.textMain,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
            HorizontalDivider(thickness = 1.dp, color = colors.borderSubtle)
        }
    }
}

@Composable
private fun TopActionCircleButton(
    onClick: () -> Unit,
    contentDescription: String,
    testTag: String,
    content: @Composable () -> Unit
) {
    val colors = LocalDevMartColors.current
    Surface(
        onClick = onClick,
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .size(44.dp)
            .testTag(testTag),
        shape = CircleShape,
        color = colors.bgCardElevated,
        border = BorderStroke(1.dp, colors.borderSubtle),
        shadowElevation = 3.dp
    ) {
        Box(contentAlignment = Alignment.Center) {
            content()
        }
    }
}

@Composable
fun DevMartSearchBar(
    visible: Boolean,
    query: String,
    onQueryChange: (String) -> Unit,
    onReset: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalDevMartColors.current

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(180)) + expandVertically(tween(220)),
        exit = fadeOut(tween(150)) + shrinkVertically(tween(200)),
        modifier = modifier
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                shape = RoundedCornerShape(12.dp),
                color = colors.bgCard,
                border = BorderStroke(1.5.dp, colors.borderSubtle)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = null,
                        tint = colors.textMuted,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Box(modifier = Modifier.weight(1f)) {
                        if (query.isEmpty()) {
                            Text(
                                text = stringResource(R.string.search_placeholder),
                                style = MaterialTheme.typography.bodyMedium,
                                color = colors.textMuted,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        BasicTextField(
                            value = query,
                            onValueChange = onQueryChange,
                            singleLine = true,
                            textStyle = MaterialTheme.typography.bodyMedium.copy(
                                color = colors.textHeading
                            ),
                            cursorBrush = SolidColor(colors.accentIndigo),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("search_input")
                        )
                    }
                }
            }

            Surface(
                onClick = onReset,
                modifier = Modifier
                    .height(48.dp)
                    .testTag("search_reset_button"),
                shape = RoundedCornerShape(12.dp),
                color = colors.bgCard,
                border = BorderStroke(1.5.dp, colors.borderSubtle)
            ) {
                Box(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.search_reset),
                        style = MaterialTheme.typography.labelMedium,
                        color = colors.textMain
                    )
                }
            }
        }
    }
}

@Composable
fun DevMartBottomBar(
    activeTab: BottomNavTab,
    cartCount: Int,
    onSelectTab: (BottomNavTab) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalDevMartColors.current

    Surface(
        modifier = modifier.fillMaxWidth(),
        color = colors.bottomNavBg,
        shadowElevation = 10.dp
    ) {
        Column {
            HorizontalDivider(thickness = 1.dp, color = colors.borderSubtle)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .windowInsetsPadding(WindowInsets.navigationBars)
                    .height(66.dp)
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                BottomNavItem(
                    label = stringResource(R.string.nav_home),
                    selected = activeTab == BottomNavTab.BERANDA,
                    selectedIcon = Icons.Filled.Home,
                    unselectedIcon = Icons.Outlined.Home,
                    badgeCount = 0,
                    onClick = { onSelectTab(BottomNavTab.BERANDA) },
                    testTag = "nav_beranda"
                )
                BottomNavItem(
                    label = stringResource(R.string.nav_cart),
                    selected = activeTab == BottomNavTab.KERANJANG,
                    selectedIcon = Icons.Filled.ShoppingCart,
                    unselectedIcon = Icons.Outlined.ShoppingCart,
                    badgeCount = cartCount,
                    onClick = { onSelectTab(BottomNavTab.KERANJANG) },
                    testTag = "nav_keranjang"
                )
                BottomNavItem(
                    label = stringResource(R.string.nav_game),
                    selected = activeTab == BottomNavTab.GAME,
                    selectedIcon = Icons.Filled.SportsEsports,
                    unselectedIcon = Icons.Outlined.SportsEsports,
                    badgeCount = 0,
                    onClick = { onSelectTab(BottomNavTab.GAME) },
                    testTag = "nav_game"
                )
                BottomNavItem(
                    label = stringResource(R.string.nav_info),
                    selected = activeTab == BottomNavTab.INFO,
                    selectedIcon = Icons.Filled.Info,
                    unselectedIcon = Icons.Outlined.Info,
                    badgeCount = 0,
                    onClick = { onSelectTab(BottomNavTab.INFO) },
                    testTag = "nav_info"
                )
            }
        }
    }
}

@Composable
private fun BottomNavItem(
    label: String,
    selected: Boolean,
    selectedIcon: androidx.compose.ui.graphics.vector.ImageVector,
    unselectedIcon: androidx.compose.ui.graphics.vector.ImageVector,
    badgeCount: Int,
    onClick: () -> Unit,
    testTag: String
) {
    val colors = LocalDevMartColors.current
    val tint = if (selected) colors.accentIndigo else colors.textMuted
    val iconScale by animateFloatAsState(
        targetValue = if (selected) 1.12f else 1f,
        animationSpec = spring(stiffness = Spring.StiffnessMedium),
        label = "navIconScale"
    )

    Box(
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .widthIn(min = 68.dp)
            .fillMaxHeight()
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(contentAlignment = Alignment.TopEnd) {
                Icon(
                    imageVector = if (selected) selectedIcon else unselectedIcon,
                    contentDescription = label,
                    tint = tint,
                    modifier = Modifier
                        .size(23.dp)
                        .scale(iconScale)
                )
                if (badgeCount > 0) {
                    Box(
                        modifier = Modifier
                            .offset(x = 9.dp, y = (-5).dp)
                            .size(width = if (badgeCount > 9) 20.dp else 17.dp, height = 17.dp)
                            .clip(CircleShape)
                            .background(colors.priceColor),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (badgeCount > 99) "99+" else badgeCount.toString(),
                            color = Color.White,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            lineHeight = 9.sp
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = tint,
                maxLines = 1
            )
        }
    }
}

@Composable
fun DevMartSideDrawer(
    visible: Boolean,
    categories: List<Category>,
    activeCategory: String,
    onDismiss: () -> Unit,
    onSelectCategory: (String) -> Unit,
    onToggleTheme: () -> Unit,
    onOpenWhatsApp: () -> Unit
) {
    val colors = LocalDevMartColors.current
    var categoriesExpanded by remember { mutableStateOf(false) }

    BackHandler(enabled = visible) {
        onDismiss()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .zIndex(50f)
    ) {
        AnimatedVisibility(
            visible = visible,
            enter = fadeIn(tween(220)),
            exit = fadeOut(tween(220))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.52f))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onDismiss
                    )
            )
        }

        AnimatedVisibility(
            visible = visible,
            enter = slideInHorizontally(
                initialOffsetX = { it },
                animationSpec = spring(dampingRatio = 0.85f, stiffness = Spring.StiffnessMediumLow)
            ),
            exit = slideOutHorizontally(
                targetOffsetX = { it },
                animationSpec = tween(220)
            ),
            modifier = Modifier.align(Alignment.CenterEnd)
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(296.dp),
                color = colors.bgCard,
                shadowElevation = 16.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .statusBarsPadding()
                        .navigationBarsPadding()
                        .verticalScroll(rememberScrollState())
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = stringResource(R.string.menu_title),
                            style = MaterialTheme.typography.titleLarge,
                            color = colors.textHeading
                        )
                        Box(
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .clip(CircleShape)
                                .clickable(onClick = onDismiss)
                                .padding(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Close,
                                contentDescription = stringResource(R.string.cd_back),
                                tint = colors.textMuted
                            )
                        }
                    }

                    HorizontalDivider(color = colors.borderSubtle)
                    Spacer(modifier = Modifier.height(6.dp))

                    // Category accordion
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { categoriesExpanded = !categoriesExpanded }
                            .padding(horizontal = 20.dp, vertical = 14.dp)
                            .testTag("drawer_category_toggle"),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.GridView,
                            contentDescription = null,
                            tint = colors.accentIndigo,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(14.dp))
                        Text(
                            text = stringResource(R.string.menu_categories),
                            style = MaterialTheme.typography.titleMedium,
                            color = colors.textMain,
                            modifier = Modifier.weight(1f)
                        )
                        val chevronRotation by animateFloatAsState(
                            targetValue = if (categoriesExpanded) 180f else 0f,
                            label = "chevron"
                        )
                        Icon(
                            imageVector = Icons.Filled.ExpandMore,
                            contentDescription = null,
                            tint = colors.textMuted,
                            modifier = Modifier
                                .size(20.dp)
                                .rotate(chevronRotation)
                        )
                    }

                    AnimatedVisibility(visible = categoriesExpanded) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 4.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(colors.bgCardElevated)
                                .padding(6.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            categories.forEach { category ->
                                val isActive = category.value == activeCategory
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(
                                            if (isActive) colors.accentIndigo else Color.Transparent
                                        )
                                        .clickable {
                                            onSelectCategory(category.value)
                                            onDismiss()
                                        }
                                        .padding(horizontal = 14.dp, vertical = 11.dp)
                                        .testTag("drawer_cat_${category.value}")
                                ) {
                                    Text(
                                        text = category.label,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = if (isActive) {
                                            if (colors.isDark) DarkBgBody else Color.White
                                        } else {
                                            colors.textMain
                                        }
                                    )
                                }
                            }
                        }
                    }

                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp),
                        color = colors.borderSubtle
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(onClick = onToggleTheme)
                            .padding(horizontal = 20.dp, vertical = 14.dp)
                            .testTag("drawer_theme_toggle"),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.LightMode,
                            contentDescription = null,
                            tint = colors.accentIndigo,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(14.dp))
                        Column {
                            Text(
                                text = stringResource(R.string.menu_theme),
                                style = MaterialTheme.typography.titleMedium,
                                color = colors.textMain
                            )
                            Text(
                                text = stringResource(R.string.menu_theme_sub),
                                style = MaterialTheme.typography.labelMedium,
                                color = colors.textMuted
                            )
                        }
                    }

                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp),
                        color = colors.borderSubtle
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onDismiss()
                                onOpenWhatsApp()
                            }
                            .padding(horizontal = 20.dp, vertical = 14.dp)
                            .testTag("drawer_whatsapp_button"),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        WhatsAppBrandIcon(color = colors.accentIndigo, iconSize = 20.dp)
                        Spacer(modifier = Modifier.width(14.dp))
                        Column {
                            Text(
                                text = stringResource(R.string.menu_whatsapp),
                                style = MaterialTheme.typography.titleMedium,
                                color = colors.textMain
                            )
                            Text(
                                text = stringResource(R.string.menu_whatsapp_sub),
                                style = MaterialTheme.typography.labelMedium,
                                color = colors.textMuted
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun IntroSplashOverlay(
    visible: Boolean,
    onDismiss: () -> Unit
) {
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(100)),
        exit = fadeOut(tween(450)),
        modifier = Modifier
            .fillMaxSize()
            .zIndex(100f)
    ) {
        var progressTarget by remember { mutableStateOf(0f) }
        val progress by animateFloatAsState(
            targetValue = progressTarget,
            animationSpec = tween(durationMillis = 1600, easing = FastOutSlowInEasing),
            label = "introProgress"
        )
        val infinite = rememberInfiniteTransition(label = "introAmbient")
        val phase by infinite.animateFloat(
            initialValue = 0f,
            targetValue = 6.28318f,
            animationSpec = infiniteRepeatable(
                animation = tween(3600, easing = LinearEasing)
            ),
            label = "introParticles"
        )

        LaunchedEffect(Unit) {
            progressTarget = 1f
        }

        val particleSeeds = remember {
            listOf(
                Triple(0.15f, 0.25f, DarkIndigo),
                Triple(0.82f, 0.22f, DarkPink),
                Triple(0.28f, 0.72f, EmeraldBuy),
                Triple(0.76f, 0.78f, SunGoldDark),
                Triple(0.50f, 0.18f, Color.White),
                Triple(0.12f, 0.55f, DarkPink),
                Triple(0.88f, 0.52f, DarkIndigo),
                Triple(0.42f, 0.85f, Color.White)
            )
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(DarkBgBody)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onDismiss
                )
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(DarkIndigo.copy(alpha = 0.34f), Color.Transparent),
                        center = Offset(size.width * 0.28f, size.height * 0.32f),
                        radius = size.maxDimension * 0.42f
                    ),
                    radius = size.maxDimension * 0.42f,
                    center = Offset(size.width * 0.28f, size.height * 0.32f)
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(DarkPink.copy(alpha = 0.28f), Color.Transparent),
                        center = Offset(size.width * 0.75f, size.height * 0.68f),
                        radius = size.maxDimension * 0.40f
                    ),
                    radius = size.maxDimension * 0.40f,
                    center = Offset(size.width * 0.75f, size.height * 0.68f)
                )

                particleSeeds.forEachIndexed { idx, (fx, fy, tint) ->
                    val offsetX = sin(phase + idx) * 18f
                    val offsetY = cos(phase + idx * 0.7f) * 24f
                    drawCircle(
                        color = tint.copy(alpha = 0.75f),
                        radius = (4 + (idx % 3) * 2).dp.toPx(),
                        center = Offset(size.width * fx + offsetX, size.height * fy + offsetY)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                val logoText = buildAnnotatedString {
                    withStyle(SpanStyle(color = Color(0xFFF9FAFB))) {
                        append("Dev")
                    }
                    withStyle(
                        SpanStyle(
                            brush = Brush.linearGradient(
                                colors = listOf(DarkIndigo, DarkPink)
                            )
                        )
                    ) {
                        append("Mart")
                    }
                    withStyle(SpanStyle(color = Color(0xFFF9FAFB))) {
                        append("Zone")
                    }
                }
                Text(
                    text = logoText,
                    fontFamily = SpaceGroteskFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 44.sp,
                    letterSpacing = (-1.4).sp
                )
            }

            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .navigationBarsPadding()
                    .padding(bottom = 52.dp)
                    .width(240.dp)
                    .height(4.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(Color.White.copy(alpha = 0.14f))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(progress)
                        .clip(RoundedCornerShape(4.dp))
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(DarkIndigo, DarkPink, EmeraldBuy)
                            )
                        )
                )
            }
        }
    }
}
