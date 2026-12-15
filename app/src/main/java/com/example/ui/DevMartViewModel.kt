package com.example.ui

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CatalogRepository
import com.example.data.PreferencesStorage
import com.example.model.CartItem
import com.example.model.Category
import com.example.model.GamePortal
import com.example.model.Product
import com.example.model.ThemePreference
import com.example.model.formatRupiah
import com.example.model.parseRupiah
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.math.ceil

data class DevMartUiState(
    val showIntro: Boolean = true,
    val themePreference: ThemePreference = ThemePreference.SYSTEM,
    val activeCategory: String = "all",
    val searchQuery: String = "",
    val isSearchOpen: Boolean = false,
    val currentPage: Int = 1,
    val banners: List<String> = CatalogRepository.banners,
    val categories: List<Category> = CatalogRepository.categories,
    val games: List<GamePortal> = CatalogRepository.games,
    val filteredProducts: List<Product> = CatalogRepository.products,
    val pagedProducts: List<Product> = CatalogRepository.products.take(CatalogRepository.ITEMS_PER_PAGE),
    val totalPages: Int = 2,
    val cartItems: List<CartItem> = emptyList(),
    val cartTotalQty: Int = 0,
    val cartTotalAmount: Long = 0L
)

private data class CatalogFilterState(
    val showIntro: Boolean = true,
    val activeCategory: String = "all",
    val searchQuery: String = "",
    val isSearchOpen: Boolean = false,
    val currentPage: Int = 1
)

class DevMartViewModel(application: Application) : AndroidViewModel(application) {
    private val storage = PreferencesStorage(application.applicationContext)
    private val filterState = MutableStateFlow(CatalogFilterState())

    val uiState: StateFlow<DevMartUiState> = combine(
        filterState,
        storage.themePreference,
        storage.cartItems
    ) { filter, theme, cart ->
        val query = filter.searchQuery.trim().lowercase()
        val filtered = CatalogRepository.products.filter { product ->
            val matchCategory = filter.activeCategory == "all" || product.category == filter.activeCategory
            val matchQuery = query.isEmpty() ||
                product.title.lowercase().contains(query) ||
                product.desc.lowercase().contains(query)
            matchCategory && matchQuery
        }

        val perPage = CatalogRepository.ITEMS_PER_PAGE
        val totalPages = ceil(filtered.size.toDouble() / perPage).toInt().coerceAtLeast(1)
        val safePage = filter.currentPage.coerceIn(1, totalPages)
        val startIndex = (safePage - 1) * perPage
        val paged = filtered.drop(startIndex).take(perPage)

        val totalQty = cart.sumOf { it.qty.coerceAtLeast(1) }
        val totalAmount = cart.sumOf { parseRupiah(it.price) * it.qty.coerceAtLeast(1) }

        DevMartUiState(
            showIntro = filter.showIntro,
            themePreference = theme,
            activeCategory = filter.activeCategory,
            searchQuery = filter.searchQuery,
            isSearchOpen = filter.isSearchOpen,
            currentPage = safePage,
            filteredProducts = filtered,
            pagedProducts = paged,
            totalPages = totalPages,
            cartItems = cart,
            cartTotalQty = totalQty,
            cartTotalAmount = totalAmount
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = DevMartUiState()
    )

    init {
        viewModelScope.launch {
            delay(2200)
            dismissIntro()
        }
    }

    fun dismissIntro() {
        filterState.update { it.copy(showIntro = false) }
    }

    fun toggleTheme(currentlyDark: Boolean) {
        viewModelScope.launch {
            storage.setThemePreference(
                if (currentlyDark) ThemePreference.LIGHT else ThemePreference.DARK
            )
        }
    }

    fun selectCategory(category: String) {
        filterState.update {
            it.copy(
                activeCategory = category,
                currentPage = 1
            )
        }
    }

    fun toggleSearch() {
        filterState.update { it.copy(isSearchOpen = !it.isSearchOpen) }
    }

    fun openSearch() {
        filterState.update { it.copy(isSearchOpen = true) }
    }

    fun closeSearch() {
        filterState.update { it.copy(isSearchOpen = false) }
    }

    fun updateSearchQuery(query: String) {
        filterState.update {
            it.copy(
                searchQuery = query,
                currentPage = 1
            )
        }
    }

    fun clearSearch() {
        filterState.update {
            it.copy(
                searchQuery = "",
                currentPage = 1
            )
        }
    }

    fun goToPage(page: Int) {
        filterState.update { it.copy(currentPage = page.coerceAtLeast(1)) }
    }

    fun addToCart(product: Product) {
        viewModelScope.launch {
            val current = uiState.value.cartItems.toMutableList()
            val idx = current.indexOfFirst { it.id == product.id }
            if (idx >= 0) {
                val existing = current[idx]
                current[idx] = existing.copy(qty = existing.qty + 1)
            } else {
                current.add(
                    CartItem(
                        id = product.id,
                        title = product.title,
                        price = product.price,
                        image = product.images.firstOrNull().orEmpty(),
                        qty = 1
                    )
                )
            }
            storage.saveCartItems(current)
        }
    }

    fun changeCartQty(productId: String, delta: Int) {
        viewModelScope.launch {
            val current = uiState.value.cartItems.toMutableList()
            val idx = current.indexOfFirst { it.id == productId }
            if (idx >= 0) {
                val nextQty = current[idx].qty + delta
                if (nextQty <= 0) {
                    current.removeAt(idx)
                } else {
                    current[idx] = current[idx].copy(qty = nextQty)
                }
                storage.saveCartItems(current)
            }
        }
    }

    fun removeCartItem(productId: String) {
        viewModelScope.launch {
            val updated = uiState.value.cartItems.filterNot { it.id == productId }
            storage.saveCartItems(updated)
        }
    }

    fun buildProductWhatsAppUrl(product: Product): String {
        val message = product.waMessage.ifBlank { product.title }
        return "https://wa.me/${CatalogRepository.WA_NUMBER}?text=${Uri.encode(message)}"
    }

    fun buildCartWhatsAppUrl(): String {
        val items = uiState.value.cartItems
        if (items.isEmpty()) return CatalogRepository.URL_WHATSAPP
        val lines = items.mapIndexed { index, item ->
            "${index + 1}. ${item.title} (${item.qty}x) - ${item.price}"
        }
        val total = formatRupiah(uiState.value.cartTotalAmount)
        val message = "Halo, saya mau pesan:\n${lines.joinToString("\n")}\n\nTotal: $total"
        return "https://wa.me/${CatalogRepository.WA_NUMBER}?text=${Uri.encode(message)}"
    }
}
