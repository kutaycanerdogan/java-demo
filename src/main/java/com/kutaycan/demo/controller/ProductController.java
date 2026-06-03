package com.kutaycan.demo.controller;

import com.kutaycan.demo.entity.Category;
import com.kutaycan.demo.entity.Product;
import com.kutaycan.demo.repository.CategoryRepository;
import com.kutaycan.demo.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductController {

  private final ProductService productService;
  private final CategoryRepository categoryRepository;

  public ProductController(ProductService productService, CategoryRepository categoryRepository) {
    this.productService = productService;
    this.categoryRepository = categoryRepository;
  }

  // Hızlıca test verisi (Kategori) eklemek için geçici bir endpoint
  @PostMapping("/categories")
  public ResponseEntity<Category> createCategory(@RequestBody Category category) {
    return ResponseEntity.ok(categoryRepository.save(category));
  }

  // GET: Tüm ürünleri listele
  @GetMapping("/products")
  public List<Product> getAllProducts() {
    return productService.getAllProducts();
  }

  // GET: ID'ye göre ürün getir
  @GetMapping("/products/{id}")
  public ResponseEntity<Product> getProductById(@PathVariable Long id) {
    return ResponseEntity.ok(productService.getProductById(id));
  }

  // POST: Belirli bir kategori altına ürün ekle
  @PostMapping("/categories/{categoryId}/products")
  public ResponseEntity<Product> createProduct(@RequestBody Product product, @PathVariable Long categoryId) {
    return ResponseEntity.ok(productService.createProduct(product, categoryId));
  }

  // PUT: Ürün güncelle
  @PutMapping("/products/{id}")
  public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product productDetails) {
    return ResponseEntity.ok(productService.updateProduct(id, productDetails));
  }

  // DELETE: Ürün sil
  @DeleteMapping("/products/{id}")
  public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
    productService.deleteProduct(id);
    return ResponseEntity.ok("Ürün başarıyla silindi. ID: " + id);
  }
}