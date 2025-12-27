package com.example.zepto.service;

import com.example.zepto.model.DarkStore;
import com.example.zepto.service.strategy.ReplenishStrategyType;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author kushalsheth
 * @since 27/12/25
 */
@Service
public class DarkStoreServiceImpl implements DarkStoreService {
//    We are creating in-memory dark store service, but in real world we'll call it's repo and save it into the dbs
    Map<String, DarkStore> idVsDarkStores = new HashMap<>();
    @Override
    public void createDarkStore(DarkStore darkStore) {
        idVsDarkStores.put(darkStore.getId(), darkStore);
    }

    @Override
    public void updateDarkStore(DarkStore darkStore) {
        idVsDarkStores.replace(darkStore.getId(), darkStore);
    }

    @Override
    public void deleteDarkStore(DarkStore darkStore) {
        idVsDarkStores.remove(darkStore.getId());
    }

    @Override
    public DarkStore getDarkStoreById(String id) {
        return idVsDarkStores.get(id);
    }

    @Override
    public List<DarkStore> getAllDarkStores() {
        return List.copyOf(idVsDarkStores.values());
    }

    @Override
    public List<DarkStore> getNearByDarkStores(double lat, double lng) {
//        just returning all the dark stores, we can add logic of finding it but let's make it simple
        return List.copyOf(idVsDarkStores.values());
    }

    @Override
    public void replenishDarkStore(DarkStore darkStore) {
        ReplenishStrategyType replenishStrategyType = darkStore.getReplenishStrategyType();
        System.out.println("ReplenishStrategyType: " + replenishStrategyType + " For DarkStore: " + darkStore);
    }
}
