package com.example.zepto.model;

import java.util.HashMap;
import java.util.Map;

/**
 * @author kushalsheth
 * @since 27/12/25
 */
public class Inventory {
    private String id;
    private Map<String, Product> idVsProduct = new HashMap<>();

    public Inventory(String id, Map<String, Product> idVsProduct) {
        this.id = id;
        this.idVsProduct = idVsProduct;
    }

    public Inventory(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Map<String, Product> getIdVsProduct() {
        return idVsProduct;
    }

    public void setIdVsProduct(Map<String, Product> idVsProduct) {
        this.idVsProduct = idVsProduct;
    }
}
