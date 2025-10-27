// storage-service/src/main/java/com/self/appreciation/service/StorageTccService.java
package com.self.appreciation.storage.service;

public interface StorageATService {

    void deductStorage(Long productId, Integer count);
}
