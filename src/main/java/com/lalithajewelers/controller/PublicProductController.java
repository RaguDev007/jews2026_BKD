package com.lalithajewelers.controller;

import com.lalithajewelers.dto.ProductResponseDTO;
import com.lalithajewelers.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

/**
 * ================================================================
 * CONTROLLER LAYER — PublicProductController
 * ----------------------------------------------------------------
 * Everything the customer-facing catalogue/browse pages call:
 *   - full catalogue with filters (metal type, category, search)
 *   - "Featured Collection" rail for the Home page
 *   - single product detail page
 * No login required — this is the public shop.
 * ================================================================
 */
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class PublicProductController {

    private final ProductService productService;

    /**
     * GET /api/products?metalType=GOLD&categoryId=3&search=ring&page=0&size=12
     * All filter params are OPTIONAL — the catalogue page just omits
     * whichever ones the shopper hasn't chosen.
     */
    @GetMapping
    public Page<ProductResponseDTO> getCatalogue(
            @RequestParam(required = false) String metalType,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size
    ) {
        return productService.getCatalogue(metalType, categoryId, search, page, size);
    }

    // GET /api/products/featured -> Home page hero rail
    @GetMapping("/featured")
    public Page<ProductResponseDTO> getFeatured(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "8") int size
    ) {
        return productService.getFeaturedProducts(page, size);
    }

    // GET /api/products/panchaloham-temple-ring -> full detail page by SEO slug
    @GetMapping("/{slug}")
    public ProductResponseDTO getProductBySlug(@PathVariable String slug) {
        return productService.getProductBySlug(slug);
    }
}
