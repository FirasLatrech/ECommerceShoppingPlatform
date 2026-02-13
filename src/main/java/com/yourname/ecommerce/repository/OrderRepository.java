package com.yourname.ecommerce.repository;

import com.yourname.ecommerce.config.JPAUtil;
import com.yourname.ecommerce.model.CustomerOrder;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;
import java.util.Optional;

public class OrderRepository {

    public CustomerOrder save(CustomerOrder order) {
        EntityManager entityManager = JPAUtil.getEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();
        try {
            transaction.begin();
            entityManager.persist(order);
            transaction.commit();
            return order;
        } catch (RuntimeException exception) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw exception;
        } finally {
            entityManager.close();
        }
    }

    public CustomerOrder update(CustomerOrder order) {
        EntityManager entityManager = JPAUtil.getEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();
        try {
            transaction.begin();
            CustomerOrder updated = entityManager.merge(order);
            transaction.commit();
            return updated;
        } catch (RuntimeException exception) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw exception;
        } finally {
            entityManager.close();
        }
    }

    public Optional<CustomerOrder> findById(Long id) {
        EntityManager entityManager = JPAUtil.getEntityManager();
        try {
            List<CustomerOrder> orders = entityManager.createQuery(
                            "SELECT DISTINCT o FROM CustomerOrder o LEFT JOIN FETCH o.items i LEFT JOIN FETCH i.product WHERE o.id = :id",
                            CustomerOrder.class)
                    .setParameter("id", id)
                    .getResultList();
            return orders.isEmpty() ? Optional.empty() : Optional.of(orders.get(0));
        } finally {
            entityManager.close();
        }
    }

    public List<CustomerOrder> findAll() {
        EntityManager entityManager = JPAUtil.getEntityManager();
        try {
            return entityManager.createQuery(
                            "SELECT DISTINCT o FROM CustomerOrder o LEFT JOIN FETCH o.items i LEFT JOIN FETCH i.product ORDER BY o.orderDate DESC",
                            CustomerOrder.class)
                    .getResultList();
        } finally {
            entityManager.close();
        }
    }

    public List<CustomerOrder> findByUserId(String userId) {
        EntityManager entityManager = JPAUtil.getEntityManager();
        try {
            return entityManager.createQuery(
                            "SELECT DISTINCT o FROM CustomerOrder o LEFT JOIN FETCH o.items i LEFT JOIN FETCH i.product WHERE o.userId = :userId ORDER BY o.orderDate DESC",
                            CustomerOrder.class)
                    .setParameter("userId", userId)
                    .getResultList();
        } finally {
            entityManager.close();
        }
    }
}
