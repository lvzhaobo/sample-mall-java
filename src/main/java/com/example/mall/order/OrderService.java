package com.example.mall.order;

import com.example.mall.promotion.DiscountResult;
import com.example.mall.promotion.PromotionService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final PromotionService promotionService;

    public OrderService(OrderRepository orderRepository, PromotionService promotionService) {
        this.orderRepository = orderRepository;
        this.promotionService = promotionService;
    }

    public List<Order> listAll() {
        return orderRepository.findAll();
    }

    public Optional<Order> findById(Long id) {
        return orderRepository.findById(id);
    }

    public Order create(Order order) {
        // 校验与扩展点
        if (order.getTotalAmount() == null || order.getTotalAmount() <= 0) {
            throw new IllegalArgumentException("订单金额必须大于0");
        }
            
        // 计算满减优惠
        DiscountResult discountResult = promotionService.calculateDiscount(order.getTotalAmount());
            
        // 设置优惠信息
        order.setDiscountAmount(discountResult.getDiscountAmount());
        order.setFinalAmount(discountResult.getFinalAmount());
        order.setAppliedRule(discountResult.getAppliedRule());
            
        return orderRepository.save(order);
    }

    public Order update(Long id, Order updated) {
        Order existing = orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found, id=" + id));
        existing.setOrderSn(updated.getOrderSn());
        existing.setProductIds(updated.getProductIds());
        existing.setTotalAmount(updated.getTotalAmount());
        return orderRepository.save(existing);
    }

    public void delete(Long id) {
        orderRepository.deleteById(id);
    }
}
