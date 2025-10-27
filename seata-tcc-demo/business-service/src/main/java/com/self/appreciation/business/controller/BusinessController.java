// business-service/src/main/java/com/self/appreciation/controller/BusinessController.java
package com.self.appreciation.business.controller;

import com.self.appreciation.business.service.BusinessService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BusinessController {

    private static final Logger logger = LoggerFactory.getLogger(BusinessController.class);

    @Autowired
    private BusinessService businessService;

    @PostMapping("/purchase")
    public String purchase(@RequestParam Long userId,
                           @RequestParam Long productId,
                           @RequestParam Integer count) {
        try {
            logger.info("userId: {}, productId: {}, count: {}", userId, productId, count);
            businessService.purchase(userId, productId, count);
            return "Purchase success";
        } catch (Exception e) {
            return "Purchase failed: " + e.getMessage();
        }
    }
}
