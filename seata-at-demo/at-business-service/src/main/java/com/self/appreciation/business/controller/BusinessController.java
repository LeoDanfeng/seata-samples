// business-service/src/main/java/com/self/appreciation/controller/BusinessController.java
package com.self.appreciation.business.controller;

import com.self.appreciation.business.service.BusinessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BusinessController {

    @Autowired
    private BusinessService businessService;

    @PostMapping("/purchase")
    public String purchase(@RequestParam Long userId,
                          @RequestParam Long productId,
                          @RequestParam Integer count) {
        try {
            businessService.purchase(userId, productId, count);
            return "Purchase success";
        } catch (Exception e) {
            return "Purchase failed: " + e.getMessage();
        }
    }
}
