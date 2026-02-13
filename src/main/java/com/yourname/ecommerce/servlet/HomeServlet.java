package com.yourname.ecommerce.servlet;

import com.yourname.ecommerce.dto.CartSession;
import com.yourname.ecommerce.service.CartService;
import com.yourname.ecommerce.service.CategoryService;
import com.yourname.ecommerce.service.ProductService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {

    private final ProductService productService = new ProductService();
    private final CategoryService categoryService = new CategoryService();
    private final CartService cartService = new CartService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        CartSession cart = cartService.getOrCreateCart(request.getSession());
        request.setAttribute("cartItemsCount", cart.getTotalItems());
        request.setAttribute("featuredProducts", productService.getFeaturedProducts(8));
        request.setAttribute("categories", categoryService.getAllCategories());
        request.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(request, response);
    }
}
