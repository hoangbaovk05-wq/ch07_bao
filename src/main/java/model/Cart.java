package model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Cart implements Serializable {
    private final List<LineItem> items = new ArrayList<>();

    public List<LineItem> getItems() {
        return List.copyOf(items);
    }

    public int getQuantity(String code) {
        for (LineItem item : items) {
            if (item.getProduct().getCode().equals(code)) {
                return item.getQuantity();
            }
        }
        return 0;
    }

    public void addItem(LineItem item) {
        String code = item.getProduct().getCode();
        for (int index = 0; index < items.size(); index++) {
            if (items.get(index).getProduct().getCode().equals(code)) {
                items.set(index, item);
                return;
            }
        }
        items.add(item);
    }

    public void removeItem(LineItem item) {
        items.removeIf(line -> line.getProduct().getCode().equals(item.getProduct().getCode()));
    }

    public Cart snapshot() {
        Cart copy = new Cart();
        copy.items.addAll(items);
        return copy;
    }

    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (LineItem item : items) {
            total = total.add(item.getTotal());
        }
        return total;
    }

    public String getTotalCurrencyFormat() {
        return NumberFormat.getCurrencyInstance(Locale.US).format(getTotal());
    }
}
