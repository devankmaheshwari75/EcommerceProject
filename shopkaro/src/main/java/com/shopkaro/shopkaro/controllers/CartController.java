package com.shopkaro.shopkaro.controllers;

import com.shopkaro.shopkaro.dto.CartItemRequest;
import com.shopkaro.shopkaro.entities.CartItem;
import com.shopkaro.shopkaro.service.CartService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@Transactional
public class CartController {

    private final CartService cartService;

    @PostMapping
    public ResponseEntity<String> addToCart(@RequestHeader("X-User-ID") String userId , @RequestBody  CartItemRequest cartItemRequest){


       if(!cartService.addToCart(userId , cartItemRequest)){
           return ResponseEntity.badRequest().body("Product Out of stock or user not found or product not found ");
       }

       return ResponseEntity.status(HttpStatus.CREATED).build();


    }

    @DeleteMapping("/items/{productId}")
    public ResponseEntity<Void> removeFromCart(@RequestHeader("X-User-ID")  String  userId , @PathVariable Long productId){

      boolean deleted =   cartService.deleteItemFromCart(userId , productId);
      return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();

    }

    @GetMapping
    public ResponseEntity<List<CartItem>> getUserCart(@RequestHeader("X-User-ID") String userId ){

        return ResponseEntity.ok(cartService.getCart(userId));
    }

}
