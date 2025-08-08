package com.codewithzunair.orderservice;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final RestTemplate restTemplate;

    @GetMapping("/{userId}/{productId}")
    public ResponseEntity<String> placeOrder(@PathVariable String userId, @PathVariable String productId) {

        // Call user-service
        User user = restTemplate.getForObject("http://localhost:8081/users/" + userId, User.class);

        // Call product-service
        Product product = restTemplate.getForObject("http://localhost:8082/products/" + productId, Product.class);

        String response = "Order placed by " + user.getName() + " for product " + product.getName() + " @ Rs." + product.getPrice();
        return ResponseEntity.ok(response);
    }
}

