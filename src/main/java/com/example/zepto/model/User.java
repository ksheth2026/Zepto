package com.example.zepto.model;

/**
 * @author kushalsheth
 * @since 27/12/25
 */
public class User {
    private String id;
    private String name;
    private double lat;

    private double lng;

    private Cart cart;

    public User() {}

    public User(String id, String name, double lat, double lng, Cart cart) {
        this.id = id;
        this.name = name;
        this.lat = lat;
        this.lng = lng;
        this.cart = cart;
    }

    public double getLng() {
        return lng;
    }

    public void setLng(double lng) {
        this.lng = lng;
    }

    public double getLat() {
        return lat;
    }

    public void setLat(double lat) {
        this.lat = lat;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Cart getCart() {
        return cart;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }
}
