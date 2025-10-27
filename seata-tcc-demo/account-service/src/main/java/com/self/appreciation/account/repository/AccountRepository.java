package com.self.appreciation.account.repository;

import com.self.appreciation.account.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {

    Account findByUserId(Long userId);

    @Transactional
    @Modifying
    @Query("update Account set frozenAmount = frozenAmount + ?2 where userId = ?1 and balance - frozenAmount >= ?2")
    int freezeBalance(Long userId, BigDecimal amount);

    @Transactional
    @Modifying
    @Query("update Account set frozenAmount = frozenAmount + ?2 where userId = ?1")
    void freezeBalanceNoCheck(Long userId, BigDecimal amount);

    @Transactional
    @Modifying
    @Query("update Account set balance = balance - ?2, frozenAmount = frozenAmount - ?2 where userId = ?1 and frozenAmount >= ?2")
    int deductBalance(Long userId, BigDecimal amount);

    @Transactional
    @Modifying
    @Query("update Account set  frozenAmount = frozenAmount - ?2 where userId = ?1 and frozenAmount >= ?2")
    int cancelFreeze(Long userId, BigDecimal amount);
}
