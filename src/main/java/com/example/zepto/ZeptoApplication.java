package com.example.zepto;

import com.example.zepto.model.*;
import com.example.zepto.service.*;
import com.example.zepto.service.strategy.ReplenishStrategyType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Arrays;
import java.util.Map;

@SpringBootApplication
public class ZeptoApplication {
	private static DarkStoreServiceImpl darkStoreService = new DarkStoreServiceImpl();

	private static OrderServiceImpl orderService = new OrderServiceImpl();

	public static void main(String[] args) {
		Inventory inventory1 = getInventory();
		DarkStore darkStore1 = new DarkStore("darkStore1", "Anand, GJ store", 109.0, 108.3, inventory1, ReplenishStrategyType.WEEKLY);
		darkStoreService.createDarkStore(darkStore1);

		prepareUserCartAndOrder();
	}

	private static void prepareUserCartAndOrder() {
		DarkStore darkStore = darkStoreService.getNearByDarkStores(102, 102).get(0);
		Inventory inventory = darkStore.getInventory();
		Map<String, Product> idVsAvailableProduct = inventory.getIdVsProduct();

		Cart cart = new Cart("userId1", Arrays.asList(new Cart.ProductDto("prod1", 3)));
		User user = new User("userId1", "Kushal", 102, 10, cart);

		orderService.doOrder(user, cart);
	}

	private static Inventory getInventory() {
		AbstractInventoryService inventoryService = new InMemoryInventoryServiceImpl();

		Product product1 = new Product("prod1", "darkStore1", 10, "Amul Dark Chocolate", 180);
		Product product2 = new Product("prod2", "darkStore1", 5, "Amul Butter", 130);
		Product product3 = new Product("prod3", "darkStore1", 15, "Amul Gold Milk", 130);

		inventoryService.addProduct("darkStore1", product1);
		inventoryService.addProduct("darkStore1", product2);
		Inventory inventory = inventoryService.addProduct("darkStore1", product3);
		return inventory;
	}

}
