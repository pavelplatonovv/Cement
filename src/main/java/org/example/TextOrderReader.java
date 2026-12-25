package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.time.LocalDateTime;

public class TextOrderReader implements OrderReader {
       private final Path path;

       public TextOrderReader(Path path) {
           this.path = path;
       }


       @Override
       public List<Order> read() throws IOException {
           List<String> lines = Files.readAllLines(path);
           List<Order> orders = new ArrayList<>();
           for (String line : lines) {
               String[] parts = line.split("\\|");
               LocalDateTime time = LocalDateTime.parse(parts[0]);
               String company = parts[1];
               int kilograms = Integer.parseInt(parts[2]);
               orders.add(new Order(time, company, kilograms));
           }
           return orders;
       }
   }
