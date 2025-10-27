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
    @Query("update Storage set totalStock = totalStock - ?2 where productId = ?1 and totalStock >= ?2")
    int deductStorage(Long productId, Integer count);
}
