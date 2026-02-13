package com.yourname.ecommerce.servlet;

import com.yourname.ecommerce.exception.ResourceNotFoundException;
import com.yourname.ecommerce.model.CustomerOrder;
import com.yourname.ecommerce.service.OrderService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/order-tracking")
public class OrderTrackingServlet extends HttpServlet {

    private final OrderService orderService = new OrderService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Long orderId = parseLong(request.getParameter("id"));
        if (orderId == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Order id is required");
            return;
        }

        try {
            CustomerOrder order = orderService.getOrderById(orderId);
            request.setAttribute("order", order);
            request.getRequestDispatcher("/WEB-INF/views/order-tracking.jsp").forward(request, response);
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
