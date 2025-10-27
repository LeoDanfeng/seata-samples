package com.self.appreciation.account.api;

import com.self.appreciation.account.service.AccountTccService;
import com.self.appreciation.commons.api.AccountTccServiceApi;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;


@RestController
public class AccountApiImpl implements AccountTccServiceApi {

    private final AccountTccService accountTccService;

    public AccountApiImpl(AccountTccService accountTccService) {
        this.accountTccService = accountTccService;
    }

    @PostMapping("/account/deductAccountBalance")
    @Override
    public void deductAccountBalance(Long userId, BigDecimal amount) {
        accountTccService.prepare(null, userId, amount);
    }
}
