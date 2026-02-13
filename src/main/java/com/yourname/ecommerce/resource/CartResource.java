package com.yourname.ecommerce.resource;

import com.yourname.ecommerce.dto.AddToCartRequest;
import com.yourname.ecommerce.dto.CartSession;
import com.yourname.ecommerce.exception.ValidationException;
import com.yourname.ecommerce.service.CartService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;

@Path("/cart")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CartResource {

    private final CartService cartService = new CartService();

    @GET
    public CartSession getCart(@Context HttpServletRequest request) {
        return cartService.getOrCreateCart(request.getSession());
    }

    @POST
    public CartSession addItem(AddToCartRequest requestBody, @Context HttpServletRequest request) {
        if (requestBody == null || requestBody.getProductId() == null) {
            throw new ValidationException("productId is required");
        }
        int quantity = requestBody.getQuantity() <= 0 ? 1 : requestBody.getQuantity();
        return cartService.addItem(request.getSession(), requestBody.getProductId(), quantity);
    }

    @DELETE
    @Path("/{itemId}")
    public CartSession removeItem(@PathParam("itemId") Long itemId, @Context HttpServletRequest request) {
        if (itemId == null || itemId <= 0) {
            throw new ValidationException("itemId must be positive");
        }
        return cartService.removeItem(request.getSession(), itemId);
    }
}
