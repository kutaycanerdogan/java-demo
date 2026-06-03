package com.kutaycan.demo.service;

import com.kutaycan.demo.entity.Category;
import com.kutaycan.demo.entity.Product;
import com.kutaycan.demo.repository.CategoryRepository;
import com.kutaycan.demo.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

  private final ProductRepository productRepository;
  private final CategoryRepository categoryRepository;

  // Constructor Injection (Autowired yerine daha güvenli ve test edilebilir)
  public ProductServiceImpl(ProductRepository productRepository, CategoryRepository categoryRepository) {
    this.productRepository = productRepository;
    this.categoryRepository = categoryRepository;
  }

  @Override
  public List<Product> getAllProducts() {
    return productRepository.findAll();
  }

  @Override
  public Product getProductById(Long id) {
    return productRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Ürün bulunamadı! ID: " + id));
  }

  @Override
  @Transactional
  public Product createProduct(Product product, Long categoryId) {
    Category category = categoryRepository.findById(categoryId)
        .orElseThrow(() -> new RuntimeException("Kategori bulunamadı! ID: " + categoryId));
    product.setCategory(category);
    return productRepository.save(product);
  }

  @Override
  @Transactional
  public Product updateProduct(Long id, Product productDetails) {
    Product existingProduct = getProductById(id);

    existingProduct.setName(productDetails.getName());
    existingProduct.setPrice(productDetails.getPrice());
    existingProduct.setStock(productDetails.getStock());

    return productRepository.save(existingProduct);
  }

  @Override
  @Transactional
  public void deleteProduct(Long id) {
    Product existingProduct = getProductById(id);
    productRepository.delete(existingProduct);
  }
}