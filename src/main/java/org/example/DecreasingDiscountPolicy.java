package org.example;

import java.math.BigDecimal;

public class DecreasingDiscountPolicy implements DiscountPolicy {
    private final BigDecimal initialDiscount;
    private final BigDecimal step;

    public DecreasingDiscountPolicy(BigDecimal initialDiscount, BigDecimal step) {
        this.initialDiscount = initialDiscount;
        this.step = step;
    }

    @Override
    public BigDecimal getDiscount(int orderIndex) {
        BigDecimal reduction = step.multiply(BigDecimal.valueOf(orderIndex));
        BigDecimal discount = initialDiscount.subtract(reduction);
        return discount.max(BigDecimal.ZERO);
    }
}
