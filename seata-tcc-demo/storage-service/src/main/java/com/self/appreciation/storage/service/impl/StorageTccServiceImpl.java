package com.self.appreciation.storage.service.impl;

import com.self.appreciation.storage.repository.StorageRepository;
import com.self.appreciation.storage.service.StorageTccService;
import org.apache.seata.rm.tcc.api.BusinessActionContext;
import org.apache.seata.rm.tcc.api.BusinessActionContextParameter;
import org.springframework.stereotype.Service;

@Service
public class StorageTccServiceImpl implements StorageTccService {

    private final StorageRepository storageRepository;

    public StorageTccServiceImpl(StorageRepository storageRepository) {
        this.storageRepository = storageRepository;
    }

    @Override
    public void prepare(BusinessActionContext context, @BusinessActionContextParameter(paramName = "productId") Long productId, @BusinessActionContextParameter(paramName = "count") Integer count) {
        System.out.println("prepare");
        int i = storageRepository.freezeStock(productId, count);
        if (i <= 0) {
            storageRepository.freezeStockNoCheck(productId, count);
            throw new RuntimeException("库存不足");
        }
    }

    @Override
    public boolean confirm(BusinessActionContext context) {
        System.out.println("confirm");
        Object productIdObj = context.getActionContext("productId");
        Object countObj = context.getActionContext().get("count");
        if (productIdObj != null) {
            System.out.println("productIdObj class: " + productIdObj.getClass().getName());
        }
        if (countObj != null) {
            System.out.println("countObj class: " + countObj.getClass().getName());
        }
        Long productId = productIdObj instanceof Number ?
                ((Number) productIdObj).longValue() : null;
        Integer count = countObj instanceof Number ?
                ((Number) countObj).intValue() : null;
        if (productId == null || count == null) {
            System.out.println("获取BusinessActionContextParameter失败");
            return true;
        }

        int i = storageRepository.deductStock(productId, count);
        if (i <= 0) {
            throw new RuntimeException("库存扣减失败");
        }
        return true;
    }

    @Override
    public boolean cancel(BusinessActionContext context) {
        System.out.println("cancel");
        Object productIdObj = context.getActionContext("productId");
        Object countObj = context.getActionContext().get("count");
        if (productIdObj != null) {
            System.out.println("productIdObj class: " + productIdObj.getClass().getName());
        }
        if (countObj != null) {
            System.out.println("countObj class: " + countObj.getClass().getName());
        }
        Long productId = productIdObj instanceof Number ?
                ((Number) productIdObj).longValue() : null;
        Integer count = countObj instanceof Number ?
                ((Number) countObj).intValue() : null;
        if (productId == null || count == null) {
            System.out.println("获取BusinessActionContextParameter失败");
            return true;
        }
        int i = storageRepository.cancelFreeze(productId, count);
        if (i <= 0) {
            throw new RuntimeException("库存取消冻结失败");
        }
        return true;
    }
}
