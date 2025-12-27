package com.example.zepto.service.strategy;

/**
 * @author kushalsheth
 * @since 27/12/25
 */
public class WeeklyReplenishStrategy implements ReplenishStrategy{
    @Override
    public void replenish() {
        System.out.println("weekly replenishing strategy");
    }
}
