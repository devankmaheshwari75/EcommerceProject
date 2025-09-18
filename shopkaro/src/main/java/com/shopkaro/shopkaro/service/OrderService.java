package com.shopkaro.shopkaro.service;

import com.shopkaro.shopkaro.dto.OrderItemDTO;
import com.shopkaro.shopkaro.dto.OrderResponse;
import com.shopkaro.shopkaro.dto.UserRequest;
import com.shopkaro.shopkaro.entities.*;
import com.shopkaro.shopkaro.repository.OrderRepository;
import com.shopkaro.shopkaro.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderService {

    private final CartService cartService;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public Optional<OrderResponse> createOrder(String userid) {

        // Validate for cart item
        List<CartItem> cartItems = cartService.getCart(userid);
        if(cartItems.isEmpty()){
            return Optional.empty();
        }

//        we will find the user

        Optional<User> userOptional =  userRepository.findById(Long.valueOf(userid));
        if(userOptional.isEmpty()){
            return Optional.empty();

        }
        User user  = userOptional.get();

//         calc total price
        BigDecimal totalPrice = cartItems.stream().map(CartItem :: getPrice).reduce(BigDecimal.ZERO , BigDecimal :: add);

        Order order  = new Order();
        order.setUser(user);
        order.setOrderStatus(OrderStatus.CONFIRMED);
        order.setTotalAmount(totalPrice);

      List<OrderItem> orderItems =   cartItems.stream().map(item -> new OrderItem(
              null,
              item.getProduct(),
              item.getQuantity(),
              item.getPrice(),
              order

      )).toList();

      order.setItems(orderItems);
      Order savedOrder = orderRepository.save(order);

      cartService.clearCart(userid);

      return Optional.of(mapOrderToOrderResponse(savedOrder));

    }

    public OrderResponse mapOrderToOrderResponse(Order order){


        return new OrderResponse(order.getId(),
                order.getTotalAmount(),
                order.getOrderStatus(),
                order.getItems().stream().map(item -> new OrderItemDTO(
                        item.getId(),
                        item.getProduct().getId(),
                        item.getQuantity(),
                        item.getPrice(),
                        item.getPrice().multiply(new BigDecimal(item.getQuantity()))
                        )).toList(),
                order.getCreatedAt()
        );


    }
}
