package com.example.zepto.service;

import com.example.zepto.model.Inventory;
import com.example.zepto.model.Product;

import java.util.List;

/**
 * @author kushalsheth
 * @since 27/12/25
 */
public interface AbstractInventoryService {
    public Inventory addProduct(String darkStoreId, Product product);
    public Inventory removeProduct(String darkStoreId, Product product);
    public List<Product> getProducts(String darkStoreId);
    public boolean isProductAvailable(String darkStoreId, String productId);
    public Product getProduct(String darkStoreId, String productId);
    public void updateProduct(String darkStoreId, Product product);
}
