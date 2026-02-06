package com.example.mall.promotion;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

/**
 * PromotionService 单元测试
 * 测试场景基于 PRD 文档和用户故事 US-001 的验收标准
 */
@SpringBootTest
class PromotionServiceTest {

    @Autowired
    private PromotionService promotionService;

    /**
     * US-001 验收标准: 订单金额满足满减条件 - 基础档位
     * 订单原始金额为 250.00 元(25000分)
     * 应匹配到"满200减30"档位
     * 优惠金额为 30.00 元(3000分)
     * 最终支付金额为 220.00 元(22000分)
     */
    @Test
    void testCalculateDiscount_BasicTier_250Yuan() {
        // Given: 订单金额 250 元 = 25000 分
        Integer originalAmount = 25000;
        
        // When: 计算优惠
        DiscountResult result = promotionService.calculateDiscount(originalAmount);
        
        // Then: 验证结果
        assertNotNull(result);
        assertEquals(25000, result.getOriginalAmount(), "原始金额应为25000分");
        assertEquals(3000, result.getDiscountAmount(), "优惠金额应为3000分(30元)");
        assertEquals(22000, result.getFinalAmount(), "最终金额应为22000分(220元)");
        assertEquals("满200元减30元", result.getAppliedRule(), "应匹配满200减30档位");
    }

    /**
     * US-001 验收标准: 订单金额满足多个档位 - 选择最优
     * 订单原始金额为 550.00 元(55000分)
     * 应匹配到"满500减80"档位(而非满200减30)
     * 优惠金额为 80.00 元(8000分)
     * 最终支付金额为 470.00 元(47000分)
     */
    @Test
    void testCalculateDiscount_MultipleTiers_550Yuan() {
        // Given: 订单金额 550 元 = 55000 分
        Integer originalAmount = 55000;
        
        // When: 计算优惠
        DiscountResult result = promotionService.calculateDiscount(originalAmount);
        
        // Then: 验证应选择最优档位
        assertNotNull(result);
        assertEquals(55000, result.getOriginalAmount());
        assertEquals(8000, result.getDiscountAmount(), "应选择优惠更大的满500减80");
        assertEquals(47000, result.getFinalAmount());
        assertEquals("满500元减80元", result.getAppliedRule());
    }

    /**
     * US-001 验收标准: 订单金额不满足任何满减条件
     * 订单原始金额为 150.00 元(15000分)
     * 不应用任何满减优惠
     * 优惠金额为 0.00 元
     * 最终支付金额为 150.00 元(15000分)
     */
    @Test
    void testCalculateDiscount_NoDiscount_150Yuan() {
        // Given: 订单金额 150 元 = 15000 分
        Integer originalAmount = 15000;
        
        // When: 计算优惠
        DiscountResult result = promotionService.calculateDiscount(originalAmount);
        
        // Then: 不应用任何优惠
        assertNotNull(result);
        assertEquals(15000, result.getOriginalAmount());
        assertEquals(0, result.getDiscountAmount(), "不满足任何档位,优惠应为0");
        assertEquals(15000, result.getFinalAmount());
        assertNull(result.getAppliedRule(), "不应用任何规则");
    }

    /**
     * US-001 验收标准: 订单金额刚好达到门槛
     * 订单原始金额为 200.00 元(20000分)
     * 应匹配到"满200减30"档位
     * 优惠金额为 30.00 元(3000分)
     * 最终支付金额为 170.00 元(17000分)
     */
    @Test
    void testCalculateDiscount_ExactThreshold_200Yuan() {
        // Given: 订单金额刚好 200 元 = 20000 分
        Integer originalAmount = 20000;
        
        // When: 计算优惠
        DiscountResult result = promotionService.calculateDiscount(originalAmount);
        
        // Then: 应享受满200减30优惠
        assertNotNull(result);
        assertEquals(20000, result.getOriginalAmount());
        assertEquals(3000, result.getDiscountAmount());
        assertEquals(17000, result.getFinalAmount());
        assertEquals("满200元减30元", result.getAppliedRule());
    }

    /**
     * US-001 验收标准: 订单金额差1分不满足门槛
     * 订单原始金额为 199.99 元(19999分)
     * 不应用任何满减优惠
     * 最终支付金额为 199.99 元(19999分)
     */
    @Test
    void testCalculateDiscount_OneCentBelow_19999Cent() {
        // Given: 订单金额 199.99 元 = 19999 分
        Integer originalAmount = 19999;
        
        // When: 计算优惠
        DiscountResult result = promotionService.calculateDiscount(originalAmount);
        
        // Then: 差1分不满足,不应用优惠
        assertNotNull(result);
        assertEquals(19999, result.getOriginalAmount());
        assertEquals(0, result.getDiscountAmount(), "差1分不满足门槛");
        assertEquals(19999, result.getFinalAmount());
        assertNull(result.getAppliedRule());
    }

    /**
     * 测试最高档位: 满5000减800
     * 订单原始金额为 6000.00 元(600000分)
     */
    @Test
    void testCalculateDiscount_HighestTier_6000Yuan() {
        // Given: 订单金额 6000 元 = 600000 分
        Integer originalAmount = 600000;
        
        // When: 计算优惠
        DiscountResult result = promotionService.calculateDiscount(originalAmount);
        
        // Then: 应享受最高档优惠
        assertNotNull(result);
        assertEquals(600000, result.getOriginalAmount());
        assertEquals(80000, result.getDiscountAmount(), "应享受满5000减800");
        assertEquals(520000, result.getFinalAmount());
        assertEquals("满5000元减800元", result.getAppliedRule());
    }

    /**
     * 测试中档位: 满2000减300
     */
    @Test
    void testCalculateDiscount_MidTier_2500Yuan() {
        // Given: 订单金额 2500 元 = 250000 分
        Integer originalAmount = 250000;
        
        // When: 计算优惠
        DiscountResult result = promotionService.calculateDiscount(originalAmount);
        
        // Then: 应享受满2000减300优惠
        assertNotNull(result);
        assertEquals(250000, result.getOriginalAmount());
        assertEquals(30000, result.getDiscountAmount());
        assertEquals(220000, result.getFinalAmount());
        assertEquals("满2000元减300元", result.getAppliedRule());
    }

    /**
     * 边界测试: 金额为0
     */
    @Test
    void testCalculateDiscount_ZeroAmount() {
        // Given: 订单金额为 0
        Integer originalAmount = 0;
        
        // When: 计算优惠
        DiscountResult result = promotionService.calculateDiscount(originalAmount);
        
        // Then: 不应用优惠
        assertNotNull(result);
        assertEquals(0, result.getOriginalAmount());
        assertEquals(0, result.getDiscountAmount());
        assertEquals(0, result.getFinalAmount());
    }

    /**
     * 边界测试: 金额为null
     */
    @Test
    void testCalculateDiscount_NullAmount() {
        // Given: 订单金额为 null
        Integer originalAmount = null;
        
        // When: 计算优惠
        DiscountResult result = promotionService.calculateDiscount(originalAmount);
        
        // Then: 应返回默认值
        assertNotNull(result);
        assertEquals(0, result.getOriginalAmount());
        assertEquals(0, result.getDiscountAmount());
        assertEquals(0, result.getFinalAmount());
    }

    /**
     * US-002 验收标准: 查询生效中的活动
     * 应返回活动名称"春节狂欢满减"
     * 活动状态为"ACTIVE"
     * 返回 4 个满减档位规则
     */
    @Test
    void testGetActivePromotion_ReturnCorrectInfo() {
        // When: 查询当前生效活动
        PromotionInfo promotionInfo = promotionService.getActivePromotion();
        
        // Then: 验证活动信息
        assertNotNull(promotionInfo);
        assertEquals("春节狂欢满减", promotionInfo.getName());
        assertEquals("ACTIVE", promotionInfo.getStatus());
        assertEquals(4, promotionInfo.getRulesCount());
        
        // 验证规则列表
        assertNotNull(promotionInfo.getRules());
        assertEquals(4, promotionInfo.getRules().size());
        
        // 验证第一档: 满200减30
        PromotionInfo.PromotionRule rule1 = promotionInfo.getRules().get(0);
        assertEquals(20000, rule1.getThreshold());
        assertEquals(200.0, rule1.getThresholdYuan());
        assertEquals(3000, rule1.getDiscount());
        assertEquals(30.0, rule1.getDiscountYuan());
        
        // 验证第二档: 满500减80
        PromotionInfo.PromotionRule rule2 = promotionInfo.getRules().get(1);
        assertEquals(50000, rule2.getThreshold());
        assertEquals(500.0, rule2.getThresholdYuan());
        assertEquals(8000, rule2.getDiscount());
        assertEquals(80.0, rule2.getDiscountYuan());
    }
}
