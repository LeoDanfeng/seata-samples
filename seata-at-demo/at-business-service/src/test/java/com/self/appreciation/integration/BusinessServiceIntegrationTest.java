// business-service/src/test/java/com/self/appreciation/integration/BusinessServiceIntegrationTest.java
package com.self.appreciation.integration;

import com.self.appreciation.BusinessApplication;
import com.self.appreciation.business.service.BusinessService;
import com.self.appreciation.commons.api.AccountTccServiceApi;
import com.self.appreciation.commons.api.OrderTccServiceApi;
import com.self.appreciation.commons.api.StorageTccServiceApi;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@SpringBootTest(classes = BusinessApplication.class)
@ActiveProfiles("test")
public class BusinessServiceIntegrationTest {

    @Autowired
    private BusinessService businessService;

    @MockBean
    private StorageTccServiceApi storageTccServiceApi;

    @MockBean
    private AccountTccServiceApi accountTccServiceApi;

    @MockBean
    private OrderTccServiceApi orderTccServiceApi;

    private static final Long TEST_USER_ID = 1L;
    private static final Long TEST_PRODUCT_ID = 1L;
    private static final Integer TEST_COUNT = 2;
    private static final BigDecimal TEST_AMOUNT = new BigDecimal("200");

    @BeforeEach
    void setUp() {
        // 重置mock对象的调用计数
        reset(storageTccServiceApi, accountTccServiceApi, orderTccServiceApi);
    }

    /**
     * 测试正常购买流程 - 所有服务都成功执行
     */
    @Test
    void testPurchaseSuccess() {
        // 配置mock行为
        doNothing().when(storageTccServiceApi).deductStorage(TEST_PRODUCT_ID, TEST_COUNT);
        doNothing().when(accountTccServiceApi).deductAccountBalance(TEST_USER_ID, TEST_AMOUNT);
        doNothing().when(orderTccServiceApi).createOrder(TEST_USER_ID, TEST_PRODUCT_ID, TEST_AMOUNT, TEST_COUNT);

        // 执行测试
        assertDoesNotThrow(() -> {
            businessService.purchase(TEST_USER_ID, TEST_PRODUCT_ID, TEST_COUNT);
        });

        // 验证所有服务都被正确调用
        verify(storageTccServiceApi, times(1)).deductStorage(TEST_PRODUCT_ID, TEST_COUNT);
        verify(accountTccServiceApi, times(1)).deductAccountBalance(TEST_USER_ID, TEST_AMOUNT);
        verify(orderTccServiceApi, times(1)).createOrder(TEST_USER_ID, TEST_PRODUCT_ID, TEST_AMOUNT, TEST_COUNT);
    }

    /**
     * 测试购买失败场景 - 库存不足导致回滚
     */
    @Test
    void testPurchaseRollbackWhenStorageInsufficient() {
        // 配置库存服务抛出异常
        doThrow(new RuntimeException("库存不足")).when(storageTccServiceApi).deductStorage(TEST_PRODUCT_ID, TEST_COUNT);

        // 执行测试，期望抛出异常
        assertThrows(RuntimeException.class, () -> {
            businessService.purchase(TEST_USER_ID, TEST_PRODUCT_ID, TEST_COUNT);
        });

        // 验证只有库存服务被调用，其他服务未被调用
        verify(storageTccServiceApi, times(1)).deductStorage(TEST_PRODUCT_ID, TEST_COUNT);
        verify(accountTccServiceApi, never()).deductAccountBalance(anyLong(), any(BigDecimal.class));
        verify(orderTccServiceApi, never()).createOrder(anyLong(), anyLong(), any(BigDecimal.class), anyInt());
    }

    /**
     * 测试购买失败场景 - 账户余额不足导致回滚
     */
    @Test
    void testPurchaseRollbackWhenAccountInsufficient() {
        // 配置账户服务抛出异常
        doNothing().when(storageTccServiceApi).deductStorage(TEST_PRODUCT_ID, TEST_COUNT);
        doThrow(new RuntimeException("余额不足")).when(accountTccServiceApi).deductAccountBalance(TEST_USER_ID, TEST_AMOUNT);

        // 执行测试，期望抛出异常
        assertThrows(RuntimeException.class, () -> {
            businessService.purchase(TEST_USER_ID, TEST_PRODUCT_ID, TEST_COUNT);
        });

        // 验证库存和账户服务被调用，订单服务未被调用
        verify(storageTccServiceApi, times(1)).deductStorage(TEST_PRODUCT_ID, TEST_COUNT);
        verify(accountTccServiceApi, times(1)).deductAccountBalance(TEST_USER_ID, TEST_AMOUNT);
        verify(orderTccServiceApi, never()).createOrder(anyLong(), anyLong(), any(BigDecimal.class), anyInt());
    }
}
