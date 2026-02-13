package com.yourname.ecommerce.servlet;

import com.yourname.ecommerce.dto.CartSession;
import com.yourname.ecommerce.exception.ValidationException;
import com.yourname.ecommerce.model.CustomerOrder;
import com.yourname.ecommerce.service.CartService;
import com.yourname.ecommerce.service.OrderService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    private final CartService cartService = new CartService();
    private final OrderService orderService = new OrderService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        CartSession cart = cartService.getOrCreateCart(request.getSession());
        request.setAttribute("cart", cart);
        request.getRequestDispatcher("/WEB-INF/views/checkout.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String userId = request.getParameter("userId");
        String shippingAddress = request.getParameter("shippingAddress");

        try {
            CustomerOrder order = orderService.createOrderFromSessionCart(
                    request.getSession(),
                    userId,
                    shippingAddress
            );
            response.sendRedirect(request.getContextPath() + "/order-tracking?id=" + order.getId());
        } catch (ValidationException exception) {
            response.sendRedirect(request.getContextPath() + "/checkout?error=" + encode(exception.getMessage()));
        }
    }

    private String encode(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8);
    }
}
