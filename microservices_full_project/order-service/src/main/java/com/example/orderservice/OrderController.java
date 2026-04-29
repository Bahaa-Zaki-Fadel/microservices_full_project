package com.example.orderservice;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @PostMapping
    public String createOrder(@RequestBody Order order) {
        RestTemplate restTemplate = new RestTemplate();
        String user = restTemplate.getForObject(
            "http://localhost:8081/users/" + order.userId,
            String.class
        );
        return "Order created for user: " + order.userId;
    }
}
