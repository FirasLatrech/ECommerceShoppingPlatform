package com.yourname.ecommerce.jsf;

import com.yourname.ecommerce.model.Category;
import com.yourname.ecommerce.model.Product;
import com.yourname.ecommerce.service.CategoryService;
import com.yourname.ecommerce.service.ProductService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class AdminProductBean implements Serializable {

    private final ProductService productService = new ProductService();
    private final CategoryService categoryService = new CategoryService();

    private List<Product> products;
    private List<Category> categories;

    private Product formProduct;
    private Long selectedCategoryId;
    private Long editingProductId;

    @PostConstruct
    public void init() {
        loadData();
        prepareNew();
    }

    public void loadData() {
        products = productService.getAllProductsForAdmin();
        categories = categoryService.getAllCategories();
    }

    public void prepareNew() {
        formProduct = new Product();
        formProduct.setRating(4.0);
        selectedCategoryId = null;
        editingProductId = null;
    }

    public void edit(Product product) {
        editingProductId = product.getId();
        formProduct = new Product();
        formProduct.setName(product.getName());
        formProduct.setDescription(product.getDescription());
        formProduct.setPrice(product.getPrice());
        formProduct.setStock(product.getStock());
        formProduct.setSku(product.getSku());
        formProduct.setImageUrl(product.getImageUrl());
        formProduct.setRating(product.getRating());
        selectedCategoryId = product.getCategory() == null ? null : product.getCategory().getId();
    }

    public void save() {
        try {
            if (editingProductId == null) {
                productService.createProduct(formProduct, selectedCategoryId);
                addMessage(FacesMessage.SEVERITY_INFO, "Product created successfully");
            } else {
                productService.updateProduct(editingProductId, formProduct, selectedCategoryId);
                addMessage(FacesMessage.SEVERITY_INFO, "Product updated successfully");
            }
            loadData();
            prepareNew();
        } catch (RuntimeException exception) {
            addMessage(FacesMessage.SEVERITY_ERROR, exception.getMessage());
        }
    }

    public void delete(Long id) {
        try {
            productService.deleteProduct(id);
            addMessage(FacesMessage.SEVERITY_INFO, "Product deleted");
            loadData();
        } catch (RuntimeException exception) {
            addMessage(FacesMessage.SEVERITY_ERROR, exception.getMessage());
        }
    }

    private void addMessage(FacesMessage.Severity severity, String message) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severity, message, null));
    }

    public List<Product> getProducts() {
        return products;
    }

    public List<Category> getCategories() {
        return categories;
    }

    public Product getFormProduct() {
        return formProduct;
    }

    public void setFormProduct(Product formProduct) {
        this.formProduct = formProduct;
    }

    public Long getSelectedCategoryId() {
        return selectedCategoryId;
    }

    public void setSelectedCategoryId(Long selectedCategoryId) {
        this.selectedCategoryId = selectedCategoryId;
    }

    public Long getEditingProductId() {
        return editingProductId;
    }
}
