package org.example;

import java.math.BigDecimal;
import java.util.*;

public class OrderCalculator {
    private final BigDecimal pricePerKilogram;
    private final DiscountPolicy discountPolicy;

    public OrderCalculator(BigDecimal pricePerKilogram, DiscountPolicy discountPolicy) {
        this.pricePerKilogram = pricePerKilogram;
        this.discountPolicy = discountPolicy;
    }
    public Map<String, BigDecimal> calculate(List<Order> orders) {
        List<Order> sortedOrders = new ArrayList<>(orders);
        sortedOrders.sort(Comparator.comparing(Order::getTime));
        Map<String, BigDecimal> totals = new LinkedHashMap<>();
        for (int i = 0; i < sortedOrders.size(); i++) {
            Order order = sortedOrders.get(i);
            BigDecimal discount = discountPolicy.getDiscount(i);
            BigDecimal fullPrice = pricePerKilogram.multiply(BigDecimal.valueOf(order.getKilograms()));
            BigDecimal finalPrice = fullPrice.multiply(BigDecimal.ONE.subtract(discount));
            totals.merge(order.getCompany(), finalPrice, BigDecimal::add);
        }
return totals;

    }

}
