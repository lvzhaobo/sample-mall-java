package com.example.mall.promotion;

/**
 * 优惠计算结果
 */
public class DiscountResult {

    private Integer originalAmount;  // 原始金额(单位:分)
    private Integer discountAmount;  // 优惠金额(单位:分)
    private Integer finalAmount;     // 最终金额(单位:分)
    private String appliedRule;      // 应用的规则描述

    public DiscountResult() {
    }

    public DiscountResult(Integer originalAmount, Integer discountAmount, Integer finalAmount, String appliedRule) {
        this.originalAmount = originalAmount;
        this.discountAmount = discountAmount;
        this.finalAmount = finalAmount;
        this.appliedRule = appliedRule;
    }

    public Integer getOriginalAmount() {
        return originalAmount;
    }

    public void setOriginalAmount(Integer originalAmount) {
        this.originalAmount = originalAmount;
    }

    public Integer getDiscountAmount() {
        return discountAmount;
    }

    public void setDiscountAmount(Integer discountAmount) {
        this.discountAmount = discountAmount;
    }

    public Integer getFinalAmount() {
        return finalAmount;
    }

    public void setFinalAmount(Integer finalAmount) {
        this.finalAmount = finalAmount;
    }

    public String getAppliedRule() {
        return appliedRule;
    }

    public void setAppliedRule(String appliedRule) {
        this.appliedRule = appliedRule;
    }
}
