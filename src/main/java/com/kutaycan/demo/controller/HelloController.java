package com.kutaycan.demo.controller;

import org.springframework.web.bind.annotation.*;

import com.kutaycan.demo.model.Product;
import com.kutaycan.demo.model.ProductRepository;

import java.util.List;

@RestController
@RequestMapping("/api/products") // Base route: ASP.NET Core'daki [Route("api/[controller]")]
public class HelloController {

    // .NET: private final IProductRepository _repository;
    private final ProductRepository repository;

    // Constructor Injection
    public HelloController(ProductRepository repository) {
        this.repository = repository;
    }

    // 1. Yeni Ürün Ekleme (POST)
    // .NET: [HttpPost] public IActionResult Create([FromBody] Product product)
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        return repository.save(product); // EF Core: _context.Products.Add(product); await _context.SaveChangesAsync();
    }

    // 2. Tüm Ürünleri Listeleme (GET)
    @GetMapping
    public List<Product> getAllProducts() {
        return repository.findAll(); // EF Core: _context.Products.ToList();
    }

    // 3. Kategoriye ve Fiyata Göre Filtreleme (Özel Metodumuz)
    @GetMapping("/filter")
    public List<Product> filterProducts(
            @RequestParam String category,
            @RequestParam double minPrice) {

        // Interface içinde tanımladığımız sihirli metodu çağırıyoruz
        return repository.findByCategoryAndPriceGreaterThan(category, minPrice);
    }
}