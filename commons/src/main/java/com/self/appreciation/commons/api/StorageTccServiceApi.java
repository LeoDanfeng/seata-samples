// business-service/src/main/java/com/self/appreciation/business/feign/StorageTccServiceFeign.java
package com.self.appreciation.commons.api;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "storage-service")
public interface StorageTccServiceApi {

    @PostMapping("/storage/deductStorage")
    void deductStorage(@RequestParam("productId") Long productId,
                @RequestParam("count") Integer count);
}
