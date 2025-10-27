// account-service/src/main/java/com/self/appreciation/service/impl/AccountTccServiceImpl.java
package com.self.appreciation.account.service.impl;

import com.self.appreciation.account.entity.Account;
import com.self.appreciation.account.repository.AccountRepository;
import com.self.appreciation.account.service.AccountTccService;
import org.apache.seata.rm.tcc.api.BusinessActionContext;
import org.apache.seata.rm.tcc.api.BusinessActionContextParameter;
import org.apache.seata.rm.tcc.api.TwoPhaseBusinessAction;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class AccountTccServiceImpl implements AccountTccService {

    private final AccountRepository accountRepository;

    public AccountTccServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @TwoPhaseBusinessAction(name = "accountTccAction", commitMethod = "confirm", rollbackMethod = "cancel")
    @Override
    public void prepare(BusinessActionContext context,
                        @BusinessActionContextParameter(paramName = "userId") Long userId,
                        @BusinessActionContextParameter(paramName = "amount") BigDecimal amount) {
        System.out.println("prepare");
        // 实际项目中这里需要操作数据库，冻结用户账户资金
        // accountMapper.freezeBalance(userId, amount);
        int i = accountRepository.freezeBalance(userId, amount);
        if (i <= 0) {
            // 余额不足也冻结资金，因为抛出异常后会回滚
            accountRepository.freezeBalanceNoCheck(userId, amount);
            throw new RuntimeException("冻结用户账户资金失败");
        }
    }

    @Override
    public boolean confirm(BusinessActionContext context) {
        System.out.println("confirm");
        Object userIdObj = context.getActionContext("userId");
        Object amountObj = context.getActionContext().get("amount");
        if (userIdObj != null) {
            System.out.println("userIdObj class: " + userIdObj.getClass().getName());
        }
        if (amountObj != null) {
            System.out.println("amountObj class: " + amountObj.getClass().getName());
        }
        Long userId = userIdObj instanceof Number ?
                ((Number) userIdObj).longValue() : null;
        BigDecimal amount = amountObj instanceof Number ?
                new BigDecimal(amountObj.toString()) : null;
        if (userId == null || amount == null) {
            System.out.println("获取BusinessActionContextParameter失败");
            return true;
        }
        int i = accountRepository.deductBalance(userId, amount);
        if (i <= 0) {
            throw new RuntimeException("扣除用户账户资金失败");
        }
        // 标记事务已处理
        return true;
    }

    @Override
    public boolean cancel(BusinessActionContext context) {
        System.out.println("cancel");
        Object userIdObj = context.getActionContext("userId");
        Object amountObj = context.getActionContext().get("amount");
        if (userIdObj != null) {
            System.out.println("userIdObj class: " + userIdObj.getClass().getName());
        }
        if (amountObj != null) {
            System.out.println("amountObj class: " + amountObj.getClass().getName());
        }
        Long userId = userIdObj instanceof Number ?
                ((Number) userIdObj).longValue() : null;
        BigDecimal amount = amountObj instanceof Number ?
                new BigDecimal(amountObj.toString()) : null;
        if (userId == null || amount == null) {
            System.out.println("获取BusinessActionContextParameter失败");
            return true;
        }
        int i = accountRepository.cancelFreeze(userId, amount);
        if (i <= 0) {
            throw new RuntimeException("取消冻结用户账户资金失败");
        }
        return true;
    }
}
