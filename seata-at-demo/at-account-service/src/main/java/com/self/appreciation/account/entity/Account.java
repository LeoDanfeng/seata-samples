// account-service/src/main/java/com/self/appreciation/account/entity/Account.java
package com.self.appreciation.account.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;


@Entity
@Table(name = "t_account")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private BigDecimal balance;        // 总余额
    private BigDecimal frozenAmount;   // 冻结金额

    // 构造函数
    public Account() {}

    public Account(Long userId, BigDecimal balance) {
        this.userId = userId;
        this.balance = balance;
        this.frozenAmount = BigDecimal.ZERO;
    }

    // Getter和Setter方法
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }

    public BigDecimal getFrozenAmount() { return frozenAmount; }
    public void setFrozenAmount(BigDecimal frozenAmount) { this.frozenAmount = frozenAmount; }
}
