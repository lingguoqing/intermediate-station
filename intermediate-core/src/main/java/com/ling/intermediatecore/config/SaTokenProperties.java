package com.ling.intermediatecore.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.ArrayList;
import java.util.List;

/**
 * Sa-Token 自定义配置项
 *
 * @Package com.ling.intermediatecore.config
 * @Author guoqing.ling
 * @Date 2026/12/18
 */
@Data
@ConfigurationProperties(prefix = "sa-token")
public class SaTokenProperties {

    /**
     * 无需登录即可放行的路径（SaReactorFilter 拦截器白名单）
     */
    private List<String> excludePaths = new ArrayList<>();

}
