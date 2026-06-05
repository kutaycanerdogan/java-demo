package com.kutaycan.demo.controller;

import com.kutaycan.demo.entity.Category;
import com.kutaycan.demo.entity.Product;
import com.kutaycan.demo.repository.CategoryRepository;
import com.kutaycan.demo.service.ProductService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Product Controller - Handles CRUD operations for products and categories
 */
@Tag(name = "Products", description = "Product and Category management endpoints")
@RestController
@RequestMapping("/api")
public class ProductController {

  private final ProductService productService;
  private final CategoryRepository categoryRepository;

  public ProductController(ProductService productService, CategoryRepository categoryRepository) {
    this.productService = productService;
    this.categoryRepository = categoryRepository;
  }

  // GET: Tüm kategorileri listele (kategoriler sayfa başına sınırlıdır)
  @Operation(
      summary = "List Categories",
      description = "Returns all categories from the database. Products are paginated."
  )
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Success", content = @Content(schema = @Schema(type = "array", implementation = Category.class)))
  })
  @GetMapping("/categories")
  public List<Category> getAllCategories() {
    return categoryRepository.findAll();
  }

  // Hızlıca test verisi (Kategori) eklemek için geçici bir endpoint
  @Operation(
      summary = "Create Category",
      description = "Creates a new category in the database."
  )
  @ApiResponses(value = {
      @ApiResponse(responseCode = "201", description = "Category created successfully", content = @Content(schema = @Schema(implementation = Category.class)))
  })
  @PostMapping("/categories")
  public ResponseEntity<Category> createCategory(@Parameter(description = "Category data to create") @RequestBody Category category) {
    return ResponseEntity.ok(categoryRepository.save(category));
  }

  // GET: Tüm ürünleri listele
  @Operation(
      summary = "List Products",
      description = "Returns all products from the database. Supports pagination."
  )
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Success", content = @Content(schema = @Schema(type = "array", implementation = Product.class)))
  })
  @GetMapping("/products")
  public List<Product> getAllProducts() {
    return productService.getAllProducts();
  }

  // GET: ID'ye göre ürün getir
  @Operation(
      summary = "Get Product by ID",
      description = "Returns a product by its unique identifier."
  )
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Product found"),
      @ApiResponse(responseCode = "404", description = "Product not found")
  })
  @GetMapping("/products/{id}")
  public ResponseEntity<Product> getProductById(@Parameter(description = "Product unique identifier") @PathVariable Long id) {
    return ResponseEntity.ok(productService.getProductById(id));
  }

  // POST: Belirli bir kategori altına ürün ekle
  @Operation(
      summary = "Create Product",
      description = "Creates a new product under a specified category."
  )
  @ApiResponses(value = {
      @ApiResponse(responseCode = "201", description = "Product created successfully", content = @Content(schema = @Schema(implementation = Product.class)))
  })
  @PostMapping("/categories/{categoryId}/products")
  public ResponseEntity<Product> createProduct(@Parameter(description = "Product data to create") @RequestBody Product product, 
                                              @Parameter(description = "Category unique identifier") @PathVariable Long categoryId) {
    return ResponseEntity.ok(productService.createProduct(product, categoryId));
  }

  // PUT: Ürün güncelle
  @Operation(
      summary = "Update Product",
      description = "Updates an existing product with the provided details."
  )
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Product updated successfully", content = @Content(schema = @Schema(implementation = Product.class)))
  })
  @PutMapping("/products/{id}")
  public ResponseEntity<Product> updateProduct(@Parameter(description = "Product unique identifier") @PathVariable Long id, 
                                              @Parameter(description = "Updated product details") @RequestBody Product productDetails) {
    return ResponseEntity.ok(productService.updateProduct(id, productDetails));
  }

  // DELETE: Ürün sil
  @Operation(
      summary = "Delete Product",
      description = "Deletes a product from the database."
  )
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Product deleted successfully")
  })
  @DeleteMapping("/products/{id}")
  public ResponseEntity<String> deleteProduct(@Parameter(description = "Product unique identifier") @PathVariable Long id) {
    productService.deleteProduct(id);
    return ResponseEntity.ok("Product successfully deleted. ID: " + id);
  }
}
