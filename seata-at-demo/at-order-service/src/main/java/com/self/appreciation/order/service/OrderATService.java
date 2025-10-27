// order-service/src/main/java/com/self/appreciation/service/OrderTccService.java
package com.self.appreciation.order.service;

import java.math.BigDecimal;

public interface OrderATService {

    void createOrder(Long userId, Long productId, BigDecimal amount, Integer count);
}
