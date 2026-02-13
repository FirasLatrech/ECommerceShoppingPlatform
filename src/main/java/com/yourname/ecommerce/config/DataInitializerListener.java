package com.yourname.ecommerce.config;

import com.yourname.ecommerce.model.Category;
import com.yourname.ecommerce.model.Product;
import com.yourname.ecommerce.model.Review;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class DataInitializerListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        EntityManager entityManager = JPAUtil.getEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();
        try {
            Long categoriesCount = entityManager.createQuery("SELECT COUNT(c.id) FROM Category c", Long.class)
                    .getSingleResult();
            if (categoriesCount != null && categoriesCount > 0) {
                return;
            }

            transaction.begin();

            Category electronics = new Category("Electronics", "Phones, laptops and tech accessories");
            Category fashion = new Category("Fashion", "Clothes and lifestyle items");
            Category home = new Category("Home", "Home furniture and decor");
            entityManager.persist(electronics);
            entityManager.persist(fashion);
            entityManager.persist(home);

            Product laptop = new Product(
                    "NovaBook Pro 14",
                    "Powerful 14-inch laptop for developers and students.",
                    1299.00,
                    14,
                    "ELEC-NOVA-001");
            laptop.setCategory(electronics);
            laptop.setImageUrl("https://images.unsplash.com/photo-1496181133206-80ce9b88a853?auto=format&fit=crop&w=900&q=80");
            laptop.setRating(4.7);
            entityManager.persist(laptop);

            Product phone = new Product(
                    "ZenPhone X",
                    "5G smartphone with excellent camera and battery life.",
                    799.00,
                    22,
                    "ELEC-ZEN-002");
            phone.setCategory(electronics);
            phone.setImageUrl("https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?auto=format&fit=crop&w=900&q=80");
            phone.setRating(4.5);
            entityManager.persist(phone);

            Product jacket = new Product(
                    "Urban Wind Jacket",
                    "Lightweight jacket with modern fit.",
                    119.00,
                    30,
                    "FASH-URB-101");
            jacket.setCategory(fashion);
            jacket.setImageUrl("https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?auto=format&fit=crop&w=900&q=80");
            jacket.setRating(4.3);
            entityManager.persist(jacket);

            Product chair = new Product(
                    "Nordic Comfort Chair",
                    "Minimalist chair with ergonomic support.",
                    249.00,
                    10,
                    "HOME-NOR-201");
            chair.setCategory(home);
            chair.setImageUrl("https://images.unsplash.com/photo-1581539250439-c96689b516dd?auto=format&fit=crop&w=900&q=80");
            chair.setRating(4.4);
            entityManager.persist(chair);

            entityManager.persist(createReview(laptop, "alice", 5, "Perfect for coding and multitasking."));
            entityManager.persist(createReview(laptop, "mohammed", 4, "Great laptop, fan gets loud sometimes."));
            entityManager.persist(createReview(phone, "sara", 5, "Camera quality is excellent for this price."));
            entityManager.persist(createReview(jacket, "leo", 4, "Comfortable and fits as expected."));

            transaction.commit();
        } catch (RuntimeException exception) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw exception;
        } finally {
            entityManager.close();
        }
    }

    private Review createReview(Product product, String userId, int rating, String comment) {
        Review review = new Review();
        review.setProduct(product);
        review.setUserId(userId);
        review.setRating(rating);
        review.setComment(comment);
        return review;
    }
}
