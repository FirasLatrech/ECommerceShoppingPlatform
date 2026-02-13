package com.yourname.ecommerce.service;

import com.yourname.ecommerce.model.Category;
import com.yourname.ecommerce.repository.CategoryRepository;

import java.util.List;

public class CategoryService {

    private final CategoryRepository categoryRepository = new CategoryRepository();

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }
}
