package com.yourname.ecommerce.jsf;

import com.yourname.ecommerce.model.CustomerOrder;
import com.yourname.ecommerce.service.OrderService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named
@ViewScoped
public class UserAccountBean implements Serializable {

    private final OrderService orderService = new OrderService();

    private String userId;
    private List<CustomerOrder> orders;

    @PostConstruct
    public void init() {
        userId = "guest-user";
        orders = new ArrayList<>();
    }

    public void loadOrders() {
        try {
            orders = orderService.getOrdersByUser(userId);
            if (orders.isEmpty()) {
                FacesContext.getCurrentInstance().addMessage(
                        null,
                        new FacesMessage(FacesMessage.SEVERITY_INFO, "No orders found for this user", null)
                );
            }
        } catch (RuntimeException exception) {
            FacesContext.getCurrentInstance().addMessage(
                    null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, exception.getMessage(), null)
            );
        }
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public List<CustomerOrder> getOrders() {
        return orders;
    }
}
