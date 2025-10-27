package com.self.appreciation.storage.api;

import com.self.appreciation.commons.api.StorageTccServiceApi;
import com.self.appreciation.storage.service.StorageATService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StorageApiImpl implements StorageTccServiceApi {

    private final StorageATService storageATService;

    public StorageApiImpl(StorageATService storageATService) {
        this.storageATService = storageATService;
    }

    @PostMapping("/storage/deductStorage")
    @Override
    public void deductStorage(Long productId, Integer count) {
        storageATService.deductStorage(productId, count);
    }
}
