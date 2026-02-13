package com.yourname.ecommerce.servlet;

import com.yourname.ecommerce.dto.CartSession;
import com.yourname.ecommerce.dto.PaginatedResponse;
import com.yourname.ecommerce.model.Product;
import com.yourname.ecommerce.service.CartService;
import com.yourname.ecommerce.service.CategoryService;
import com.yourname.ecommerce.service.ProductService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/products")
public class ProductSearchServlet extends HttpServlet {

    private final ProductService productService = new ProductService();
    private final CategoryService categoryService = new CategoryService();
    private final CartService cartService = new CartService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String keyword = request.getParameter("q");
        Long categoryId = parseLong(request.getParameter("categoryId"));
        Double minPrice = parseDouble(request.getParameter("minPrice"));
        Double maxPrice = parseDouble(request.getParameter("maxPrice"));
        Double minRating = parseDouble(request.getParameter("minRating"));
        String sort = request.getParameter("sort");
        int page = parseInt(request.getParameter("page"), 1);
        int size = parseInt(request.getParameter("size"), 8);

        PaginatedResponse<Product> results = productService.searchProducts(
                keyword,
                categoryId,
                minPrice,
                maxPrice,
                minRating,
                sort,
                page,
                size
        );

        CartSession cart = cartService.getOrCreateCart(request.getSession());
        request.setAttribute("cartItemsCount", cart.getTotalItems());
        request.setAttribute("categories", categoryService.getAllCategories());
        request.setAttribute("result", results);
        request.setAttribute("q", keyword);
        request.setAttribute("categoryId", categoryId);
        request.setAttribute("minPrice", minPrice);
        request.setAttribute("maxPrice", maxPrice);
        request.setAttribute("minRating", minRating);
        request.setAttribute("sort", sort);
        request.getRequestDispatcher("/WEB-INF/views/products.jsp").forward(request, response);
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

    private Double parseDouble(String value) {
        try {
            if (value == null || value.trim().isEmpty()) {
                return null;
            }
            return Double.parseDouble(value);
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
