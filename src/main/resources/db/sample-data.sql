-- Sample data for E-Commerce Shopping Platform
-- Run after schema creation (if using a fresh DB)

INSERT INTO categories (id, name, description) VALUES
  (1, 'Electronics', 'Phones, laptops and accessories'),
  (2, 'Fashion', 'Clothing and lifestyle products'),
  (3, 'Home', 'Furniture and home decor');

INSERT INTO products (id, name, description, price, stock, sku, category_id, image_url, rating) VALUES
  (1, 'NovaBook Pro 14', 'Powerful 14-inch laptop for developers and students.', 1299.00, 14, 'ELEC-NOVA-001', 1, 'https://images.unsplash.com/photo-1496181133206-80ce9b88a853?auto=format&fit=crop&w=900&q=80', 4.7),
  (2, 'ZenPhone X', '5G smartphone with excellent camera and battery life.', 799.00, 22, 'ELEC-ZEN-002', 1, 'https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?auto=format&fit=crop&w=900&q=80', 4.5),
  (3, 'Urban Wind Jacket', 'Lightweight jacket with modern fit.', 119.00, 30, 'FASH-URB-101', 2, 'https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?auto=format&fit=crop&w=900&q=80', 4.3),
  (4, 'Nordic Comfort Chair', 'Minimalist chair with ergonomic support.', 249.00, 10, 'HOME-NOR-201', 3, 'https://images.unsplash.com/photo-1581539250439-c96689b516dd?auto=format&fit=crop&w=900&q=80', 4.4);

INSERT INTO reviews (id, product_id, user_id, rating, comment, createdDate) VALUES
  (1, 1, 'alice', 5, 'Perfect for coding and multitasking.', CURRENT_TIMESTAMP),
  (2, 1, 'mohammed', 4, 'Great laptop, fan gets loud sometimes.', CURRENT_TIMESTAMP),
  (3, 2, 'sara', 5, 'Camera quality is excellent for this price.', CURRENT_TIMESTAMP),
  (4, 3, 'leo', 4, 'Comfortable and fits as expected.', CURRENT_TIMESTAMP);
