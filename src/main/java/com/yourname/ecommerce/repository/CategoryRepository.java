package com.yourname.ecommerce.repository;

import com.yourname.ecommerce.config.JPAUtil;
import com.yourname.ecommerce.model.Category;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;
import java.util.Optional;

public class CategoryRepository {

    public List<Category> findAll() {
        EntityManager entityManager = JPAUtil.getEntityManager();
        try {
            return entityManager.createQuery("SELECT c FROM Category c ORDER BY c.name", Category.class)
                    .getResultList();
        } finally {
            entityManager.close();
        }
    }

    public Optional<Category> findById(Long id) {
        EntityManager entityManager = JPAUtil.getEntityManager();
        try {
            return Optional.ofNullable(entityManager.find(Category.class, id));
        } finally {
            entityManager.close();
        }
    }

    public Optional<Category> findByName(String name) {
        EntityManager entityManager = JPAUtil.getEntityManager();
        try {
            List<Category> categories = entityManager.createQuery(
                            "SELECT c FROM Category c WHERE LOWER(c.name) = :name",
                            Category.class)
                    .setParameter("name", name.toLowerCase())
                    .setMaxResults(1)
                    .getResultList();
            return categories.isEmpty() ? Optional.empty() : Optional.of(categories.get(0));
        } finally {
            entityManager.close();
        }
    }

    public Category save(Category category) {
        EntityManager entityManager = JPAUtil.getEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();
        try {
            transaction.begin();
            entityManager.persist(category);
            transaction.commit();
            return category;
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
