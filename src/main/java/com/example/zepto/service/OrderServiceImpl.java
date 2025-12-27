package com.example.zepto.service;

import com.example.zepto.model.Cart;
import com.example.zepto.model.User;

/**
 * @author kushalsheth
 * @since 27/12/25
 */
public class OrderServiceImpl implements OrderService {

    @Override
    public void doOrder(User user, Cart cart) {
//        ordering logic...
//        steps:
//        1. get dark stores based on user's  lat and lng
//        2. iterate over dark stores and check the stock and if stock is not there break or else continue
//        3. here only we can write a logic for multiple delivery partners.
//        4. since this is purely business logic, i'm not going to write it
    }
}
