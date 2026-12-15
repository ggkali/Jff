package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.CartItem
import com.example.model.ThemePreference
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

private val Context.devMartDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "devmart_prefs"
)

class PreferencesStorage(private val context: Context) {

    private object Keys {
        val THEME = stringPreferencesKey("catalog_theme")
        val CART_JSON = stringPreferencesKey("devmart_cart")
    }

    val themePreference: Flow<ThemePreference> = context.devMartDataStore.data.map { prefs ->
        when (prefs[Keys.THEME]) {
            "light" -> ThemePreference.LIGHT
            "dark" -> ThemePreference.DARK
            else -> ThemePreference.SYSTEM
        }
    }

    val cartItems: Flow<List<CartItem>> = context.devMartDataStore.data.map { prefs ->
        parseCartJson(prefs[Keys.CART_JSON])
    }

    suspend fun setThemePreference(preference: ThemePreference) {
        context.devMartDataStore.edit { prefs ->
            prefs[Keys.THEME] = when (preference) {
                ThemePreference.LIGHT -> "light"
                ThemePreference.DARK -> "dark"
                ThemePreference.SYSTEM -> "system"
            }
        }
    }

    suspend fun saveCartItems(items: List<CartItem>) {
        context.devMartDataStore.edit { prefs ->
            prefs[Keys.CART_JSON] = encodeCartJson(items)
        }
    }

    private fun parseCartJson(raw: String?): List<CartItem> {
        if (raw.isNullOrBlank()) return emptyList()
        return runCatching {
            val array = JSONArray(raw)
            buildList {
                for (i in 0 until array.length()) {
                    val obj = array.optJSONObject(i) ?: continue
                    val id = obj.optString("id")
                    if (id.isNotBlank()) {
                        add(
                            CartItem(
                                id = id,
                                title = obj.optString("title"),
                                price = obj.optString("price"),
                                image = obj.optString("image"),
                                qty = obj.optInt("qty", 1).coerceAtLeast(1)
                            )
                        )
                    }
                }
            }
        }.getOrDefault(emptyList())
    }

    private fun encodeCartJson(items: List<CartItem>): String {
        val array = JSONArray()
        items.forEach { item ->
            val obj = JSONObject()
                .put("id", item.id)
                .put("title", item.title)
                .put("price", item.price)
                .put("image", item.image)
                .put("qty", item.qty)
            array.put(obj)
        }
        return array.toString()
    }
}
