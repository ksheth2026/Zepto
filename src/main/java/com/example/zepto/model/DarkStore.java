package com.example.zepto.model;

import com.example.zepto.service.AbstractInventoryService;
import com.example.zepto.service.strategy.ReplenishStrategyType;
import org.springframework.context.annotation.Bean;

/**
 * @author kushalsheth
 * @since 27/12/25
 */
public class DarkStore {
    private String id;
    private String name;
    private double lat;
    private double lng;
    private Inventory inventory;
    private ReplenishStrategyType replenishStrategyType;

    public DarkStore() {}

    public DarkStore(String id, String name, double lat, double lng, Inventory inventory, ReplenishStrategyType replenishStrategyType) {
        this.id = id;
        this.name = name;
        this.lat = lat;
        this.lng = lng;
        this.inventory = inventory;
        this.replenishStrategyType = replenishStrategyType;
    }

    public ReplenishStrategyType getReplenishStrategyType() {
        return replenishStrategyType;
    }

    public void setReplenishStrategyType(ReplenishStrategyType replenishStrategyType) {
        this.replenishStrategyType = replenishStrategyType;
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

    public double getLat() {
        return lat;
    }

    public void setLat(double lat) {
        this.lat = lat;
    }

    public double getLng() {
        return lng;
    }

    public void setLng(double lng) {
        this.lng = lng;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    @Override
    public String toString() {
        return "DarkStore{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", lat=" + lat +
                ", lng=" + lng +
                ", inventory=" + inventory +
                ", replenishStrategyType=" + replenishStrategyType +
                '}';
    }
}
