package com.self.appreciation.storage.repository;

import com.self.appreciation.storage.entity.Storage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

public interface StorageRepository extends JpaRepository<Storage, Long> {

    Storage findByProductId(Long productId);

    @Transactional
    @Modifying
    @Query("update Storage set frozenStock = frozenStock + ?2 where productId = ?1 and totalStock - frozenStock >= ?2")
    int freezeStock(Long productId, Integer count);

    @Transactional
    @Modifying
    @Query("update Storage set frozenStock = frozenStock + ?2 where productId = ?1")
    void freezeStockNoCheck(Long productId, Integer count);

    @Transactional
    @Modifying
    @Query("update Storage set totalStock = totalStock - ?2, frozenStock = frozenStock - ?2  where productId = ?1 and frozenStock >= ?2")
    int deductStock(Long productId, Integer count);

    @Transactional
    @Modifying
    @Query("update Storage set frozenStock = frozenStock - ?2  where productId = ?1 and frozenStock >= ?2")
    int cancelFreeze(Long productId, Integer count);
}
