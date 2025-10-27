package com.self.appreciation.account.api;

import com.self.appreciation.account.service.AccountATService;
import com.self.appreciation.commons.api.AccountTccServiceApi;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;


@RestController
public class AccountApiImpl implements AccountTccServiceApi {

    private final AccountATService accountATService;

    public AccountApiImpl(AccountATService accountATService) {
        this.accountATService = accountATService;
    }

    @PostMapping("/account/deductAccountBalance")
    @Override
    public void deductAccountBalance(Long userId, BigDecimal amount) {
        accountATService.deductBalance(userId, amount);
    }
}
