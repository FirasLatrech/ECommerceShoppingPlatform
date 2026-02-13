package com.yourname.ecommerce.jsf;

import com.yourname.ecommerce.model.CustomerOrder;
import com.yourname.ecommerce.model.OrderStatus;
import com.yourname.ecommerce.service.OrderService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class AdminOrderBean implements Serializable {

    private final OrderService orderService = new OrderService();

    private List<CustomerOrder> orders;
    private OrderStatus[] statuses;

    @PostConstruct
    public void init() {
        statuses = OrderStatus.values();
        reloadOrders();
    }

    public void reloadOrders() {
        orders = orderService.getAllOrders();
    }

    public void updateStatus(Long orderId, OrderStatus status) {
        try {
            orderService.updateOrderStatus(orderId, status);
            reloadOrders();
            addMessage(FacesMessage.SEVERITY_INFO, "Order status updated");
        } catch (RuntimeException exception) {
            addMessage(FacesMessage.SEVERITY_ERROR, exception.getMessage());
        }
    }

    private void addMessage(FacesMessage.Severity severity, String message) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severity, message, null));
    }

    public List<CustomerOrder> getOrders() {
        return orders;
    }

    public OrderStatus[] getStatuses() {
        return statuses;
    }
}
