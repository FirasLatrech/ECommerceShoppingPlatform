package com.yourname.ecommerce.resource;

import com.yourname.ecommerce.dto.ReviewResponse;
import com.yourname.ecommerce.exception.ValidationException;
import com.yourname.ecommerce.service.ReviewService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/reviews")
@Produces(MediaType.APPLICATION_JSON)
public class ReviewResource {

    private final ReviewService reviewService = new ReviewService();

    @GET
    public List<ReviewResponse> getReviews(@QueryParam("productId") Long productId) {
        if (productId == null) {
            return reviewService.toResponseList(reviewService.getAllReviews());
        }
        if (productId <= 0) {
            throw new ValidationException("productId must be positive");
        }
        return reviewService.toResponseList(reviewService.getByProductId(productId));
    }
}
