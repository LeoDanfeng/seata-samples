package com.self.appreciation.order.api;

import com.self.appreciation.commons.api.OrderTccServiceApi;
import com.self.appreciation.order.service.OrderTccService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
public class OrderApiImpl implements OrderTccServiceApi {

    private final OrderTccService orderTccService;

    public OrderApiImpl(OrderTccService orderTccService) {
        this.orderTccService = orderTccService;
    }

    @PostMapping("/order/createOrder")
    @Override
    public void createOrder(Long userId, Long productId, BigDecimal amount, Integer count) {
        orderTccService.prepare(null, userId, productId, amount, count);
    }
}
