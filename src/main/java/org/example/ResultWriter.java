package org.example;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Map;

public interface ResultWriter {
    void write(Map<String, BigDecimal> totals) throws IOException;
}
