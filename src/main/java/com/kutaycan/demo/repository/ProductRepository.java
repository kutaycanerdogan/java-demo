package com.kutaycan.demo.repository;

import com.kutaycan.demo.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
  // Kategoriye göre ürünleri listelemek için özel bir metot metodu
  List<Product> findByCategoryId(Long categoryId);
}