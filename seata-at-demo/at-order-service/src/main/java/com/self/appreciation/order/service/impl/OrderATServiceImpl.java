// order-service/src/main/java/com/self/appreciation/service/impl/OrderTccServiceImpl.java
package com.self.appreciation.order.service.impl;

import com.self.appreciation.order.entity.Order;
import com.self.appreciation.order.repository.OrderRepository;
import com.self.appreciation.order.service.OrderATService;
import org.apache.seata.rm.tcc.api.LocalTCC;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@LocalTCC
@Service
public class OrderATServiceImpl implements OrderATService {


    private final OrderRepository orderRepository;


    public OrderATServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public void createOrder(Long userId, Long productId, BigDecimal amount, Integer count) {
        Order order = new Order(userId, productId, amount, count);
        orderRepository.save(order);
    }

}
