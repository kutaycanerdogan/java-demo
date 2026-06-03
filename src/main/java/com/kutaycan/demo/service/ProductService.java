package com.kutaycan.demo.service;

import com.kutaycan.demo.entity.Product;
import java.util.List;

public interface ProductService {
  List<Product> getAllProducts();

  Product getProductById(Long id);

  Product createProduct(Product product, Long categoryId);

  Product updateProduct(Long id, Product productDetails);

  void deleteProduct(Long id);
}