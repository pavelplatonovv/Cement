package org.example;

import java.math.BigDecimal;

public interface DiscountPolicy {
   BigDecimal getDiscount(int orderIndex);
}
