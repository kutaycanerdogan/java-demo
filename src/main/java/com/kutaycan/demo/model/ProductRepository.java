package com.kutaycan.demo.model;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
  // Sihir burada: Metot ismini kurallara uygun yazarsanız, Spring SQL'i kendi
  // üretir!
  List<Product> findByCategoryAndPriceGreaterThan(String category, double price);
}