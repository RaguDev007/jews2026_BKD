package com.lalithajewelers.controller;

import com.lalithajewelers.dto.CategoryDTO;
import com.lalithajewelers.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * ================================================================
 * CONTROLLER LAYER — PublicCategoryController
 * ----------------------------------------------------------------
 * Public, read-only endpoints the storefront uses to build the
 * category filter sidebar (Gold / Silver / Panchaloham -> sub
 * categories). No login required.
 * ================================================================
 */
@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class PublicCategoryController {

    private final CategoryService categoryService;

    // GET /api/categories  -> list all categories for the filter menu
    @GetMapping
    public List<CategoryDTO> getAllCategories() {
        return categoryService.getAllCategories();
    }

    // GET /api/categories/panchaloham-rings -> single category by its URL slug
    @GetMapping("/{slug}")
    public CategoryDTO getCategoryBySlug(@PathVariable String slug) {
        return categoryService.getCategoryBySlug(slug);
    }
}
