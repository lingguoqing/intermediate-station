package com.ling.intermediatecore.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConditionalOnClass(OpenAPI.class)
public class OpenApiAutoConfiguration {

    public static final String SECURITY_SCHEME_NAME = "Sa-Token";

    @Bean
    @ConditionalOnMissingBean(OpenAPI.class)
    public OpenAPI openAPI(@Value("${spring.application.name:intermediate-station}") String applicationName,
                           @Value("${api-doc.version:1.0.0}") String version,
                           @Value("${api-doc.description:AI 中间站接口文档}") String description,
                           @Value("${sa-token.token-name:authorization}") String tokenName) {
        return new OpenAPI()
                .info(new Info()
                        .title(applicationName)
                        .description(description)
                        .version(version)
                        .contact(new Contact().name("guoqing.ling"))
                        .license(new License().name("Apache 2.0")))
                .addSecurityItem(new SecurityRequirement().addList(SECURITY_SCHEME_NAME))
                .components(new Components().addSecuritySchemes(SECURITY_SCHEME_NAME,
                        new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("Sa-Token")
                                .description("Sa-Token 认证，请求头 " + tokenName + "，格式：Bearer <token>")));
    }

}
