package com.shopkaro.shopkaro.service;

import com.shopkaro.shopkaro.dto.CartItemRequest;
import com.shopkaro.shopkaro.entities.CartItem;
import com.shopkaro.shopkaro.entities.Product;
import com.shopkaro.shopkaro.entities.User;
import com.shopkaro.shopkaro.repository.CartItemRepository;
import com.shopkaro.shopkaro.repository.ProductRepository;
import com.shopkaro.shopkaro.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartItemRepository cartItemRepository;
    private final ModelMapper modelMapper;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public boolean addToCart(String userId, CartItemRequest request) {
      Optional<Product> productOpt = productRepository.findById(request.getProductId());

      if(productOpt.isEmpty()) return false;
      Product product  = productOpt.get();

      if(product.getStockQuantity() < request.getQuantity()) return false;

      Optional<User> userOpt = userRepository.findById(Long.valueOf(userId));

      if(userOpt.isEmpty()) return false;

      User user  = userOpt.get();

        CartItem existingCartItem  = cartItemRepository.findByUserAndProduct(user , product);
        if(existingCartItem != null){
            existingCartItem.setQuantity(existingCartItem.getQuantity() + request.getQuantity());

            existingCartItem.setPrice(existingCartItem.getPrice().multiply(BigDecimal.valueOf(existingCartItem.getQuantity())));

            cartItemRepository.save(existingCartItem);
        }else{
            CartItem cartItem = new CartItem();
            cartItem.setUser(user);
            cartItem.setProduct(product);
            cartItem.setQuantity(request.getQuantity());
            cartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(request.getQuantity())));
            cartItemRepository.save(cartItem);
        }

        return true;

    }

    public boolean deleteItemFromCart(String userId, Long productId) {

        Optional<Product> productOpt = productRepository.findById(productId);
        Optional<User> userOpt = userRepository.findById(Long.valueOf(userId));

   if(productOpt.isPresent() && userOpt.isPresent()){
       cartItemRepository.deleteByUserAndProduct(userOpt.get() , productOpt.get());
       return true;

   }
return  false;

    }

    public List<CartItem> getCart(String userId){

        return userRepository.findById(Long.valueOf(userId)).map(cartItemRepository :: findByUser).orElseGet(List :: of);

    }

    public void clearCart(String userid) {

        cartItemRepository.deleteByUserId(Long.valueOf(userid));
    }
}
