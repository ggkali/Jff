package com.example.data

import com.example.model.Category
import com.example.model.GamePortal
import com.example.model.Product

object CatalogRepository {
    const val WA_NUMBER = "6283149300093"
    const val ITEMS_PER_PAGE = 8

    const val URL_WHATSAPP = "https://wa.me/6283149300093"
    const val URL_INSTAGRAM = "https://instagram.com/username_anda"
    const val URL_TIKTOK = "https://tiktok.com/@username_anda"

    val banners: List<String> = listOf(
        "https://placehold.co/900x200/2b2d42/ffffff.png?text=PROMO+SPESIAL+HARI+INI",
        "https://placehold.co/900x200/ef233c/ffffff.png?text=KOLEKSI+TERBARU+2026",
        "https://placehold.co/900x200/0077b6/ffffff.png?text=GRATIS+ONGKIR+SELURUH+INDONESIA"
    )

    val bannerFallbacks: List<Pair<String, String>> = listOf(
        "PROMO SPESIAL HARI INI" to "Penawaran terbaik pilihan DevMartZone",
        "KOLEKSI TERBARU 2026" to "E-book & produk digital pilihan",
        "GRATIS ONGKIR SELURUH INDONESIA" to "Pesan cepat langsung via WhatsApp"
    )

    val categories: List<Category> = listOf(
        Category("all", "Semua"),
        Category("contoh1", "contoh1"),
        Category("contoh2", "contoh2"),
        Category("contoh3", "contoh3"),
        Category("contoh4", "contoh4"),
        Category("e-book", "e-book"),
        Category("contoh6", "contoh6"),
        Category("contoh7", "contoh7"),
        Category("contoh8", "contoh8"),
        Category("contoh9", "contoh9"),
        Category("contoh10", "contoh10"),
        Category("contoh11", "contoh11")
    )

    val games: List<GamePortal> = listOf(
        GamePortal(
            title = "Poki",
            image = "https://www.image2url.com/r2/default/images/1796308401634-3bb239a7-845f-4f11-a91e-eea91b410b49.jpg",
            url = "https://poki.com/id"
        ),
        GamePortal(
            title = "Games.co.id",
            image = "https://www.image2url.com/r2/default/images/1796841284084-ba109e08-e6b0-480a-8e20-700bc9bb7fbb.jpg",
            url = "https://www.games.co.id/permainan/game-gratis"
        ),
        GamePortal(
            title = "MSN Play",
            image = "https://www.image2url.com/r2/default/images/1796841592844-da56faf3-7fb0-4a52-a9e6-f719323be858.jpg",
            url = "https://www.msn.com/id-id/play?cvid=25b51fc99f0741c5b9fa5a00128c94d9&ei=18"
        ),
        GamePortal(
            title = "Blipzi",
            image = "https://www.image2url.com/r2/default/images/1796840504288-fd7b9c8d-bdf7-49e6-b079-f657fe89508c.jpg",
            url = "https://www.blipzi.com/id/"
        )
    )

    val products: List<Product> = listOf(
        Product(
            id = "1",
            title = "DARK PSYCHOLOGY",
            category = "e-book",
            price = "Rp 15.000",
            desc = "buku ini berbentuk pdf bukan berbentuk buku kertas minat hubungi admin",
            images = listOf(
                "https://www.image2url.com/r2/default/images/1797003411195-c88d2829-3b10-4065-b13b-832c30f53018.jpg"
            ),
            waMessage = "Halo, saya mau pesan Produk DARK PSYCHOLOGY"
        ),
        Product(
            id = "2",
            title = "PSYCHOLOGY SECRETS",
            category = "e-book",
            price = "Rp 15.000",
            desc = "buku ini berbentuk pdf bukan berbentuk buku kertas minat hubungi admin",
            images = listOf(
                "https://www.image2url.com/r2/default/images/1797005536700-d650846c-b167-4950-96c3-ce4d10931692.jpg"
            ),
            waMessage = "Halo, saya mau pesan Produk PSYCHOLOGY SECRETS"
        ),
        Product(
            id = "3",
            title = "THE CANDLESTICK TRADING BIBLE",
            category = "e-book",
            price = "Rp 20.000",
            desc = "buku ini berbentuk pdf bukan berbentuk buku kertas minat hubungi admin",
            images = listOf(
                "https://www.image2url.com/r2/default/images/1797007307912-95f99bbf-ad6c-47fd-b50a-692e06d5506e.jpg"
            ),
            waMessage = "Halo, saya mau pesan Produk THE CANDLESTICK TRADING BIBLE"
        ),
        Product(
            id = "4",
            title = "SENI MERAYU WANITA",
            category = "e-book",
            price = "Rp 15.000",
            desc = "buku ini berbentuk pdf bukan berbentuk buku kertas minat hubungi admin",
            images = listOf(
                "https://www.image2url.com/r2/default/images/1797018190564-50e5d2a4-5368-4da1-bdd3-d9b222c62bec.jpg"
            ),
            waMessage = "Halo, saya mau pesan Produk SENI MERAYU WANITA"
        ),
        Product(
            id = "5",
            title = "SENI MEMBACA PIKIRAN",
            category = "e-book",
            price = "Rp 10.000",
            desc = "buku ini berbentuk pdf bukan berbentuk buku kertas minat hubungi admin",
            images = listOf(
                "https://www.image2url.com/r2/default/images/1797097423206-c1043860-b2f0-4649-b91b-c4a57998f360.jpg"
            ),
            waMessage = "Halo, saya mau pesan Produk SENI MEMBACA PIKIRAN"
        ),
        Product(
            id = "6",
            title = "MONSTER CANDLESTIK",
            category = "e-book",
            price = "Rp 15.000",
            desc = "buku ini berbentuk pdf bukan berbentuk buku kertas minat hubungi admin",
            images = listOf(
                "https://www.image2url.com/r2/default/images/1797098756720-9df40f3b-6ab6-48b9-a07a-d3b7c3455552.jpg"
            ),
            waMessage = "Halo, saya mau pesan Produk MONSTER CANDLESTIK"
        ),
        Product(
            id = "7",
            title = "Produk Contoh 7",
            category = "e-book",
            price = "Rp 70.000",
            desc = "Deskripsi produk contoh 7.",
            images = listOf(
                "https://placehold.co/400x300/ef4444/ffffff.png?text=Produk+7",
                "https://placehold.co/800x500/dc2626/ffffff.png?text=Produk+7+Detail"
            ),
            waMessage = "Halo, saya mau pesan Produk Contoh 7"
        ),
        Product(
            id = "8",
            title = "Produk Contoh 8",
            category = "e-book",
            price = "Rp 80.000",
            desc = "Deskripsi produk contoh 8.",
            images = listOf(
                "https://placehold.co/400x300/14b8a6/ffffff.png?text=Produk+8",
                "https://placehold.co/800x500/0d9488/ffffff.png?text=Produk+8+Detail"
            ),
            waMessage = "Halo, saya mau pesan Produk Contoh 8"
        ),
        Product(
            id = "9",
            title = "Produk Contoh 9",
            category = "e-book",
            price = "Rp 90.000",
            desc = "Deskripsi produk contoh 9.",
            images = listOf(
                "https://placehold.co/400x300/f97316/ffffff.png?text=Produk+9",
                "https://placehold.co/800x500/ea580c/ffffff.png?text=Produk+9+Detail"
            ),
            waMessage = "Halo, saya mau pesan Produk Contoh 9"
        ),
        Product(
            id = "10",
            title = "Produk Contoh 10",
            category = "contoh5",
            price = "Rp 100.000",
            desc = "Deskripsi produk contoh 10.",
            images = listOf(
                "https://placehold.co/400x300/6366f1/ffffff.png?text=Produk+10",
                "https://placehold.co/800x500/4f46e5/ffffff.png?text=Produk+10+Detail"
            ),
            waMessage = "Halo, saya mau pesan Produk Contoh 10"
        )
    )

    fun findProductById(id: String): Product? = products.firstOrNull { it.id == id }
}
