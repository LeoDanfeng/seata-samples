// storage-service/src/main/java/com/self/appreciation/storage/entity/Storage.java
package com.self.appreciation.storage.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "t_storage")
public class Storage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long productId;
    private Integer totalStock;      // 总库存
    private Integer frozenStock;     // 冻结库存

    // 构造函数
    public Storage() {}

    public Storage(Long productId, Integer totalStock) {
        this.productId = productId;
        this.totalStock = totalStock;
        this.frozenStock = 0;
    }

    // Getter和Setter方法
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public Integer getTotalStock() { return totalStock; }
    public void setTotalStock(Integer totalStock) { this.totalStock = totalStock; }

    public Integer getFrozenStock() { return frozenStock; }
    public void setFrozenStock(Integer frozenStock) { this.frozenStock = frozenStock; }
}
