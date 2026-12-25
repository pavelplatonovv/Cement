package org.example;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class TextResultWriter implements ResultWriter{
    private final Path path;

    public TextResultWriter(Path path) {
        this.path = path;
    }

    @Override
    public void write(Map<String, BigDecimal> totals) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Map.Entry<String, BigDecimal> entry : totals.entrySet()) {
            lines.add(entry.getKey() + " - " + entry.getValue().setScale(2, RoundingMode.HALF_UP).toPlainString());
        }
        Files.write(path, lines);
    }
}
