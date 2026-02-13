package com.yourname.ecommerce.service;

import com.yourname.ecommerce.config.JPAUtil;
import com.yourname.ecommerce.dto.CartLine;
import com.yourname.ecommerce.dto.CartSession;
import com.yourname.ecommerce.dto.OrderItemResponse;
import com.yourname.ecommerce.dto.OrderResponse;
import com.yourname.ecommerce.exception.ResourceNotFoundException;
import com.yourname.ecommerce.exception.ValidationException;
import com.yourname.ecommerce.model.Cart;
import com.yourname.ecommerce.model.CartItem;
import com.yourname.ecommerce.model.CustomerOrder;
import com.yourname.ecommerce.model.OrderItem;
import com.yourname.ecommerce.model.OrderStatus;
import com.yourname.ecommerce.model.Product;
import com.yourname.ecommerce.repository.OrderRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.servlet.http.HttpSession;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class OrderService {

    private final OrderRepository orderRepository = new OrderRepository();
    private final CartService cartService = new CartService();

    public CustomerOrder createOrderFromSessionCart(HttpSession session, String userId, String shippingAddress) {
        if (shippingAddress == null || shippingAddress.trim().isEmpty()) {
            throw new ValidationException("Shipping address is required");
        }

        CartSession cartSession = cartService.getOrCreateCart(session);
        if (cartSession.isEmpty()) {
            throw new ValidationException("Cannot create order from an empty cart");
        }

        String safeUserId = (userId == null || userId.trim().isEmpty()) ? "guest-user" : userId.trim();

        EntityManager entityManager = JPAUtil.getEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();
        try {
            transaction.begin();

            Cart cart = new Cart();
            cart.setUserId(safeUserId);
            cart.setCreatedDate(LocalDateTime.now());
            cart.setLastModified(LocalDateTime.now());

            CustomerOrder order = new CustomerOrder();
            order.setUserId(safeUserId);
            order.setShippingAddress(shippingAddress.trim());
            order.setStatus(OrderStatus.PENDING);
            order.setOrderDate(LocalDateTime.now());

            double totalAmount = 0;
            List<OrderItem> orderItems = new ArrayList<>();
            List<CartItem> cartItems = new ArrayList<>();

            for (CartLine line : cartSession.getItems()) {
                Product product = entityManager.find(Product.class, line.getProductId());
                if (product == null) {
                    throw new ResourceNotFoundException("Product not found with id: " + line.getProductId());
                }
                if (line.getQuantity() > product.getStock()) {
                    throw new ValidationException("Insufficient stock for product: " + product.getName());
                }

                product.setStock(product.getStock() - line.getQuantity());

                CartItem cartItem = new CartItem();
                cartItem.setCart(cart);
                cartItem.setProduct(product);
                cartItem.setQuantity(line.getQuantity());
                cartItem.setPrice(line.getUnitPrice());
                cartItems.add(cartItem);

                OrderItem orderItem = new OrderItem();
                orderItem.setOrder(order);
                orderItem.setProduct(product);
                orderItem.setQuantity(line.getQuantity());
                orderItem.setPrice(line.getUnitPrice());
                orderItems.add(orderItem);

                totalAmount += line.getLineTotal();
            }

            cart.setItems(cartItems);
            order.setItems(orderItems);
            order.setTotalAmount(totalAmount);

            entityManager.persist(cart);
            entityManager.persist(order);
            transaction.commit();

            cartService.clear(session);
            return order;
        } catch (RuntimeException exception) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw exception;
        } finally {
            entityManager.close();
        }
    }

    public CustomerOrder getOrderById(Long id) {
        if (id == null || id <= 0) {
            throw new ValidationException("Order id is required");
        }
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
    }

    public List<CustomerOrder> getAllOrders() {
        return orderRepository.findAll();
    }

    public List<CustomerOrder> getOrdersByUser(String userId) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new ValidationException("User id is required");
        }
        return orderRepository.findByUserId(userId.trim());
    }

    public CustomerOrder updateOrderStatus(Long orderId, OrderStatus newStatus) {
        CustomerOrder order = getOrderById(orderId);
        order.setStatus(newStatus);
        return orderRepository.update(order);
    }

    public OrderResponse toOrderResponse(CustomerOrder order) {
        OrderResponse response = new OrderResponse();
        response.setId(order.getId());
        response.setUserId(order.getUserId());
        response.setOrderDate(order.getOrderDate());
        response.setTotalAmount(order.getTotalAmount());
        response.setStatus(order.getStatus());
        response.setShippingAddress(order.getShippingAddress());

        List<OrderItemResponse> itemResponses = new ArrayList<>();
        for (OrderItem item : order.getItems()) {
            OrderItemResponse itemResponse = new OrderItemResponse();
            itemResponse.setProductId(item.getProduct().getId());
            itemResponse.setProductName(item.getProduct().getName());
            itemResponse.setQuantity(item.getQuantity());
            itemResponse.setPrice(item.getPrice());
            itemResponses.add(itemResponse);
        }
        response.setItems(itemResponses);

        return response;
    }
}
