package com.self.appreciation.order.api;

import com.self.appreciation.commons.api.OrderTccServiceApi;
import com.self.appreciation.order.service.OrderATService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
public class OrderApiImpl implements OrderTccServiceApi {

    private final OrderATService orderATService;

    public OrderApiImpl(OrderATService orderATService) {
        this.orderATService = orderATService;
    }

    @PostMapping("/order/createOrder")
    @Override
    public void createOrder(Long userId, Long productId, BigDecimal amount, Integer count) {
        orderATService.createOrder(userId, productId, amount, count);
    }
}
