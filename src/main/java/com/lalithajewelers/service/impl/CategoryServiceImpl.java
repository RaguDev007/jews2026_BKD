package com.lalithajewelers.service.impl;

import com.lalithajewelers.dto.CategoryDTO;
import com.lalithajewelers.entity.Category;
import com.lalithajewelers.exception.ResourceNotFoundException;
import com.lalithajewelers.repository.CategoryRepository;
import com.lalithajewelers.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

/**
 * ================================================================
 * SERVICE LAYER (impl) — CategoryServiceImpl
 * ----------------------------------------------------------------
 * STEP-BY-STEP: this is where DTO <-> Entity conversion happens,
 * and where actual business rules live (e.g. auto-generating a
 * clean URL "slug" from the category name).
 * ================================================================
 */
@Service
@RequiredArgsConstructor // Lombok: generates a constructor that injects final fields (Spring picks it up automatically)
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public List<CategoryDTO> getAllCategories() {
        // STEP 1: fetch every category row
        // STEP 2: convert each Entity -> DTO before sending to the controller
        return categoryRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CategoryDTO getCategoryBySlug(String slug) {
        Category category = categoryRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + slug));
        return toDTO(category);
    }

    @Override
    public CategoryDTO createCategory(CategoryDTO dto) {
        // STEP 1: build a clean slug from the name (e.g. "Panchaloham Rings" -> "panchaloham-rings")
        String slug = toSlug(dto.getName());

        // STEP 2: build the entity and persist it
        Category category = Category.builder()
                .name(dto.getName())
                .slug(slug)
                .metalType(dto.getMetalType())
                .description(dto.getDescription())
                .build();

        Category saved = categoryRepository.save(category);
        return toDTO(saved);
    }

    @Override
    public CategoryDTO updateCategory(Long id, CategoryDTO dto) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + id));

        category.setName(dto.getName());
        category.setSlug(toSlug(dto.getName()));
        category.setMetalType(dto.getMetalType());
        category.setDescription(dto.getDescription());

        return toDTO(categoryRepository.save(category));
    }

    @Override
    public void deleteCategory(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Category not found: " + id);
        }
        categoryRepository.deleteById(id);
    }

    // ---- helpers ----
    private String toSlug(String name) {
        return name.trim().toLowerCase().replaceAll("[^a-z0-9]+", "-").replaceAll("(^-|-$)", "");
    }

    private CategoryDTO toDTO(Category c) {
        return CategoryDTO.builder()
                .id(c.getId())
                .name(c.getName())
                .slug(c.getSlug())
                .metalType(c.getMetalType())
                .description(c.getDescription())
                .build();
    }
}
