package com.lalithajewelers.service;

import com.lalithajewelers.dto.CategoryDTO;
import java.util.List;

/**
 * ================================================================
 * SERVICE LAYER (interface) — CategoryService
 * ----------------------------------------------------------------
 * Defines WHAT the category business logic can do. The Controller
 * layer only ever talks to this interface, never the Impl class or
 * the Repository directly — keeps layers cleanly separated.
 * ================================================================
 */
public interface CategoryService {
    List<CategoryDTO> getAllCategories();
    CategoryDTO getCategoryBySlug(String slug);
    CategoryDTO createCategory(CategoryDTO dto);
    CategoryDTO updateCategory(Long id, CategoryDTO dto);
    void deleteCategory(Long id);
}
