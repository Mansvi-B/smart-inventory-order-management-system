package com.mansvi.smartinventorymanagement.service;

import com.mansvi.smartinventorymanagement.entity.Category;
import com.mansvi.smartinventorymanagement.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import com.mansvi.smartinventorymanagement.exception.ResourceNotFoundException;
import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Category addCategory(Category category) {
        return categoryRepository.save(category);
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }
}