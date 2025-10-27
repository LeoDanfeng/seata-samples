// account-service/src/test/java/com/self/appreciation/account/service/impl/AccountTccServiceImplTest.java
package com.self.appreciation.account.service.impl;

import com.self.appreciation.account.entity.Account;
import com.self.appreciation.account.repository.AccountRepository;
import org.apache.seata.rm.tcc.api.BusinessActionContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.data.domain.Example;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AccountTccServiceImplTest {

    @InjectMocks
    private AccountTccServiceImpl accountTccService;

    @Mock
    private AccountRepository accountRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testPrepare_Success() {
        // Given
        Long userId = 1L;
        BigDecimal amount = new BigDecimal("50");
        Account account = new Account(userId, new BigDecimal("100"));
        account.setFrozenAmount(BigDecimal.ZERO);

        when(accountRepository.findOne(any(Example.class))).thenReturn(Optional.of(account));
        when(accountRepository.save(any(Account.class))).thenReturn(account);

        // When & Then
        assertDoesNotThrow(() -> accountTccService.prepare(null, userId, amount));

        assertEquals(new BigDecimal("50"), account.getFrozenAmount());
        verify(accountRepository, times(1)).save(account);
    }

    @Test
    void testPrepare_InsufficientBalance() {
        // Given
        Long userId = 1L;
        BigDecimal amount = new BigDecimal("150");
        Account account = new Account(userId, new BigDecimal("100"));
        account.setFrozenAmount(BigDecimal.ZERO);

        when(accountRepository.findOne(any(Example.class))).thenReturn(Optional.of(account));

        // When & Then
        assertThrows(RuntimeException.class, () -> accountTccService.prepare(null, userId, amount));
        verify(accountRepository, never()).save(any());
    }

    @Test
    void testConfirm_Success() {
        // Given
        String xid = "test-xid";
        Long userId = 1L;
        BigDecimal amount = new BigDecimal("50");

        Account account = new Account(userId, new BigDecimal("100"));
        account.setFrozenAmount(new BigDecimal("50"));

        BusinessActionContext context = new BusinessActionContext();
        context.setXid(xid);
        Map<String, Object> actionContext = new HashMap<>();
        actionContext.put("userId", userId);
        actionContext.put("amount", amount);
        context.setActionContext(actionContext);

        when(accountRepository.findOne(any(Example.class))).thenReturn(Optional.of(account));
        when(accountRepository.save(any(Account.class))).thenReturn(account);

        // When
        boolean result = accountTccService.confirm(context);

        // Then
        assertTrue(result);
        assertEquals(new BigDecimal("50"), account.getBalance());
        assertEquals(BigDecimal.ZERO, account.getFrozenAmount());
        verify(accountRepository, times(1)).save(account);
    }

    @Test
    void testCancel_Success() {
        // Given
        String xid = "test-xid";
        Long userId = 1L;
        BigDecimal amount = new BigDecimal("50");

        Account account = new Account(userId, new BigDecimal("100"));
        account.setFrozenAmount(new BigDecimal("50"));

        BusinessActionContext context = new BusinessActionContext();
        context.setXid(xid);
        Map<String, Object> actionContext = new HashMap<>();
        actionContext.put("userId", userId);
        actionContext.put("amount", amount);
        context.setActionContext(actionContext);

        when(accountRepository.findOne(any(Example.class))).thenReturn(Optional.of(account));
        when(accountRepository.save(any(Account.class))).thenReturn(account);

        // Mock prepare being called first
        accountTccService.prepare(null, userId, amount);

        // When
        boolean result = accountTccService.cancel(context);

        // Then
        assertTrue(result);
        assertEquals(new BigDecimal("100"), account.getBalance());
        assertEquals(BigDecimal.ZERO, account.getFrozenAmount());
        verify(accountRepository, times(2)).save(account);
    }
}
