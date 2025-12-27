package com.example.zepto.service;

import com.example.zepto.model.DarkStore;

import java.util.List;

/**
 * @author kushalsheth
 * @since 27/12/25
 */
public interface DarkStoreService {
    public void createDarkStore(DarkStore darkStore);

    public void updateDarkStore(DarkStore darkStore);

    public void deleteDarkStore(DarkStore darkStore);

    public DarkStore getDarkStoreById(String id);

    public List<DarkStore> getAllDarkStores();

    public List<DarkStore> getNearByDarkStores(double lat, double lng);

    public void replenishDarkStore(DarkStore darkStore);

}
