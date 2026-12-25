package com.kolli.resilient.service;
import com.kolli.resilient.client.DownstreamClient; import com.kolli.resilient.dto.Product;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import org.slf4j.*; import org.springframework.stereotype.Service;
import java.util.concurrent.CompletableFuture;
@Service
public class ProductService{
 private static final Logger log=LoggerFactory.getLogger(ProductService.class);
 private final DownstreamClient client;
 public ProductService(DownstreamClient c){client=c;}
 @CircuitBreaker(name="downstream",fallbackMethod="fallback")
 @Retry(name="downstream")
 public Product getProduct(Long id){ Product p=client.getProduct(id); p.setSource("downstream"); return p; }
 @TimeLimiter(name="downstream",fallbackMethod="timeoutFallback")
 public CompletableFuture<Product> getProductAsync(Long id){
   return CompletableFuture.supplyAsync(()->getProduct(id)); }
 public Product fallback(Long id,Throwable t){
   log.warn("Fallback for product {}: {}",id,t.toString());
   return new Product(id,"Product unavailable - please retry later",0.0,"fallback"); }
 public CompletableFuture<Product> timeoutFallback(Long id,Throwable t){
   return CompletableFuture.completedFuture(fallback(id,t)); }
}
