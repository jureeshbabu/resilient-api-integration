package com.kolli.resilient.controller;
import com.kolli.resilient.client.DownstreamClient; import com.kolli.resilient.dto.Product;
import org.junit.jupiter.api.Test; import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc
class ProductControllerTest{
 @Autowired MockMvc mvc; @MockBean DownstreamClient client;
 @Test void getProduct() throws Exception { when(client.getProduct(1L)).thenReturn(new Product(1L,"Laptop",50000.0,null));
   mvc.perform(get("/api/products/1")).andExpect(status().isOk())
      .andExpect(jsonPath("$.name").value("Laptop")).andExpect(jsonPath("$.source").value("downstream")); }
 @Test void downstreamFailureUsesFallback() throws Exception {
   when(client.getProduct(2L)).thenThrow(new RuntimeException("connection refused"));
   mvc.perform(get("/api/products/2")).andExpect(status().isOk())
      .andExpect(jsonPath("$.source").value("fallback")); }
}
