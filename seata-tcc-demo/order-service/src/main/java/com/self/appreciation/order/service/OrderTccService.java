// order-service/src/main/java/com/self/appreciation/service/OrderTccService.java
package com.self.appreciation.order.service;

import org.apache.seata.rm.tcc.api.BusinessActionContext;
import org.apache.seata.rm.tcc.api.LocalTCC;

import java.math.BigDecimal;

@LocalTCC
public interface OrderTccService {

    void prepare(BusinessActionContext context,Long userId, Long productId, BigDecimal amount, Integer count);

    boolean confirm(BusinessActionContext context);

    boolean cancel(BusinessActionContext context);
}
