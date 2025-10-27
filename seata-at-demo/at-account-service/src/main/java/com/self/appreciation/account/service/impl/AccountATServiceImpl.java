// account-service/src/main/java/com/self/appreciation/service/impl/AccountTccServiceImpl.java
package com.self.appreciation.account.service.impl;

import com.self.appreciation.account.repository.AccountRepository;
import com.self.appreciation.account.service.AccountATService;
import org.apache.seata.rm.tcc.api.LocalTCC;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@LocalTCC
@Service
public class AccountATServiceImpl implements AccountATService {

    private final AccountRepository accountRepository;

    public AccountATServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Transactional
    @Override
    public void deductBalance(Long userId, BigDecimal amount) {
        // 实际项目中这里需要操作数据库，冻结用户账户资金
        int i = accountRepository.deductBalance(userId, amount);
        if (i <= 0) {
            throw new RuntimeException("Account deduct error: deduct balance failed for user " + userId);
        }
    }
}
