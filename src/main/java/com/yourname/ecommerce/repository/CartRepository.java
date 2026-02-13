package com.yourname.ecommerce.repository;

import com.yourname.ecommerce.config.JPAUtil;
import com.yourname.ecommerce.model.Cart;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class CartRepository {

    public Cart save(Cart cart) {
        EntityManager entityManager = JPAUtil.getEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();
        try {
            transaction.begin();
            entityManager.persist(cart);
            transaction.commit();
            return cart;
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
