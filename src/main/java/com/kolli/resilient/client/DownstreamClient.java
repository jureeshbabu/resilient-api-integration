package com.kolli.resilient.client;
import com.kolli.resilient.dto.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
@FeignClient(name="downstream-service",url="${downstream.base-url:http://localhost:8081}")
public interface DownstreamClient{
 @GetMapping("/api/products/{id}") Product getProduct(@PathVariable("id") Long id);
}
