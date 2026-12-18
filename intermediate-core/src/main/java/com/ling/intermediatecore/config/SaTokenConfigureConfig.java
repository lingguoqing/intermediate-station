package com.ling.intermediatecore.config;

import cn.dev33.satoken.context.SaHolder;
import cn.dev33.satoken.fun.strategy.SaCorsHandleFunction;
import cn.dev33.satoken.reactor.filter.SaReactorFilter;
import cn.dev33.satoken.router.SaHttpMethod;
import cn.dev33.satoken.router.SaRouter;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.config.WebFluxConfigurer;

/**
 * @Package com.ling.intermediatecore.config
 * @Author guoqing.ling
 * @Date 2026/12/14 18:08
 */
@Slf4j
@Configuration
@EnableConfigurationProperties(SaTokenProperties.class)
public class SaTokenConfigureConfig implements WebFluxConfigurer {

    @Bean
    public SaReactorFilter getSaReactorFilter(SaTokenProperties saTokenProperties) {
        return new SaReactorFilter()
                .addInclude("/**")
                .addExclude(saTokenProperties.getExcludePaths().toArray(new String[0]))
                .setAuth(obj -> {
                    log.info("请求path={}  提交token={}", SaHolder.getRequest().getRequestPath(), StpUtil.getTokenValue());
                    SaRouter.match("/**", r -> StpUtil.checkLogin());
                })
                .setError(e -> {
                    log.info("sa全局异常 {}", e.getMessage());
                    return SaResult.error(e.getMessage());
                });
    }

    @Bean
    public SaCorsHandleFunction corsHandle() {
        return (req, res, sto) -> {
            res.
                    // 允许指定域访问跨域资源
                            setHeader("Access-Control-Allow-Origin", "*")
                    // 允许所有请求方式
                    .setHeader("Access-Control-Allow-Methods", "POST, GET, OPTIONS, DELETE")
                    // 有效时间
                    .setHeader("Access-Control-Max-Age", "3600")
                    // 允许的header参数
                    .setHeader("Access-Control-Allow-Headers", "*");

            // 如果是预检请求，则立即返回到前端
            SaRouter.match(SaHttpMethod.OPTIONS)
                    .free(r -> System.out.println("--------OPTIONS预检请求，不做处理"))
                    .back();
        };
    }

}
