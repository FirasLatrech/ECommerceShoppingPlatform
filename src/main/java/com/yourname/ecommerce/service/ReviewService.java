package com.yourname.ecommerce.service;

import com.yourname.ecommerce.dto.ReviewResponse;
import com.yourname.ecommerce.model.Review;
import com.yourname.ecommerce.repository.ReviewRepository;

import java.util.ArrayList;
import java.util.List;

public class ReviewService {

    private final ReviewRepository reviewRepository = new ReviewRepository();

    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }

    public List<Review> getByProductId(Long productId) {
        return reviewRepository.findByProductId(productId);
    }

    public List<ReviewResponse> toResponseList(List<Review> reviews) {
        List<ReviewResponse> response = new ArrayList<>();
        for (Review review : reviews) {
            ReviewResponse item = new ReviewResponse();
            item.setId(review.getId());
            item.setUserId(review.getUserId());
            item.setRating(review.getRating());
            item.setComment(review.getComment());
            item.setCreatedDate(review.getCreatedDate());
            response.add(item);
        }
        return response;
    }
}
