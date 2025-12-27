package com.example.zepto.model;

import java.util.List;

/**
 * @author kushalsheth
 * @since 27/12/25
 */
public class Cart {
    private String id;
    private List<ProductDto> productList;

    public Cart(){}

    public Cart(String id, List<ProductDto> productList) {
        this.id = id;
        this.productList = productList;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<ProductDto> getProductList() {
        return productList;
    }

    public void setProductList(List<ProductDto> productList) {
        this.productList = productList;
    }

    public static class ProductDto {
        public String id;
        public int quantity;
        public ProductDto(String id, int quantity) {
            this.id = id;
            this.quantity = quantity;
        }
    }
}
