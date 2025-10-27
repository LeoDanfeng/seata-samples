// business-service/src/main/java/com/self/appreciation/service/BusinessService.java
package com.self.appreciation.business.service;

import java.math.BigDecimal;

public interface BusinessService {
    void purchase(Long userId, Long productId, Integer count);
}
