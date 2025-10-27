// account-service/src/main/java/com/self/appreciation/service/AccountTccService.java
package com.self.appreciation.account.service;

import java.math.BigDecimal;

public interface AccountATService {

    void deductBalance(Long userId, BigDecimal amount);

}
