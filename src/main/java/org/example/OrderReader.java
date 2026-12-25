package org.example;

import java.io.IOException;
import java.util.List;

public interface OrderReader {
   List<Order> read() throws IOException;
}
