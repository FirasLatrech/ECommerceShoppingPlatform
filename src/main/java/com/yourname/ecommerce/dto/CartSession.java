package com.yourname.ecommerce.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CartSession implements Serializable {

    private final Map<Long, CartLine> lines = new LinkedHashMap<>();

    public void addItem(Long productId, String productName, String imageUrl, double unitPrice, int quantity) {
        CartLine existingLine = lines.get(productId);
        if (existingLine == null) {
            lines.put(productId, new CartLine(productId, productName, imageUrl, unitPrice, quantity));
        } else {
            existingLine.setQuantity(existingLine.getQuantity() + quantity);
        }
    }

    public void updateQuantity(Long productId, int quantity) {
        CartLine line = lines.get(productId);
        if (line == null) {
            return;
        }
        if (quantity <= 0) {
            lines.remove(productId);
            return;
        }
        line.setQuantity(quantity);
    }

    public void removeItem(Long productId) {
        lines.remove(productId);
    }

    public void clear() {
        lines.clear();
    }

    public int getQuantityForProduct(Long productId) {
        CartLine line = lines.get(productId);
        return line == null ? 0 : line.getQuantity();
    }

    public List<CartLine> getItems() {
        return new ArrayList<>(lines.values());
    }

    public int getTotalItems() {
        int total = 0;
        for (CartLine line : lines.values()) {
            total += line.getQuantity();
        }
        return total;
    }

    public double getTotalAmount() {
        double total = 0;
        for (CartLine line : lines.values()) {
            total += line.getLineTotal();
        }
        return total;
    }

    public boolean isEmpty() {
        return lines.isEmpty();
    }
}
