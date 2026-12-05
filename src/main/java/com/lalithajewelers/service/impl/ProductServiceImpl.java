package com.lalithajewelers.service.impl;

import com.lalithajewelers.dto.ProductImageDTO;
import com.lalithajewelers.dto.ProductRequestDTO;
import com.lalithajewelers.dto.ProductResponseDTO;
import com.lalithajewelers.entity.Category;
import com.lalithajewelers.entity.Product;
import com.lalithajewelers.entity.ProductImage;
import com.lalithajewelers.exception.ResourceNotFoundException;
import com.lalithajewelers.repository.CategoryRepository;
import com.lalithajewelers.repository.ProductImageRepository;
import com.lalithajewelers.repository.ProductRepository;
import com.lalithajewelers.service.FileStorageService;
import com.lalithajewelers.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * ================================================================
 * SERVICE LAYER (impl) — ProductServiceImpl
 * ----------------------------------------------------------------
 * The heart of the catalogue: creating products with optional
 * images, filtering by metal type/category for the storefront, and
 * converting everything to/from DTOs.
 * ================================================================
 */
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductImageRepository productImageRepository;
    private final FileStorageService fileStorageService;

    // ============================================================
    // PUBLIC STOREFRONT
    // ============================================================

    @Override
    public Page<ProductResponseDTO> getCatalogue(String metalType, Long categoryId, String search, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);

        // STEP: pick the right query based on which filter the shopper applied.
        // Priority: search keyword > specific category > metal type tab > everything
        Page<Product> products;
        if (search != null && !search.isBlank()) {
            products = productRepository.findByNameContainingIgnoreCaseAndIsActiveTrue(search, pageable);
        } else if (categoryId != null) {
            products = productRepository.findByCategory_IdAndIsActiveTrue(categoryId, pageable);
        } else if (metalType != null && !metalType.isBlank()) {
            Category.MetalType type = Category.MetalType.valueOf(metalType.toUpperCase());
            products = productRepository.findByCategory_MetalTypeAndIsActiveTrue(type, pageable);
        } else {
            products = productRepository.findByIsActiveTrue(pageable);
        }

        return products.map(this::toResponseDTO);
    }

    @Override
    public Page<ProductResponseDTO> getFeaturedProducts(int page, int size) {
        return productRepository.findByIsFeaturedTrueAndIsActiveTrue(PageRequest.of(page, size))
                .map(this::toResponseDTO);
    }

    @Override
    public ProductResponseDTO getProductBySlug(String slug) {
        Product product = productRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + slug));
        return toResponseDTO(product);
    }

    // ============================================================
    // ADMIN PANEL
    // ============================================================

    @Override
    public ProductResponseDTO createProduct(ProductRequestDTO dto, List<MultipartFile> images) {
        // STEP 1: resolve the category
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + dto.getCategoryId()));

        // STEP 2: build a unique SEO-friendly slug from the product name
        String slug = toSlug(dto.getName());

        // STEP 3: build & save the product row first (so images can reference its id)
        Product product = Product.builder()
                .name(dto.getName())
                .slug(slug)
                .shortDescription(dto.getShortDescription())
                .description(dto.getDescription())
                .category(category)
                .price(dto.getPrice())
                .weightInGrams(dto.getWeightInGrams())
                .purity(dto.getPurity())
                .stockQuantity(dto.getStockQuantity())
                .isActive(dto.getIsActive() != null ? dto.getIsActive() : true)
                .isFeatured(dto.getIsFeatured() != null ? dto.getIsFeatured() : false)
                .build();

        Product saved = productRepository.save(product);

        // STEP 4: images are OPTIONAL — only process the list if the admin actually attached files
        if (images != null && !images.isEmpty()) {
            attachImages(saved, images);
        }

        return toResponseDTO(saved);
    }

    @Override
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO dto) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));

        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + dto.getCategoryId()));

        product.setName(dto.getName());
        product.setSlug(toSlug(dto.getName()));
        product.setShortDescription(dto.getShortDescription());
        product.setDescription(dto.getDescription());
        product.setCategory(category);
        product.setPrice(dto.getPrice());
        product.setWeightInGrams(dto.getWeightInGrams());
        product.setPurity(dto.getPurity());
        product.setStockQuantity(dto.getStockQuantity());
        if (dto.getIsActive() != null) product.setIsActive(dto.getIsActive());
        if (dto.getIsFeatured() != null) product.setIsFeatured(dto.getIsFeatured());

        return toResponseDTO(productRepository.save(product));
    }

    @Override
    public void addImagesToProduct(Long productId, List<MultipartFile> images) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + productId));
        attachImages(product, images);
    }

    @Override
    public void deleteImage(Long imageId) {
        ProductImage image = productImageRepository.findById(imageId)
                .orElseThrow(() -> new ResourceNotFoundException("Image not found: " + imageId));
        fileStorageService.deleteProductImage(image.getImageUrl());
        productImageRepository.delete(image);
    }

    @Override
    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));
        // Remove physical image files first, then let cascade=ALL clean up the DB rows
        product.getImages().forEach(img -> fileStorageService.deleteProductImage(img.getImageUrl()));
        productRepository.delete(product);
    }

    // ============================================================
    // HELPERS
    // ============================================================

    /** Validates, stores on disk, and links each uploaded file to the product. First image becomes the cover. */
    private void attachImages(Product product, List<MultipartFile> images) {
        boolean hasCoverAlready = product.getImages().stream().anyMatch(ProductImage::getIsCover);
        int order = product.getImages().size();

        for (MultipartFile file : images) {
            if (file == null || file.isEmpty()) continue; // skip empty slots, images are optional

            // fileStorageService internally validates size/type and throws a friendly error if invalid
            String url = fileStorageService.storeProductImage(file);

            ProductImage image = ProductImage.builder()
                    .product(product)
                    .imageUrl(url)
                    .altText(product.getName())
                    .isCover(!hasCoverAlready && order == 0)
                    .displayOrder(order)
                    .build();

            productImageRepository.save(image);
            hasCoverAlready = true;
            order++;
        }
    }

    private String toSlug(String name) {
        String base = name.trim().toLowerCase().replaceAll("[^a-z0-9]+", "-").replaceAll("(^-|-$)", "");
        // Ensure uniqueness by appending a short random suffix if the slug is already taken
        String slug = base;
        int suffix = 1;
        while (productRepository.findBySlug(slug).isPresent()) {
            slug = base + "-" + (suffix++);
        }
        return slug;
    }

    private ProductResponseDTO toResponseDTO(Product p) {
        List<ProductImageDTO> imageDTOs = p.getImages().stream()
                .map(img -> ProductImageDTO.builder()
                        .id(img.getId())
                        .imageUrl(img.getImageUrl())
                        .altText(img.getAltText())
                        .isCover(img.getIsCover())
                        .displayOrder(img.getDisplayOrder())
                        .build())
                .toList();

        return ProductResponseDTO.builder()
                .id(p.getId())
                .name(p.getName())
                .slug(p.getSlug())
                .shortDescription(p.getShortDescription())
                .description(p.getDescription())
                .categoryName(p.getCategory().getName())
                .categoryId(p.getCategory().getId())
                .metalType(p.getCategory().getMetalType().name())
                .price(p.getPrice())
                .weightInGrams(p.getWeightInGrams())
                .purity(p.getPurity())
                .stockQuantity(p.getStockQuantity())
                .isFeatured(p.getIsFeatured())
                .images(imageDTOs)
                .build();
    }
}
