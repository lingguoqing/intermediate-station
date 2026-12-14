package com.ling.intermediateadmin.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Package com.ling.intermediateadmin.controller
 * @Author guoqing.ling
 * @Date 2026/12/14 11:07
 */
@Slf4j
@Tag(name = "健康检查", description = "服务健康检查相关接口")
@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class HealthController {

    @Operation(summary = "健康检查", description = "服务存活探测，返回 health 表示服务正常")
    @GetMapping("/health")
    public String health() {
        return "health";
    }

}
