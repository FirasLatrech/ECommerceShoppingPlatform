package com.yourname.ecommerce.resource;

import com.yourname.ecommerce.model.Category;
import com.yourname.ecommerce.service.CategoryService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/categories")
@Produces(MediaType.APPLICATION_JSON)
public class CategoryResource {

    private final CategoryService categoryService = new CategoryService();

    @GET
    public List<Category> getCategories() {
        return categoryService.getAllCategories();
    }
}
