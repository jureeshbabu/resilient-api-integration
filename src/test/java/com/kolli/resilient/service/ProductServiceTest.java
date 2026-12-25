package com.kolli.resilient.service;
import com.kolli.resilient.client.DownstreamClient; import com.kolli.resilient.dto.Product;
import org.junit.jupiter.api.Test; import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*; import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*; import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class ProductServiceTest{
 @Mock DownstreamClient client; @InjectMocks ProductService service;
 @Test void returnsDownstreamProduct(){ when(client.getProduct(1L)).thenReturn(new Product(1L,"Phone",999.0,null));
   Product p=service.getProduct(1L); assertEquals("Phone",p.getName()); assertEquals("downstream",p.getSource()); }
 @Test void fallbackReturnsSafeDefault(){ Product p=service.fallback(7L,new RuntimeException("down"));
   assertEquals(7L,p.getId()); assertEquals("fallback",p.getSource()); assertEquals(0.0,p.getPrice()); }
 @Test void asyncFallbackCompletes() throws Exception {
   assertEquals("fallback",service.timeoutFallback(3L,new RuntimeException("timeout")).get().getSource()); }
}
