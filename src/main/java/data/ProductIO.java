package data;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import model.Product;

public class ProductIO {
    public static Product getProduct(String code, String filepath) {
        for (Product product : getProducts(filepath)) {
            if (product.getCode().equals(code)) {
                return product;
            }
        }
        return null;
    }

    public static List<Product> getProducts(String filepath) {
        List<Product> products = new ArrayList<>();
        try {
            for (String line : Files.readAllLines(Path.of(filepath))) {
                if (line.isBlank()) {
                    continue;
                }
                String[] columns = line.split("\\|");
                products.add(new Product(columns[0].trim(), columns[1].trim(),
                        new BigDecimal(columns[2].trim())));
            }
        } catch (IOException e) {
            throw new IllegalStateException("Could not read the CD catalog.", e);
        }
        return products;
    }
}
