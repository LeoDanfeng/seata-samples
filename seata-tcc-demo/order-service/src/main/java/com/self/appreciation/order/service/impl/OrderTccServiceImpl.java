// order-service/src/main/java/com/self/appreciation/service/impl/OrderTccServiceImpl.java
package com.self.appreciation.order.service.impl;

import com.self.appreciation.order.entity.Order;
import com.self.appreciation.order.repository.OrderRepository;
import com.self.appreciation.order.service.OrderTccService;
import org.apache.seata.core.context.RootContext;
import org.apache.seata.rm.tcc.api.BusinessActionContext;
import org.apache.seata.rm.tcc.api.TwoPhaseBusinessAction;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OrderTccServiceImpl implements OrderTccService {

    private final Map<String, Long> orderIdMap = new ConcurrentHashMap<>();

    private final OrderRepository orderRepository;

    public OrderTccServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @TwoPhaseBusinessAction(name = "orderTccAction", commitMethod = "confirm", rollbackMethod = "cancel")
    @Override
    public void prepare(BusinessActionContext context, Long userId, Long productId, BigDecimal amount, Integer count) {
        System.out.println("prepare");
        // 实际项目中这里需要操作数据库，创建订单记录
        // orderMapper.createOrder(userId, productId, amount, count);
        Order order = new Order(userId, productId, amount, count);
        Order saved = orderRepository.save(order);
        System.out.println("orderId:" + saved.getId());
        orderIdMap.put(context.getXid(), saved.getId());
    }

    @Override
    public boolean confirm(BusinessActionContext context) {
        System.out.println("confirm");
        Long orderId = orderIdMap.remove(context.getXid());
        System.out.println("orderId: " + orderId);
        orderRepository.updateStatus(orderId, "CONFIRMED");
        return true;
    }

    @Override
    public boolean cancel(BusinessActionContext context) {
        System.out.println("cancel");
        Long orderId = orderIdMap.remove(context.getXid());
        System.out.println("orderId: " + orderId);
        orderRepository.updateStatus(orderId, "CANCELLED");
        return true;
    }
}
