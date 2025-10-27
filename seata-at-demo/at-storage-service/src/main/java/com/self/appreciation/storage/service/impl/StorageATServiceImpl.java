// storage-service/src/main/java/com/self/appreciation/service/impl/StorageTccServiceImpl.java
package com.self.appreciation.storage.service.impl;

import com.self.appreciation.storage.repository.StorageRepository;
import com.self.appreciation.storage.service.StorageATService;
import org.apache.seata.rm.tcc.api.LocalTCC;
import org.springframework.stereotype.Service;


@LocalTCC
@Service
public class StorageATServiceImpl implements StorageATService {

    private final StorageRepository storageRepository;

    public StorageATServiceImpl(StorageRepository storageRepository) {
        this.storageRepository = storageRepository;
    }

    @Override
    public void deductStorage(Long productId, Integer count) {
        // 实际项目中这里需要操作数据库，冻结库存
        // storageMapper.freezeInventory(productId, count);
        int i = storageRepository.deductStorage(productId, count);
        if (i <= 0) {
            throw new RuntimeException("库存不足");
        }
    }
}
