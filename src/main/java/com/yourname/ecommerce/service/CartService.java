package com.yourname.ecommerce.service;

import com.yourname.ecommerce.dto.CartLine;
import com.yourname.ecommerce.dto.CartSession;
import com.yourname.ecommerce.exception.ValidationException;
import com.yourname.ecommerce.model.Product;
import jakarta.servlet.http.HttpSession;

import java.util.List;

public class CartService {

    private static final String CART_SESSION_KEY = "SHOPPING_CART";
    private final ProductService productService = new ProductService();

    public CartSession getOrCreateCart(HttpSession session) {
        Object existing = session.getAttribute(CART_SESSION_KEY);
        if (existing instanceof CartSession) {
            return (CartSession) existing;
        }
        CartSession cart = new CartSession();
        session.setAttribute(CART_SESSION_KEY, cart);
        return cart;
    }

    public CartSession addItem(HttpSession session, Long productId, int quantity) {
        if (productId == null || productId <= 0) {
            throw new ValidationException("Product id is required");
        }
        if (quantity <= 0) {
            throw new ValidationException("Quantity must be greater than zero");
        }

        CartSession cart = getOrCreateCart(session);
        Product product = productService.getById(productId);
        int existingQuantity = cart.getQuantityForProduct(productId);
        int requestedQuantity = existingQuantity + quantity;
        if (requestedQuantity > product.getStock()) {
            throw new ValidationException("Requested quantity exceeds available stock");
        }

        cart.addItem(product.getId(), product.getName(), product.getImageUrl(), product.getPrice(), quantity);
        return cart;
    }

    public CartSession updateItemQuantity(HttpSession session, Long productId, int quantity) {
        if (productId == null || productId <= 0) {
            throw new ValidationException("Product id is required");
        }
        CartSession cart = getOrCreateCart(session);
        if (quantity <= 0) {
            cart.removeItem(productId);
            return cart;
        }

        Product product = productService.getById(productId);
        if (quantity > product.getStock()) {
            throw new ValidationException("Requested quantity exceeds available stock");
        }

        cart.updateQuantity(productId, quantity);
        return cart;
    }

    public CartSession removeItem(HttpSession session, Long productId) {
        if (productId == null || productId <= 0) {
            throw new ValidationException("Product id is required");
        }
        CartSession cart = getOrCreateCart(session);
        cart.removeItem(productId);
        return cart;
    }

    public void clear(HttpSession session) {
        CartSession cart = getOrCreateCart(session);
        cart.clear();
    }

    public List<CartLine> getItems(HttpSession session) {
        return getOrCreateCart(session).getItems();
    }
}
