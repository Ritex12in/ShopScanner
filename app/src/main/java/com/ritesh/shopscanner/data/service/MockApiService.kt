package com.ritesh.shopscanner.data.service

import com.ritesh.shopscanner.domain.model.Product
import kotlinx.coroutines.delay

object MockApiService {

    // Simulates network latency
    suspend fun fetchProducts(): List<Product> {
        delay(800)
        return MOCK_PRODUCTS
    }

    // Barcode → Product mapping (dummy)
    fun resolveBarcode(barcode: String): String? {
        return BARCODE_MAP[barcode]
    }

    private val MOCK_PRODUCTS = listOf(
        Product(id = 1, name = "Industrial Bolt M12", basePrice = 4.50,  moq = 100, unit = "pcs",  category = "Fasteners",   barcode = "8901234567890"),
        Product(id = 2, name = "Steel Nut M12",       basePrice = 2.00,  moq = 200, unit = "pcs",  category = "Fasteners",   barcode = "8901234567892"),
        Product(id = 3, name = "PVC Pipe 1-inch",     basePrice = 85.0,  moq = 10,  unit = "mtrs", category = "Pipes",       barcode = "8901234567894"),
        Product(id = 4, name = "Copper Wire 2.5mm",   basePrice = 320.0, moq = 5,   unit = "roll", category = "Electrical",  barcode = "8901234567896"),
        Product(id = 5, name = "Safety Gloves L",     basePrice = 55.0,  moq = 12,  unit = "pair", category = "Safety",      barcode = "8901234567891"),
        Product(id = 6, name = "Hard Hat Yellow",     basePrice = 180.0, moq = 6,   unit = "pcs",  category = "Safety",      barcode = "8901234567893"),
        Product(id = 7, name = "Welding Rod 3.15mm",  basePrice = 210.0, moq = 20,  unit = "kg",   category = "Welding",     barcode = "8901234567895"),
        Product(id = 8, name = "Hydraulic Oil 5L",    basePrice = 650.0, moq = 4,   unit = "can",  category = "Lubricants",  barcode = "8901234567897"),
    )

    private val BARCODE_MAP: Map<String, String> = MOCK_PRODUCTS.associate {
        it.barcode to it.name
    }
}