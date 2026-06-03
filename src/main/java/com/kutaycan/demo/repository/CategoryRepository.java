package com.kutaycan.demo.repository;

import com.kutaycan.demo.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
  // Gerekirse özel sorgular buraya yazılabilir (Örn: findByName)
}