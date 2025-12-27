package com.example.zepto.service;

import com.example.zepto.model.Cart;
import com.example.zepto.model.User;

/**
 * @author kushalsheth
 * @since 27/12/25
 */
public interface OrderService {
    public void doOrder(User user, Cart cart);
}
