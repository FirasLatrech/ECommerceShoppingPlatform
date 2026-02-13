package com.yourname.ecommerce.servlet;

import com.yourname.ecommerce.dto.CartSession;
import com.yourname.ecommerce.exception.ValidationException;
import com.yourname.ecommerce.service.CartService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    private final CartService cartService = new CartService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        CartSession cart = cartService.getOrCreateCart(request.getSession());
        request.setAttribute("cart", cart);
        request.getRequestDispatcher("/WEB-INF/views/cart.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String action = request.getParameter("action");
        Long productId = parseLong(request.getParameter("productId"));
        int quantity = parseInt(request.getParameter("quantity"), 1);

        try {
            if ("add".equalsIgnoreCase(action)) {
                if (productId == null) {
                    throw new ValidationException("Product id is required");
                }
                cartService.addItem(request.getSession(), productId, quantity);
            } else if ("update".equalsIgnoreCase(action)) {
                if (productId == null) {
                    throw new ValidationException("Product id is required");
                }
                cartService.updateItemQuantity(request.getSession(), productId, quantity);
            } else if ("remove".equalsIgnoreCase(action)) {
                if (productId == null) {
                    throw new ValidationException("Product id is required");
                }
                cartService.removeItem(request.getSession(), productId);
            } else {
                throw new ValidationException("Unknown cart action");
            }
            response.sendRedirect(request.getContextPath() + "/cart");
        } catch (ValidationException exception) {
            response.sendRedirect(request.getContextPath() + "/cart?error=" + encode(exception.getMessage()));
        }
    }

    private String encode(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8);
    }

    private Long parseLong(String value) {
        try {
            if (value == null || value.trim().isEmpty()) {
                return null;
            }
            return Long.parseLong(value);
        } catch (NumberFormatException exception) {
            return null;
        }
    }

    private int parseInt(String value, int defaultValue) {
        try {
            if (value == null || value.trim().isEmpty()) {
                return defaultValue;
            }
            return Integer.parseInt(value);
        } catch (NumberFormatException exception) {
            return defaultValue;
        }
    }
}
