package com.shopkaro.shopkaro.controllers;

import com.shopkaro.shopkaro.dto.OrderResponse;
import com.shopkaro.shopkaro.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@RequestHeader("X-User-ID") String userid){
        return orderService.createOrder(userid).map(orderResponse  -> new ResponseEntity<>(orderResponse , HttpStatus.CREATED)).orElseGet(() -> ResponseEntity.badRequest().build());

    }

}
