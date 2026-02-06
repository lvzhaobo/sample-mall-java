package com.example.mall.promotion;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;

/**
 * PromotionController 集成测试
 * 测试 API 接口返回和 HTTP 响应
 */
@SpringBootTest
@AutoConfigureMockMvc
class PromotionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    /**
     * US-002 验收标准: 查询生效中的活动
     * 测试 GET /api/promotions/active 接口
     */
    @Test
    void testGetActivePromotion_Success() throws Exception {
        mockMvc.perform(get("/api/promotions/active"))
            .andExpect(status().isOk())
            .andExpect(content().contentType("application/json"))
            .andExpect(jsonPath("$.code").value(200))
            .andExpect(jsonPath("$.message").value("success"))
            .andExpect(jsonPath("$.data").exists())
            .andExpect(jsonPath("$.data.name").value("春节狂欢满减"))
            .andExpect(jsonPath("$.data.status").value("ACTIVE"))
            .andExpect(jsonPath("$.data.rulesCount").value(4))
            .andExpect(jsonPath("$.data.rules").isArray())
            .andExpect(jsonPath("$.data.rules", hasSize(4)));
    }

    /**
     * 测试返回的规则详情正确
     */
    @Test
    void testGetActivePromotion_RulesDetail() throws Exception {
        mockMvc.perform(get("/api/promotions/active"))
            .andExpect(status().isOk())
            // 验证第一档: 满200减30
            .andExpect(jsonPath("$.data.rules[0].threshold").value(20000))
            .andExpect(jsonPath("$.data.rules[0].thresholdYuan").value(200.0))
            .andExpect(jsonPath("$.data.rules[0].discount").value(3000))
            .andExpect(jsonPath("$.data.rules[0].discountYuan").value(30.0))
            // 验证第二档: 满500减80
            .andExpect(jsonPath("$.data.rules[1].threshold").value(50000))
            .andExpect(jsonPath("$.data.rules[1].thresholdYuan").value(500.0))
            .andExpect(jsonPath("$.data.rules[1].discount").value(8000))
            .andExpect(jsonPath("$.data.rules[1].discountYuan").value(80.0))
            // 验证第三档: 满2000减300
            .andExpect(jsonPath("$.data.rules[2].threshold").value(200000))
            .andExpect(jsonPath("$.data.rules[2].thresholdYuan").value(2000.0))
            .andExpect(jsonPath("$.data.rules[2].discount").value(30000))
            .andExpect(jsonPath("$.data.rules[2].discountYuan").value(300.0))
            // 验证第四档: 满5000减800
            .andExpect(jsonPath("$.data.rules[3].threshold").value(500000))
            .andExpect(jsonPath("$.data.rules[3].thresholdYuan").value(5000.0))
            .andExpect(jsonPath("$.data.rules[3].discount").value(80000))
            .andExpect(jsonPath("$.data.rules[3].discountYuan").value(800.0));
    }
}
