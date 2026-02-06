package com.example.mall.promotion;

import org.springframework.stereotype.Service;

/**
 * 促销服务 - 封装 MCP 促销计算调用
 */
@Service
public class PromotionService {

    /**
     * 计算订单优惠
     * 注意: 此方法需要在实际环境中通过 MCP 工具 mall-promotion_calculate_discount 调用
     * 
     * @param originalAmount 原始金额(单位:分)
     * @return 优惠计算结果
     */
    public DiscountResult calculateDiscount(Integer originalAmount) {
        // TODO: 在实际运行时,这里应该通过 MCP 调用 mall-promotion_calculate_discount
        // 目前返回模拟结果用于测试和开发
        
        if (originalAmount == null || originalAmount < 0) {
            return new DiscountResult(0, 0, 0, null);
        }
        
        // 模拟春节满减规则
        // 满200元(20000分)减30元(3000分)
        // 满500元(50000分)减80元(8000分)
        // 满2000元(200000分)减300元(30000分)
        // 满5000元(500000分)减800元(80000分)
        
        String appliedRule = null;
        Integer discountAmount = 0;
        
        if (originalAmount >= 500000) {
            discountAmount = 80000;
            appliedRule = "满5000元减800元";
        } else if (originalAmount >= 200000) {
            discountAmount = 30000;
            appliedRule = "满2000元减300元";
        } else if (originalAmount >= 50000) {
            discountAmount = 8000;
            appliedRule = "满500元减80元";
        } else if (originalAmount >= 20000) {
            discountAmount = 3000;
            appliedRule = "满200元减30元";
        }
        
        Integer finalAmount = originalAmount - discountAmount;
        
        return new DiscountResult(originalAmount, discountAmount, finalAmount, appliedRule);
    }

    /**
     * 获取当前生效的促销活动
     * 注意: 此方法需要在实际环境中通过 MCP 工具 mall-promotion_get_active_promotion 调用
     * 
     * @return 促销活动信息
     */
    public PromotionInfo getActivePromotion() {
        // TODO: 在实际运行时,这里应该通过 MCP 调用 mall-promotion_get_active_promotion
        // 目前返回模拟数据用于测试和开发
        
        PromotionInfo info = new PromotionInfo();
        info.setName("春节狂欢满减");
        info.setStatus("ACTIVE");
        info.setRulesCount(4);
        
        // 创建规则列表
        java.util.List<PromotionInfo.PromotionRule> rules = new java.util.ArrayList<>();
        
        PromotionInfo.PromotionRule rule1 = new PromotionInfo.PromotionRule();
        rule1.setThreshold(20000);
        rule1.setThresholdYuan(200.0);
        rule1.setDiscount(3000);
        rule1.setDiscountYuan(30.0);
        rules.add(rule1);
        
        PromotionInfo.PromotionRule rule2 = new PromotionInfo.PromotionRule();
        rule2.setThreshold(50000);
        rule2.setThresholdYuan(500.0);
        rule2.setDiscount(8000);
        rule2.setDiscountYuan(80.0);
        rules.add(rule2);
        
        PromotionInfo.PromotionRule rule3 = new PromotionInfo.PromotionRule();
        rule3.setThreshold(200000);
        rule3.setThresholdYuan(2000.0);
        rule3.setDiscount(30000);
        rule3.setDiscountYuan(300.0);
        rules.add(rule3);
        
        PromotionInfo.PromotionRule rule4 = new PromotionInfo.PromotionRule();
        rule4.setThreshold(500000);
        rule4.setThresholdYuan(5000.0);
        rule4.setDiscount(80000);
        rule4.setDiscountYuan(800.0);
        rules.add(rule4);
        
        info.setRules(rules);
        
        return info;
    }
}
