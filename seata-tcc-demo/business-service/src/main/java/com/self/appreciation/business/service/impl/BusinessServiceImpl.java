// business-service/src/main/java/com/self/appreciation/business/service/impl/BusinessServiceImpl.java
package com.self.appreciation.business.service.impl;

import com.self.appreciation.business.service.BusinessService;
import com.self.appreciation.commons.api.AccountTccServiceApi;
import com.self.appreciation.commons.api.OrderTccServiceApi;
import com.self.appreciation.commons.api.StorageTccServiceApi;
import org.apache.seata.spring.annotation.GlobalTransactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class BusinessServiceImpl implements BusinessService {

    private final StorageTccServiceApi storageTccServiceApi;
    private final AccountTccServiceApi accountTccServiceApi;
    private final OrderTccServiceApi orderTccServiceApi;

    public BusinessServiceImpl(StorageTccServiceApi storageTccServiceApi, AccountTccServiceApi accountTccServiceApi, OrderTccServiceApi orderTccServiceApi) {
        this.storageTccServiceApi = storageTccServiceApi;
        this.accountTccServiceApi = accountTccServiceApi;
        this.orderTccServiceApi = orderTccServiceApi;
    }


    @Override
    @GlobalTransactional
    public void purchase(Long userId, Long productId, Integer count) {
        System.out.println("Starting global transaction...");

        // 1. 冻结库存
        storageTccServiceApi.deductStorage(productId, count);

        // 2. 计算金额并冻结账户资金
        BigDecimal amount = calculateAmount(productId, count);
        accountTccServiceApi.deductAccountBalance(userId, amount);

        // 3. 创建订单
        orderTccServiceApi.createOrder(userId, productId, amount, count);

        System.out.println("Global transaction completed successfully!");
    }

    private BigDecimal calculateAmount(Long productId, Integer count) {
        // 简单模拟计算金额
        return new BigDecimal("100").multiply(new BigDecimal(count));
    }
}
