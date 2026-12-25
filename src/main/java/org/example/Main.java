package org.example;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class Main {
   public static void main(String[] args) throws IOException{
       OrderReader reader = new TextOrderReader(Path.of("discount_day.txt"));
       List<Order> orders = reader.read();
       System.out.println(orders.size());
       DiscountPolicy discountPolicy = new DecreasingDiscountPolicy(new BigDecimal("0.50"), new BigDecimal("0.05"));
       System.out.println(discountPolicy.getDiscount(0));
       System.out.println(discountPolicy.getDiscount(1));
       System.out.println(discountPolicy.getDiscount(12));
       OrderCalculator calculator = new OrderCalculator(new BigDecimal("10.00"), discountPolicy);
       Map<String, BigDecimal> totals = calculator.calculate(orders);
       System.out.println(totals);
       ResultWriter writer = new TextResultWriter(Path.of("result.txt"));
       writer.write(totals);
   }
}