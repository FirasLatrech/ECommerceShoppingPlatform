package com.yourname.ecommerce.resource;

import com.yourname.ecommerce.dto.CreateOrderRequest;
import com.yourname.ecommerce.dto.OrderResponse;
import com.yourname.ecommerce.exception.ValidationException;
import com.yourname.ecommerce.model.CustomerOrder;
import com.yourname.ecommerce.service.OrderService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriBuilder;
import jakarta.ws.rs.core.UriInfo;

import java.net.URI;

@Path("/orders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OrderResource {

    private final OrderService orderService = new OrderService();

    @POST
    public Response createOrder(
            CreateOrderRequest requestBody,
            @Context HttpServletRequest request,
            @Context UriInfo uriInfo
    ) {
        if (requestBody == null) {
            throw new ValidationException("Request body is required");
        }

        CustomerOrder order = orderService.createOrderFromSessionCart(
                request.getSession(),
                requestBody.getUserId(),
                requestBody.getShippingAddress()
        );

        URI location = UriBuilder.fromUri(uriInfo.getAbsolutePath())
                .path(order.getId().toString())
                .build();

        return Response.created(location).entity(orderService.toOrderResponse(order)).build();
    }

    @GET
    @Path("/{id}")
    public OrderResponse getOrderById(@PathParam("id") Long id) {
        return orderService.toOrderResponse(orderService.getOrderById(id));
    }
}
