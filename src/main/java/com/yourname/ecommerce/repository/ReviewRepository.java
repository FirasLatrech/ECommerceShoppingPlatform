package com.yourname.ecommerce.repository;

import com.yourname.ecommerce.config.JPAUtil;
import com.yourname.ecommerce.model.Review;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

public class ReviewRepository {

    public List<Review> findAll() {
        EntityManager entityManager = JPAUtil.getEntityManager();
        try {
            return entityManager.createQuery("SELECT r FROM Review r ORDER BY r.createdDate DESC", Review.class)
                    .getResultList();
        } finally {
            entityManager.close();
        }
    }

    public List<Review> findByProductId(Long productId) {
        EntityManager entityManager = JPAUtil.getEntityManager();
        try {
            return entityManager.createQuery(
                            "SELECT r FROM Review r WHERE r.product.id = :productId ORDER BY r.createdDate DESC",
                            Review.class)
                    .setParameter("productId", productId)
                    .getResultList();
        } finally {
            entityManager.close();
        }
    }

    public Review save(Review review) {
        EntityManager entityManager = JPAUtil.getEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();
        try {
            transaction.begin();
            entityManager.persist(review);
            transaction.commit();
            return review;
        } catch (RuntimeException exception) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw exception;
        } finally {
            entityManager.close();
        }
    }
}
