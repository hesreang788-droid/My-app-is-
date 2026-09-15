package com.example.data

import com.example.model.FoodCategory
import com.example.model.FoodProduct
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

object FirebaseProductRepository {
    private val firestore = FirebaseFirestore.getInstance()
    private val productsCollection = firestore.collection("products")

    /**
     * Listens to live product catalog and stock changes from Cloud Firestore
     */
    fun getProductsFlow(): Flow<List<FoodProduct>> = callbackFlow {
        val listener = productsCollection.addSnapshotListener { snapshot, error ->
            if (error != null) {
                // If offline or Firestore error, emit local data
                trySend(ArdbData.foodProducts)
                return@addSnapshotListener
            }

            if (snapshot == null || snapshot.isEmpty) {
                trySend(ArdbData.foodProducts)
                return@addSnapshotListener
            }

            val products = snapshot.documents.mapNotNull { doc ->
                try {
                    val id = doc.getLong("id")?.toInt() ?: (doc.id.toIntOrNull() ?: 0)
                    val baseProduct = ArdbData.foodProducts.find { it.id == id }

                    val catStr = doc.getString("category") ?: baseProduct?.category?.name ?: "VEGETABLE"
                    val category = try {
                        FoodCategory.valueOf(catStr)
                    } catch (e: Exception) {
                        baseProduct?.category ?: FoodCategory.VEGETABLE
                    }

                    FoodProduct(
                        id = id,
                        nameKhmer = doc.getString("nameKhmer") ?: baseProduct?.nameKhmer ?: "",
                        nameEnglish = doc.getString("nameEnglish") ?: baseProduct?.nameEnglish ?: "",
                        category = category,
                        priceKhr = doc.getLong("priceKhr")?.toInt() ?: baseProduct?.priceKhr ?: 0,
                        unit = doc.getString("unit") ?: baseProduct?.unit ?: "kg",
                        farmSourceKhmer = doc.getString("farmSourceKhmer") ?: baseProduct?.farmSourceKhmer ?: "",
                        isCamGapOrOrganic = doc.getBoolean("isCamGapOrOrganic") ?: baseProduct?.isCamGapOrOrganic ?: true,
                        inStock = doc.getBoolean("inStock") ?: baseProduct?.inStock ?: true,
                        rating = doc.getDouble("rating") ?: baseProduct?.rating ?: 4.9,
                        reviewCount = doc.getLong("reviewCount")?.toInt() ?: baseProduct?.reviewCount ?: 38,
                        descriptionKhmer = doc.getString("descriptionKhmer") ?: baseProduct?.descriptionKhmer ?: "",
                        officialMarketRefPriceKhr = doc.getLong("officialMarketRefPriceKhr")?.toInt() ?: baseProduct?.officialMarketRefPriceKhr,
                        nutritionHighlights = doc.getString("nutritionHighlights") ?: baseProduct?.nutritionHighlights ?: "ស្រស់ធម្មជាតិ ១០០% គ្មានគីមីរក្សាទុក",
                        minQty = doc.getLong("minQty")?.toInt() ?: baseProduct?.minQty ?: 1,
                        imageRes = baseProduct?.imageRes,
                        customImageRes = baseProduct?.customImageRes,
                        subCategory = doc.getString("subCategory") ?: baseProduct?.subCategory ?: "",
                        packageSpec = doc.getString("packageSpec") ?: baseProduct?.packageSpec ?: "",
                        isWholesaleCase = doc.getBoolean("isWholesaleCase") ?: baseProduct?.isWholesaleCase ?: false,
                        caseUnits = doc.getLong("caseUnits")?.toInt() ?: baseProduct?.caseUnits ?: 1,
                        brandBadge = doc.getString("brandBadge") ?: baseProduct?.brandBadge ?: "C&H"
                    )
                } catch (e: Exception) {
                    null
                }
            }

            trySend(if (products.isNotEmpty()) products else ArdbData.foodProducts)
        }

        awaitClose { listener.remove() }
    }

    /**
     * One-time seeder function to upload your 140+ catalog items to Firestore
     */
    fun seedInitialCatalog() {
        try {
            productsCollection.limit(1).get().addOnSuccessListener { snapshot ->
                if (snapshot == null || snapshot.isEmpty) {
                    ArdbData.foodProducts.forEach { product ->
                        productsCollection.document(product.id.toString()).set(
                            mapOf(
                                "id" to product.id,
                                "nameKhmer" to product.nameKhmer,
                                "nameEnglish" to product.nameEnglish,
                                "category" to product.category.name,
                                "priceKhr" to product.priceKhr,
                                "unit" to product.unit,
                                "farmSourceKhmer" to product.farmSourceKhmer,
                                "isCamGapOrOrganic" to product.isCamGapOrOrganic,
                                "inStock" to product.inStock,
                                "descriptionKhmer" to product.descriptionKhmer,
                                "subCategory" to product.subCategory,
                                "packageSpec" to product.packageSpec,
                                "isWholesaleCase" to product.isWholesaleCase,
                                "caseUnits" to product.caseUnits,
                                "brandBadge" to product.brandBadge
                            )
                        )
                    }
                }
            }
        } catch (e: Exception) {
            // Graceful error handling
        }
    }
}
