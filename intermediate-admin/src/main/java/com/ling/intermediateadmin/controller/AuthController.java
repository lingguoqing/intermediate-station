package com.ling.intermediateadmin.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Package com.ling.intermediateadmin.controller
 * @Author guoqing.ling
 * @Date 2026/12/14 18:30
 */
@Slf4j
@Tag(name = "Auth", description = "用户认证接口")
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    @PostMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/userInfo")
    public String userInfo() {
        return "userInfo";
    }

    @PostMapping("/logout")
    public String logout() {
        return "logout";
    }

}
