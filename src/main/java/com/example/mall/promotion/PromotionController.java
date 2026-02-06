package com.example.mall.promotion;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 促销活动控制器
 */
@Api(tags = "促销管理")
@RestController
@RequestMapping("/api/promotions")
public class PromotionController {

    private final PromotionService promotionService;

    public PromotionController(PromotionService promotionService) {
        this.promotionService = promotionService;
    }

    /**
     * 查询当前生效的促销活动
     */
    @ApiOperation("查询当前生效的促销活动")
    @GetMapping("/active")
    public Map<String, Object> getActivePromotion() {
        PromotionInfo promotionInfo = promotionService.getActivePromotion();
        
        Map<String, Object> response = new HashMap<>();
        response.put("code", 200);
        response.put("message", "success");
        response.put("data", promotionInfo);
        
        return response;
    }
}
