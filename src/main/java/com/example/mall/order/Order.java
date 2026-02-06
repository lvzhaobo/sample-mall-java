package com.example.mall.order;

import java.time.LocalDateTime;
import java.util.List;

public class Order {

    private Long id;
    private String orderSn;
    private List<Long> productIds;
    private Integer totalAmount;
    private Integer discountAmount;  // 优惠金额(单位:分)
    private Integer finalAmount;      // 最终支付金额(单位:分)
    private String appliedRule;       // 应用的促销规则描述
    private LocalDateTime createdAt;

    public Order() {
    }

    public Order(Long id, String orderSn, List<Long> productIds, Integer totalAmount, LocalDateTime createdAt) {
        this.id = id;
        this.orderSn = orderSn;
        this.productIds = productIds;
        this.totalAmount = totalAmount;
        this.discountAmount = 0;
        this.finalAmount = totalAmount;
        this.appliedRule = null;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrderSn() {
        return orderSn;
    }

    public void setOrderSn(String orderSn) {
        this.orderSn = orderSn;
    }

    public List<Long> getProductIds() {
        return productIds;
    }

    public void setProductIds(List<Long> productIds) {
        this.productIds = productIds;
    }

    public Integer getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Integer totalAmount) {
        this.totalAmount = totalAmount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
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
