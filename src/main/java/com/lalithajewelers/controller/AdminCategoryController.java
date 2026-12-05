package com.lalithajewelers.controller;

import com.lalithajewelers.dto.CategoryDTO;
import com.lalithajewelers.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * ================================================================
 * CONTROLLER LAYER — AdminCategoryController
 * ----------------------------------------------------------------
 * Protected by SecurityConfig (/api/admin/** requires a valid JWT).
 * Lets Prabhas create/edit/delete the categories shoppers filter by.
 * ================================================================
 */
@RestController
@RequestMapping("/api/admin/categories")
@RequiredArgsConstructor
public class AdminCategoryController {

    private final CategoryService categoryService;

    @PostMapping
    public CategoryDTO create(@Valid @RequestBody CategoryDTO dto) {
        return categoryService.createCategory(dto);
    }

    @PutMapping("/{id}")
    public CategoryDTO update(@PathVariable Long id, @Valid @RequestBody CategoryDTO dto) {
        return categoryService.updateCategory(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        categoryService.deleteCategory(id);
    }
}
