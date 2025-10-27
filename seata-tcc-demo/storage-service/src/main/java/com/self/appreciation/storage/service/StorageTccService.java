package com.self.appreciation.storage.service;

import org.apache.seata.rm.tcc.api.BusinessActionContext;
import org.apache.seata.rm.tcc.api.LocalTCC;
import org.apache.seata.rm.tcc.api.TwoPhaseBusinessAction;

@LocalTCC
public interface StorageTccService {

    @TwoPhaseBusinessAction(name = "StorageTccService", commitMethod = "confirm", rollbackMethod = "cancel")
    void prepare(BusinessActionContext context, Long productId, Integer count);

    boolean confirm(BusinessActionContext context);

    boolean cancel(BusinessActionContext context);
}
