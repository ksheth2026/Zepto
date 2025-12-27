package com.example.zepto.service;

import com.example.zepto.model.Inventory;
import com.example.zepto.model.Product;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author kushalsheth
 * @since 27/12/25
 */
public class InMemoryInventoryServiceImpl implements AbstractInventoryService {
    Map<String, Inventory> darkStoreIdVsInventory = new HashMap<>();


    @Override
    public Inventory addProduct(String darkStoreId, Product product) {
        Inventory inventory = darkStoreIdVsInventory.get(darkStoreId) != null ? darkStoreIdVsInventory.get(darkStoreId) : new Inventory(darkStoreId);
        Map<String, Product> idVsProduct = inventory.getIdVsProduct();

        idVsProduct.put(product.getId(), product);
        darkStoreIdVsInventory.put(darkStoreId, inventory);
        return inventory;
    }

    @Override
    public Inventory removeProduct(String darkStoreId, Product product) {
        Inventory inventory = darkStoreIdVsInventory.get(darkStoreId) != null ? darkStoreIdVsInventory.get(darkStoreId) : new Inventory(darkStoreId);
        Map<String, Product> idVsProduct = inventory.getIdVsProduct();
        idVsProduct.remove(product.getId());
        darkStoreIdVsInventory.put(darkStoreId, inventory);
        return inventory;
    }

    @Override
    public List<Product> getProducts(String darkStoreId) {
        Inventory inventory = darkStoreIdVsInventory.get(darkStoreId) != null ? darkStoreIdVsInventory.get(darkStoreId) : new Inventory(darkStoreId);
        Map<String, Product> idVsProduct = inventory.getIdVsProduct();
        darkStoreIdVsInventory.put(darkStoreId, inventory);
        return List.copyOf(idVsProduct.values());
    }

    @Override
    public boolean isProductAvailable(String darkStoreId, String productId) {
        Inventory inventory = darkStoreIdVsInventory.get(darkStoreId);
        if(inventory == null) {
            return false;
        }

        Map<String, Product> idVsProduct = inventory.getIdVsProduct();
        return idVsProduct.containsKey(productId);
    }

    @Override
    public Product getProduct(String darkStoreId, String productId) {
        Inventory inventory = darkStoreIdVsInventory.get(darkStoreId);
        if(inventory == null) {
            return null;
        }
        Map<String, Product> idVsProduct = inventory.getIdVsProduct();
        return idVsProduct.get(productId);
    }

    @Override
    public void updateProduct(String darkStoreId, Product product) {
        Inventory inventory = darkStoreIdVsInventory.get(darkStoreId);
        if(inventory == null) {
            return;
        }

        Map<String, Product> idVsProduct = inventory.getIdVsProduct();
        idVsProduct.put(product.getId(), product);
        darkStoreIdVsInventory.put(darkStoreId, inventory);
    }
}
