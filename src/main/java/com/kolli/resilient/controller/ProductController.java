package com.kolli.resilient.controller;
import com.kolli.resilient.dto.Product; import com.kolli.resilient.service.ProductService;
import org.springframework.web.bind.annotation.*;
import java.util.concurrent.CompletableFuture;
@RestController @RequestMapping("/api/products")
public class ProductController{
 private final ProductService service;
 public ProductController(ProductService s){service=s;}
 @GetMapping("/{id}") public Product get(@PathVariable Long id){ return service.getProduct(id); }
 @GetMapping("/{id}/async") public CompletableFuture<Product> getAsync(@PathVariable Long id){ return service.getProductAsync(id); }
}
