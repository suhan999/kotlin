package com.example.c37c.repository

import android.content.Context
import android.net.Uri
import com.example.c37c.model.ProductModel
import com.google.firebase.database.*

class ProductRepositoryImpl : ProductRepository {
    private val database = FirebaseDatabase.getInstance()
    private val ref = database.reference.child("products")

    override fun addProduct(product: ProductModel, callback: (Boolean, String) -> Unit) {
        val id = ref.push().key ?: return callback(false, "Failed to generate ID")
        product.productId = id
        ref.child(id).setValue(product).addOnCompleteListener {
            if (it.isSuccessful) callback(true, "Product added successfully")
            else callback(false, it.exception?.message ?: "Failed to add product")
        }
    }

    override fun updateProduct(productId: String, data: MutableMap<String, Any?>, callback: (Boolean, String) -> Unit) {
        ref.child(productId).updateChildren(data).addOnCompleteListener {
            if (it.isSuccessful) callback(true, "Product updated successfully")
            else callback(false, it.exception?.message ?: "Update failed")
        }
    }

    override fun deleteProduct(productId: String, callback: (Boolean, String) -> Unit) {
        ref.child(productId).removeValue().addOnCompleteListener {
            if (it.isSuccessful) callback(true, "Product deleted successfully")
            else callback(false, it.exception?.message ?: "Delete failed")
        }
    }

    override fun getProductById(productId: String, callback: (ProductModel?, Boolean, String) -> Unit) {
        ref.child(productId).addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val product = snapshot.getValue(ProductModel::class.java)
                callback(product, product != null, if (product != null) "Success" else "Product not found")
            }
            override fun onCancelled(error: DatabaseError) {
                callback(null, false, error.message)
            }
        })
    }

    override fun getAllProducts(callback: (List<ProductModel>?, Boolean, String) -> Unit) {
        ref.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val products = snapshot.children.mapNotNull { it.getValue(ProductModel::class.java) }
                callback(products, true, "Success")
            }
            override fun onCancelled(error: DatabaseError) {
                callback(null, false, error.message)
            }
        })
    }

    override fun uploadImage(context: Context, imageUri: Uri, callback: (String?) -> Unit) {
        // TODO: Implement Cloudinary or Firebase Storage upload if needed
        callback(null)
    }
}
