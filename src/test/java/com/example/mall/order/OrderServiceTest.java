package com.example.mall.order;

import com.example.mall.promotion.PromotionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

/**
 * OrderService 单元测试 - 重点测试满减优惠集成
 */
@SpringBootTest
class OrderServiceTest {

    @Autowired
    private OrderService orderService;

    @Autowired
    private PromotionService promotionService;

    /**
     * 测试创建订单时自动计算满减优惠
     * 订单金额 250元,应享受满200减30优惠
     */
    @Test
    void testCreateOrder_WithDiscount_250Yuan() {
        // Given: 创建订单,金额250元(25000分)
        Order order = new Order();
        order.setOrderSn("TEST-" + System.currentTimeMillis());
        order.setProductIds(Arrays.asList(1L, 2L));
        order.setTotalAmount(25000);
        order.setCreatedAt(LocalDateTime.now());
        
        // When: 创建订单
        Order savedOrder = orderService.create(order);
        
        // Then: 验证优惠计算正确
        assertNotNull(savedOrder);
        assertNotNull(savedOrder.getId());
        assertEquals(25000, savedOrder.getTotalAmount(), "原始金额应为25000分");
        assertEquals(3000, savedOrder.getDiscountAmount(), "优惠金额应为3000分(满200减30)");
        assertEquals(22000, savedOrder.getFinalAmount(), "最终金额应为22000分");
        assertEquals("满200元减30元", savedOrder.getAppliedRule());
    }

    /**
     * 测试创建订单 - 不满足满减条件
     * 订单金额 150元,不享受优惠
     */
    @Test
    void testCreateOrder_NoDiscount_150Yuan() {
        // Given: 创建订单,金额150元(15000分)
        Order order = new Order();
        order.setOrderSn("TEST-" + System.currentTimeMillis());
        order.setProductIds(Arrays.asList(1L));
        order.setTotalAmount(15000);
        order.setCreatedAt(LocalDateTime.now());
        
        // When: 创建订单
        Order savedOrder = orderService.create(order);
        
        // Then: 验证不享受优惠
        assertNotNull(savedOrder);
        assertEquals(15000, savedOrder.getTotalAmount());
        assertEquals(0, savedOrder.getDiscountAmount(), "不满足条件,优惠应为0");
        assertEquals(15000, savedOrder.getFinalAmount());
        assertNull(savedOrder.getAppliedRule());
    }

    /**
     * 测试创建订单 - 满足多个档位选最优
     * 订单金额 550元,应享受满500减80(而非满200减30)
     */
    @Test
    void testCreateOrder_BestDiscount_550Yuan() {
        // Given: 创建订单,金额550元(55000分)
        Order order = new Order();
        order.setOrderSn("TEST-" + System.currentTimeMillis());
        order.setProductIds(Arrays.asList(1L, 2L, 3L));
        order.setTotalAmount(55000);
        order.setCreatedAt(LocalDateTime.now());
        
        // When: 创建订单
        Order savedOrder = orderService.create(order);
        
        // Then: 验证选择最优档位
        assertNotNull(savedOrder);
        assertEquals(55000, savedOrder.getTotalAmount());
        assertEquals(8000, savedOrder.getDiscountAmount(), "应选择优惠更大的满500减80");
        assertEquals(47000, savedOrder.getFinalAmount());
        assertEquals("满500元减80元", savedOrder.getAppliedRule());
    }

    /**
     * 测试创建订单 - 金额刚好达到门槛
     * 订单金额 200元,应享受满200减30
     */
    @Test
    void testCreateOrder_ExactThreshold_200Yuan() {
        // Given: 创建订单,金额刚好200元(20000分)
        Order order = new Order();
        order.setOrderSn("TEST-" + System.currentTimeMillis());
        order.setProductIds(Arrays.asList(1L));
        order.setTotalAmount(20000);
        order.setCreatedAt(LocalDateTime.now());
        
        // When: 创建订单
        Order savedOrder = orderService.create(order);
        
        // Then: 验证享受优惠
        assertNotNull(savedOrder);
        assertEquals(20000, savedOrder.getTotalAmount());
        assertEquals(3000, savedOrder.getDiscountAmount());
        assertEquals(17000, savedOrder.getFinalAmount());
        assertEquals("满200元减30元", savedOrder.getAppliedRule());
    }

    /**
     * 测试创建订单 - 高额订单
     * 订单金额 6000元,应享受满5000减800
     */
    @Test
    void testCreateOrder_HighAmount_6000Yuan() {
        // Given: 创建订单,金额6000元(600000分)
        Order order = new Order();
        order.setOrderSn("TEST-" + System.currentTimeMillis());
        order.setProductIds(Arrays.asList(1L, 2L, 3L, 4L, 5L));
        order.setTotalAmount(600000);
        order.setCreatedAt(LocalDateTime.now());
        
        // When: 创建订单
        Order savedOrder = orderService.create(order);
        
        // Then: 验证享受最高档优惠
        assertNotNull(savedOrder);
        assertEquals(600000, savedOrder.getTotalAmount());
        assertEquals(80000, savedOrder.getDiscountAmount(), "应享受满5000减800");
        assertEquals(520000, savedOrder.getFinalAmount());
        assertEquals("满5000元减800元", savedOrder.getAppliedRule());
    }

    /**
     * 测试创建订单 - 金额为0或负数应抛出异常
     */
    @Test
    void testCreateOrder_InvalidAmount_Zero() {
        // Given: 创建订单,金额为0
        Order order = new Order();
        order.setOrderSn("TEST-" + System.currentTimeMillis());
        order.setProductIds(Arrays.asList(1L));
        order.setTotalAmount(0);
        order.setCreatedAt(LocalDateTime.now());
        
        // When & Then: 应抛出异常
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> orderService.create(order)
        );
        assertEquals("订单金额必须大于0", exception.getMessage());
    }

    /**
     * 测试创建订单 - 金额为null应抛出异常
     */
    @Test
    void testCreateOrder_InvalidAmount_Null() {
        // Given: 创建订单,金额为null
        Order order = new Order();
        order.setOrderSn("TEST-" + System.currentTimeMillis());
        order.setProductIds(Arrays.asList(1L));
        order.setTotalAmount(null);
        order.setCreatedAt(LocalDateTime.now());
        
        // When & Then: 应抛出异常
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> orderService.create(order)
        );
        assertEquals("订单金额必须大于0", exception.getMessage());
    }

    /**
     * 测试查询订单列表 - 验证优惠信息正确显示
     */
    @Test
    void testListOrders_ShowsDiscountInfo() {
        // Given: 创建一个有优惠的订单
        Order order = new Order();
        order.setOrderSn("TEST-LIST-" + System.currentTimeMillis());
        order.setProductIds(Arrays.asList(1L, 2L));
        order.setTotalAmount(25000);
        order.setCreatedAt(LocalDateTime.now());
        Order savedOrder = orderService.create(order);
        
        // When: 查询订单列表
        java.util.List<Order> orders = orderService.listAll();
        
        // Then: 验证列表中包含优惠信息
        assertNotNull(orders);
        assertTrue(orders.size() > 0);
        
        // 查找刚创建的订单
        Order found = orders.stream()
            .filter(o -> o.getId().equals(savedOrder.getId()))
            .findFirst()
            .orElse(null);
        
        assertNotNull(found);
        assertEquals(25000, found.getTotalAmount());
        assertEquals(3000, found.getDiscountAmount());
        assertEquals(22000, found.getFinalAmount());
        assertEquals("满200元减30元", found.getAppliedRule());
    }
}
