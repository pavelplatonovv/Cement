package org.example;

import java.time.LocalDateTime;

public class Order {
   private final LocalDateTime time;
   private final String company;
   private final int kilograms;

    public Order(LocalDateTime time, String company, int kilograms) {
        this.time = time;
        this.company = company;
        this.kilograms = kilograms;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public String getCompany() {
        return company;
    }

    public int getKilograms() {
        return kilograms;
    }
}
