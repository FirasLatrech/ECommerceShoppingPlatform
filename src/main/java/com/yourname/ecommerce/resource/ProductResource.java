package com.yourname.ecommerce.resource;

import com.yourname.ecommerce.dto.PaginatedResponse;
import com.yourname.ecommerce.dto.ProductDetailsResponse;
import com.yourname.ecommerce.model.Product;
import com.yourname.ecommerce.service.ProductService;
import com.yourname.ecommerce.service.ReviewService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

@Path("/products")
@Produces(MediaType.APPLICATION_JSON)
public class ProductResource {

    private final ProductService productService = new ProductService();
    private final ReviewService reviewService = new ReviewService();

    @GET
    public PaginatedResponse<Product> getProducts(
            @QueryParam("q") String keyword,
            @QueryParam("categoryId") Long categoryId,
            @QueryParam("minPrice") Double minPrice,
            @QueryParam("maxPrice") Double maxPrice,
            @QueryParam("minRating") Double minRating,
            @QueryParam("sort") String sort,
            @QueryParam("page") Integer page,
            @QueryParam("size") Integer size
    ) {
        return productService.searchProducts(
                keyword,
                categoryId,
                minPrice,
                maxPrice,
                minRating,
                sort,
                page == null ? 1 : page,
                size == null ? 10 : size
        );
    }

    @GET
    @Path("/{id}")
    public ProductDetailsResponse getProductDetails(@PathParam("id") Long id) {
        Product product = productService.getById(id);
        return new ProductDetailsResponse(
                product,
                reviewService.toResponseList(reviewService.getByProductId(id))
        );
    }
}
