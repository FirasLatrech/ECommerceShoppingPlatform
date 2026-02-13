package com.yourname.ecommerce.servlet;

import com.yourname.ecommerce.dto.CartSession;
import com.yourname.ecommerce.exception.ResourceNotFoundException;
import com.yourname.ecommerce.model.Product;
import com.yourname.ecommerce.service.CartService;
import com.yourname.ecommerce.service.ProductService;
import com.yourname.ecommerce.service.ReviewService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/product")
public class ProductDetailServlet extends HttpServlet {

    private final ProductService productService = new ProductService();
    private final ReviewService reviewService = new ReviewService();
    private final CartService cartService = new CartService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Long productId = parseLong(request.getParameter("id"));
        if (productId == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Product id is required");
            return;
        }

        try {
            Product product = productService.getById(productId);
            CartSession cart = cartService.getOrCreateCart(request.getSession());

            request.setAttribute("cartItemsCount", cart.getTotalItems());
            request.setAttribute("product", product);
            request.setAttribute("reviews", reviewService.getByProductId(productId));
            request.getRequestDispatcher("/WEB-INF/views/product-detail.jsp").forward(request, response);
        } catch (ResourceNotFoundException exception) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, exception.getMessage());
        }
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
}
