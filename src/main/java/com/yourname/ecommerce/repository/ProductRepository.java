package com.yourname.ecommerce.repository;

import com.yourname.ecommerce.config.JPAUtil;
import com.yourname.ecommerce.model.Product;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.TypedQuery;

import java.util.List;
import java.util.Optional;

public class ProductRepository {

    public Optional<Product> findById(Long id) {
        EntityManager entityManager = JPAUtil.getEntityManager();
        try {
            return Optional.ofNullable(entityManager.find(Product.class, id));
        } finally {
            entityManager.close();
        }
    }

    public List<Product> findFeatured(int limit) {
        EntityManager entityManager = JPAUtil.getEntityManager();
        try {
            return entityManager.createQuery(
                            "SELECT p FROM Product p ORDER BY p.rating DESC, p.id DESC",
                            Product.class)
                    .setMaxResults(limit)
                    .getResultList();
        } finally {
            entityManager.close();
        }
    }

    public List<Product> search(
            String keyword,
            Long categoryId,
            Double minPrice,
            Double maxPrice,
            Double minRating,
            String sort,
            int page,
            int size
    ) {
        EntityManager entityManager = JPAUtil.getEntityManager();
        try {
            TypedQuery<Product> query = buildSearchQuery(
                    entityManager,
                    keyword,
                    categoryId,
                    minPrice,
                    maxPrice,
                    minRating,
                    sort
            );
            query.setFirstResult((page - 1) * size);
            query.setMaxResults(size);
            return query.getResultList();
        } finally {
            entityManager.close();
        }
    }

    public long countSearch(
            String keyword,
            Long categoryId,
            Double minPrice,
            Double maxPrice,
            Double minRating
    ) {
        EntityManager entityManager = JPAUtil.getEntityManager();
        try {
            TypedQuery<Long> query = buildCountQuery(
                    entityManager,
                    keyword,
                    categoryId,
                    minPrice,
                    maxPrice,
                    minRating
            );
            return query.getSingleResult();
        } finally {
            entityManager.close();
        }
    }

    public List<Product> findAll() {
        EntityManager entityManager = JPAUtil.getEntityManager();
        try {
            return entityManager.createQuery("SELECT p FROM Product p ORDER BY p.id DESC", Product.class)
                    .getResultList();
        } finally {
            entityManager.close();
        }
    }

    public Product save(Product product) {
        EntityManager entityManager = JPAUtil.getEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();
        try {
            transaction.begin();
            entityManager.persist(product);
            transaction.commit();
            return product;
        } catch (RuntimeException exception) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw exception;
        } finally {
            entityManager.close();
        }
    }

    public Product update(Product product) {
        EntityManager entityManager = JPAUtil.getEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();
        try {
            transaction.begin();
            Product updated = entityManager.merge(product);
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

    public boolean deleteById(Long id) {
        EntityManager entityManager = JPAUtil.getEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();
        try {
            transaction.begin();
            Product product = entityManager.find(Product.class, id);
            if (product == null) {
                transaction.commit();
                return false;
            }
            entityManager.remove(product);
            transaction.commit();
            return true;
        } catch (RuntimeException exception) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw exception;
        } finally {
            entityManager.close();
        }
    }

    private TypedQuery<Product> buildSearchQuery(
            EntityManager entityManager,
            String keyword,
            Long categoryId,
            Double minPrice,
            Double maxPrice,
            Double minRating,
            String sort
    ) {
        StringBuilder jpql = new StringBuilder("SELECT p FROM Product p WHERE 1=1");
        if (keyword != null && !keyword.trim().isEmpty()) {
            jpql.append(" AND LOWER(p.name) LIKE :keyword");
        }
        if (categoryId != null) {
            jpql.append(" AND p.category.id = :categoryId");
        }
        if (minPrice != null) {
            jpql.append(" AND p.price >= :minPrice");
        }
        if (maxPrice != null) {
            jpql.append(" AND p.price <= :maxPrice");
        }
        if (minRating != null) {
            jpql.append(" AND p.rating >= :minRating");
        }
        jpql.append(" ORDER BY ").append(resolveSortClause(sort));

        TypedQuery<Product> query = entityManager.createQuery(jpql.toString(), Product.class);
        bindCommonQueryParams(query, keyword, categoryId, minPrice, maxPrice, minRating);
        return query;
    }

    private String resolveSortClause(String sort) {
        if (sort == null || sort.trim().isEmpty()) {
            return "p.id DESC";
        }
        switch (sort) {
            case "priceAsc":
                return "p.price ASC";
            case "priceDesc":
                return "p.price DESC";
            case "ratingDesc":
                return "p.rating DESC";
            case "nameAsc":
                return "p.name ASC";
            default:
                return "p.id DESC";
        }
    }

    private TypedQuery<Long> buildCountQuery(
            EntityManager entityManager,
            String keyword,
            Long categoryId,
            Double minPrice,
            Double maxPrice,
            Double minRating
    ) {
        StringBuilder jpql = new StringBuilder("SELECT COUNT(p.id) FROM Product p WHERE 1=1");
        if (keyword != null && !keyword.trim().isEmpty()) {
            jpql.append(" AND LOWER(p.name) LIKE :keyword");
        }
        if (categoryId != null) {
            jpql.append(" AND p.category.id = :categoryId");
        }
        if (minPrice != null) {
            jpql.append(" AND p.price >= :minPrice");
        }
        if (maxPrice != null) {
            jpql.append(" AND p.price <= :maxPrice");
        }
        if (minRating != null) {
            jpql.append(" AND p.rating >= :minRating");
        }

        TypedQuery<Long> query = entityManager.createQuery(jpql.toString(), Long.class);
        bindCommonQueryParams(query, keyword, categoryId, minPrice, maxPrice, minRating);
        return query;
    }

    private <T> void bindCommonQueryParams(
            TypedQuery<T> query,
            String keyword,
            Long categoryId,
            Double minPrice,
            Double maxPrice,
            Double minRating
    ) {
        if (keyword != null && !keyword.trim().isEmpty()) {
            query.setParameter("keyword", "%" + keyword.trim().toLowerCase() + "%");
        }
        if (categoryId != null) {
            query.setParameter("categoryId", categoryId);
        }
        if (minPrice != null) {
            query.setParameter("minPrice", minPrice);
        }
        if (maxPrice != null) {
            query.setParameter("maxPrice", maxPrice);
        }
        if (minRating != null) {
            query.setParameter("minRating", minRating);
        }
    }
}
