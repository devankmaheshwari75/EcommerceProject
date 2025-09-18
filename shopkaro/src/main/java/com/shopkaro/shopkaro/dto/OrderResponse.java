package com.shopkaro.shopkaro.dto;

import com.shopkaro.shopkaro.entities.OrderStatus;
import com.shopkaro.shopkaro.service.OrderService;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
@AllArgsConstructor
@Data
@NoArgsConstructor

public class OrderResponse {

    private Long id;
    private BigDecimal totalAmount;
    private OrderStatus orderStatus;
    private List<OrderItemDTO>  items;
    private LocalDateTime createdAt;





}
