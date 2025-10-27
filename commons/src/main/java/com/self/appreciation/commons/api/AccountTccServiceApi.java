// business-service/src/main/java/com/self/appreciation/business/feign/AccountTccServiceFeign.java
package com.self.appreciation.commons.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;

@FeignClient(name = "account-service")
public interface AccountTccServiceApi {

    @PostMapping("/account/deductAccountBalance")
    void deductAccountBalance(@RequestParam("userId") Long userId,
                              @RequestParam("amount") BigDecimal amount);

}
