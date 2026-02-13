package com.yourname.ecommerce.dto;

import com.yourname.ecommerce.model.Product;

import java.util.List;

public class ProductDetailsResponse {

    private Product product;
    private List<ReviewResponse> reviews;

    public ProductDetailsResponse() {
    }

    public ProductDetailsResponse(Product product, List<ReviewResponse> reviews) {
        this.product = product;
        this.reviews = reviews;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public List<ReviewResponse> getReviews() {
        return reviews;
    }

    public void setReviews(List<ReviewResponse> reviews) {
        this.reviews = reviews;
    }
}
