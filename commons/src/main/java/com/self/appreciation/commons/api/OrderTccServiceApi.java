// business-service/src/main/java/com/self/appreciation/business/feign/OrderTccServiceFeign.java
package com.self.appreciation.commons.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;

@FeignClient(name = "order-service")
public interface OrderTccServiceApi {

    @PostMapping("/order/createOrder")
    void createOrder(@RequestParam("userId") Long userId,
                     @RequestParam("productId") Long productId,
                     @RequestParam("amount") BigDecimal amount,
                     @RequestParam("count") Integer count);

}
