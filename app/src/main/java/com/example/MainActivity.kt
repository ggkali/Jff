package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.CatalogRepository
import com.example.model.ThemePreference
import com.example.ui.DevMartViewModel
import com.example.ui.components.BottomNavTab
import com.example.ui.components.DevMartBottomBar
import com.example.ui.components.DevMartSearchBar
import com.example.ui.components.DevMartSideDrawer
import com.example.ui.components.DevMartTopBar
import com.example.ui.components.IntroSplashOverlay
import com.example.ui.screens.CartScreen
import com.example.ui.screens.GameScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.InfoScreen
import com.example.ui.screens.ProductDetailScreen
import com.example.ui.theme.DevMartTheme
import com.example.ui.theme.LocalDevMartColors
import com.example.ui.util.openExternalUrl
import com.example.ui.util.shareAppText

private object Routes {
    const val HOME = "home"
    const val DETAIL = "detail/{productId}"
    const val CART = "cart"
    const val GAME = "game"
    const val INFO = "info"

    fun detail(productId: String) = "detail/$productId"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DevMartApp()
        }
    }
}

@Composable
fun DevMartApp(viewModel: DevMartViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val systemDark = isSystemInDarkTheme()
    val isDark = when (uiState.themePreference) {
        ThemePreference.SYSTEM -> systemDark
        ThemePreference.LIGHT -> false
        ThemePreference.DARK -> true
    }

    DevMartTheme(darkTheme = isDark) {
        val colors = LocalDevMartColors.current
        val context = LocalContext.current
        val navController = rememberNavController()
        val backStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = backStackEntry?.destination?.route ?: Routes.HOME
        var isDrawerOpen by remember { mutableStateOf(false) }

        val activeTab = when {
            currentRoute == Routes.CART -> BottomNavTab.KERANJANG
            currentRoute == Routes.GAME -> BottomNavTab.GAME
            currentRoute == Routes.INFO -> BottomNavTab.INFO
            else -> BottomNavTab.BERANDA
        }

        fun navigateTopLevel(route: String) {
            navController.navigate(route) {
                popUpTo(navController.graph.findStartDestination().id) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }

        fun goHomeAndReset() {
            navController.popBackStack(Routes.HOME, inclusive = false)
            if (navController.currentDestination?.route != Routes.HOME) {
                navigateTopLevel(Routes.HOME)
            }
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(colors.bgBody)
        ) {
            // Subtle radial atmosphere background matching DevMartZone web style
            Canvas(modifier = Modifier.fillMaxSize()) {
                val topLeftColor = if (colors.isDark) {
                    colors.accentIndigo.copy(alpha = 0.16f)
                } else {
                    Color(0xFFE0E7FF)
                }
                val bottomRightColor = if (colors.isDark) {
                    colors.accentPink.copy(alpha = 0.12f)
                } else {
                    Color(0xFFFCE7F3)
                }
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(topLeftColor, Color.Transparent),
                        center = Offset(size.width * 0.2f, 0f),
                        radius = size.maxDimension * 0.55f
                    ),
                    radius = size.maxDimension * 0.55f,
                    center = Offset(size.width * 0.2f, 0f)
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(bottomRightColor, Color.Transparent),
                        center = Offset(size.width * 0.85f, size.height),
                        radius = size.maxDimension * 0.55f
                    ),
                    radius = size.maxDimension * 0.55f,
                    center = Offset(size.width * 0.85f, size.height)
                )
            }

            Scaffold(
                containerColor = Color.Transparent,
                topBar = {
                    Column {
                        DevMartTopBar(
                            isDarkTheme = isDark,
                            isDrawerOpen = isDrawerOpen,
                            onLogoClick = {
                                isDrawerOpen = false
                                viewModel.closeSearch()
                                goHomeAndReset()
                            },
                            onThemeToggle = { viewModel.toggleTheme(isDark) },
                            onSearchToggle = {
                                if (currentRoute != Routes.HOME) {
                                    goHomeAndReset()
                                    viewModel.openSearch()
                                } else {
                                    viewModel.toggleSearch()
                                }
                            },
                            onMenuToggle = { isDrawerOpen = !isDrawerOpen }
                        )
                        DevMartSearchBar(
                            visible = uiState.isSearchOpen && currentRoute == Routes.HOME,
                            query = uiState.searchQuery,
                            onQueryChange = viewModel::updateSearchQuery,
                            onReset = viewModel::clearSearch
                        )
                    }
                },
                bottomBar = {
                    DevMartBottomBar(
                        activeTab = activeTab,
                        cartCount = uiState.cartTotalQty,
                        onSelectTab = { tab ->
                            isDrawerOpen = false
                            when (tab) {
                                BottomNavTab.BERANDA -> goHomeAndReset()
                                BottomNavTab.KERANJANG -> navigateTopLevel(Routes.CART)
                                BottomNavTab.GAME -> navigateTopLevel(Routes.GAME)
                                BottomNavTab.INFO -> navigateTopLevel(Routes.INFO)
                            }
                        }
                    )
                }
            ) { innerPadding ->
                NavHost(
                    navController = navController,
                    startDestination = Routes.HOME,
                    modifier = Modifier.fillMaxSize()
                ) {
                    composable(Routes.HOME) {
                        HomeScreen(
                            uiState = uiState,
                            onSelectCategory = viewModel::selectCategory,
                            onProductClick = { product ->
                                navController.navigate(Routes.detail(product.id))
                            },
                            onPageChange = viewModel::goToPage,
                            modifier = Modifier.padding(
                                top = innerPadding.calculateTopPadding(),
                                bottom = innerPadding.calculateBottomPadding()
                            )
                        )
                    }

                    composable(
                        route = Routes.DETAIL,
                        arguments = listOf(navArgument("productId") { type = NavType.StringType })
                    ) { entry ->
                        val productId = entry.arguments?.getString("productId").orEmpty()
                        val product = CatalogRepository.findProductById(productId)
                        if (product != null) {
                            ProductDetailScreen(
                                product = product,
                                onBack = { navController.popBackStack() },
                                onAddToCart = viewModel::addToCart,
                                onBuyWhatsApp = { selected ->
                                    openExternalUrl(
                                        context,
                                        viewModel.buildProductWhatsAppUrl(selected)
                                    )
                                },
                                modifier = Modifier.padding(
                                    top = innerPadding.calculateTopPadding(),
                                    bottom = innerPadding.calculateBottomPadding()
                                )
                            )
                        } else {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(innerPadding),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("Produk tidak ditemukan.", color = colors.textMuted)
                            }
                        }
                    }

                    composable(Routes.CART) {
                        CartScreen(
                            uiState = uiState,
                            onBack = {
                                if (!navController.popBackStack()) {
                                    goHomeAndReset()
                                }
                            },
                            onChangeQty = viewModel::changeCartQty,
                            onRemoveItem = viewModel::removeCartItem,
                            onCheckoutWhatsApp = {
                                openExternalUrl(context, viewModel.buildCartWhatsAppUrl())
                            },
                            modifier = Modifier.padding(
                                top = innerPadding.calculateTopPadding(),
                                bottom = innerPadding.calculateBottomPadding()
                            )
                        )
                    }

                    composable(Routes.GAME) {
                        GameScreen(
                            games = uiState.games,
                            onOpenGame = { game ->
                                openExternalUrl(context, game.url)
                            },
                            modifier = Modifier.padding(
                                top = innerPadding.calculateTopPadding(),
                                bottom = innerPadding.calculateBottomPadding()
                            )
                        )
                    }

                    composable(Routes.INFO) {
                        InfoScreen(
                            onOpenWhatsApp = {
                                openExternalUrl(context, CatalogRepository.URL_WHATSAPP)
                            },
                            onOpenInstagram = {
                                openExternalUrl(context, CatalogRepository.URL_INSTAGRAM)
                            },
                            onOpenTikTok = {
                                openExternalUrl(context, CatalogRepository.URL_TIKTOK)
                            },
                            onShareApp = {
                                shareAppText(
                                    context,
                                    "Temukan katalog produk digital & e-book pilihan di DevMartZone! Hubungi admin resmi via WhatsApp: ${CatalogRepository.URL_WHATSAPP}"
                                )
                            },
                            modifier = Modifier.padding(
                                top = innerPadding.calculateTopPadding(),
                                bottom = innerPadding.calculateBottomPadding()
                            )
                        )
                    }
                }
            }

            DevMartSideDrawer(
                visible = isDrawerOpen,
                categories = uiState.categories,
                activeCategory = uiState.activeCategory,
                onDismiss = { isDrawerOpen = false },
                onSelectCategory = { cat ->
                    viewModel.selectCategory(cat)
                    goHomeAndReset()
                },
                onToggleTheme = { viewModel.toggleTheme(isDark) },
                onOpenWhatsApp = {
                    openExternalUrl(context, CatalogRepository.URL_WHATSAPP)
                }
            )

            IntroSplashOverlay(
                visible = uiState.showIntro,
                onDismiss = viewModel::dismissIntro
            )
        }
    }
}
