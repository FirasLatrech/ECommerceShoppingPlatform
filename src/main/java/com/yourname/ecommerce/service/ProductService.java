package com.yourname.ecommerce.service;

import com.yourname.ecommerce.dto.PaginatedResponse;
import com.yourname.ecommerce.exception.ResourceNotFoundException;
import com.yourname.ecommerce.exception.ValidationException;
import com.yourname.ecommerce.model.Category;
import com.yourname.ecommerce.model.Product;
import com.yourname.ecommerce.repository.CategoryRepository;
import com.yourname.ecommerce.repository.ProductRepository;

import java.util.List;

public class ProductService {

    private final ProductRepository productRepository = new ProductRepository();
    private final CategoryRepository categoryRepository = new CategoryRepository();

    public List<Product> getFeaturedProducts(int limit) {
        return productRepository.findFeatured(limit);
    }

    public PaginatedResponse<Product> searchProducts(
            String keyword,
            Long categoryId,
            Double minPrice,
            Double maxPrice,
            Double minRating,
            String sort,
            int page,
            int size
    ) {
        int safePage = Math.max(page, 1);
        int safeSize = Math.min(Math.max(size, 1), 50);

        List<Product> products = productRepository.search(
                keyword,
                categoryId,
                minPrice,
                maxPrice,
                minRating,
                sort,
                safePage,
                safeSize
        );
        long totalItems = productRepository.countSearch(keyword, categoryId, minPrice, maxPrice, minRating);
        int totalPages = (int) Math.ceil(totalItems / (double) safeSize);

        return new PaginatedResponse<>(products, safePage, safeSize, totalItems, totalPages);
    }

    public Product getById(Long id) {
        validateId(id, "Product id is required");
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }

    public List<Product> getAllProductsForAdmin() {
        return productRepository.findAll();
    }

    public Product createProduct(Product product, Long categoryId) {
        validateProduct(product);
        Category category = findCategoryOrThrow(categoryId);
        product.setId(null);
        product.setCategory(category);
        return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product newData, Long categoryId) {
        validateId(id, "Product id is required");
        validateProduct(newData);

        Product existing = getById(id);
        Category category = findCategoryOrThrow(categoryId);

        existing.setName(newData.getName());
        existing.setDescription(newData.getDescription());
        existing.setPrice(newData.getPrice());
        existing.setStock(newData.getStock());
        existing.setSku(newData.getSku());
        existing.setImageUrl(newData.getImageUrl());
        existing.setRating(newData.getRating());
        existing.setCategory(category);

        return productRepository.update(existing);
    }

    public void deleteProduct(Long id) {
        validateId(id, "Product id is required");
        boolean deleted = productRepository.deleteById(id);
        if (!deleted) {
            throw new ResourceNotFoundException("Product not found with id: " + id);
        }
    }

    private void validateId(Long id, String message) {
        if (id == null || id <= 0) {
            throw new ValidationException(message);
        }
    }

    private void validateProduct(Product product) {
        if (product == null) {
            throw new ValidationException("Product data is required");
        }
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            throw new ValidationException("Product name is required");
        }
        if (product.getSku() == null || product.getSku().trim().isEmpty()) {
            throw new ValidationException("Product SKU is required");
        }
        if (product.getPrice() < 0) {
            throw new ValidationException("Price cannot be negative");
        }
        if (product.getStock() < 0) {
            throw new ValidationException("Stock cannot be negative");
        }
        if (product.getRating() < 0 || product.getRating() > 5) {
            throw new ValidationException("Rating must be between 0 and 5");
        }
    }

    private Category findCategoryOrThrow(Long categoryId) {
        if (categoryId == null || categoryId <= 0) {
            throw new ValidationException("Category id is required");
        }
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + categoryId));
    }
}
