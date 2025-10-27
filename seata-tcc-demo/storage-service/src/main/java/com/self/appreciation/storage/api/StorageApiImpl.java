package com.self.appreciation.storage.api;

import com.self.appreciation.commons.api.StorageTccServiceApi;
import com.self.appreciation.storage.service.StorageTccService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StorageApiImpl implements StorageTccServiceApi {

    private final StorageTccService storageTccService;

    public StorageApiImpl(StorageTccService storageTccService) {
        this.storageTccService = storageTccService;
    }

    @PostMapping("/storage/deductStorage")
    @Override
    public void deductStorage(Long productId, Integer count) {
        storageTccService.prepare(null, productId, count);
    }
}
