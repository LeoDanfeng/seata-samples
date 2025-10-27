// order-service/src/main/java/com/self/appreciation/order/entity/Order.java
package com.self.appreciation.order.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "t_order")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private Long productId;
    private BigDecimal amount;
    private Integer count;
    private String status;           // "PREPARE", "CONFIRMED", "CANCELLED"
    private LocalDateTime createTime;

    // 构造函数
    public Order() {}

    public Order(Long userId, Long productId, BigDecimal amount, Integer count) {
        this.userId = userId;
        this.productId = productId;
        this.amount = amount;
        this.count = count;
        this.status = "CONFIRMED";
        this.createTime = LocalDateTime.now();
    }

    // Getter和Setter方法
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public Integer getCount() { return count; }
    public void setCount(Integer count) { this.count = count; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
}
