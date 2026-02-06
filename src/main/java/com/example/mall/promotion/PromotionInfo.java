package com.example.mall.promotion;

import java.util.List;

/**
 * 促销活动信息
 */
public class PromotionInfo {

    private String name;                    // 活动名称
    private String status;                  // 活动状态
    private String startTime;               // 开始时间
    private String endTime;                 // 结束时间
    private Integer rulesCount;             // 规则数量
    private List<PromotionRule> rules;      // 促销规则列表

    public PromotionInfo() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public Integer getRulesCount() {
        return rulesCount;
    }

    public void setRulesCount(Integer rulesCount) {
        this.rulesCount = rulesCount;
    }

    public List<PromotionRule> getRules() {
        return rules;
    }

    public void setRules(List<PromotionRule> rules) {
        this.rules = rules;
    }

    /**
     * 促销规则
     */
    public static class PromotionRule {
        private Integer threshold;      // 门槛金额(单位:分)
        private Double thresholdYuan;   // 门槛金额(单位:元)
        private Integer discount;       // 优惠金额(单位:分)
        private Double discountYuan;    // 优惠金额(单位:元)

        public PromotionRule() {
        }

        public Integer getThreshold() {
            return threshold;
        }

        public void setThreshold(Integer threshold) {
            this.threshold = threshold;
        }

        public Double getThresholdYuan() {
            return thresholdYuan;
        }

        public void setThresholdYuan(Double thresholdYuan) {
            this.thresholdYuan = thresholdYuan;
        }

        public Integer getDiscount() {
            return discount;
        }

        public void setDiscount(Integer discount) {
            this.discount = discount;
        }

        public Double getDiscountYuan() {
            return discountYuan;
        }

        public void setDiscountYuan(Double discountYuan) {
            this.discountYuan = discountYuan;
        }
    }
}
