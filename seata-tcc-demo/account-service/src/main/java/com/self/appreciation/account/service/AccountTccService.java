// account-service/src/main/java/com/self/appreciation/service/AccountTccService.java
package com.self.appreciation.account.service;

import org.apache.seata.rm.tcc.api.BusinessActionContext;
import org.apache.seata.rm.tcc.api.LocalTCC;

import java.math.BigDecimal;

@LocalTCC
public interface AccountTccService {

    void prepare(BusinessActionContext context, Long userId, BigDecimal amount);

    boolean confirm(BusinessActionContext context);

    boolean cancel(BusinessActionContext context);
}
