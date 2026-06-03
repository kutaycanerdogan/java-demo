package com.kutaycan.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity // Bu sınıfın bir DB tablosu olduğunu belirtir
public class Product {

  @Id // Primary Key
  @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto Increment
  private Long id;

  private String name;
  private double price;
  private String category;
}