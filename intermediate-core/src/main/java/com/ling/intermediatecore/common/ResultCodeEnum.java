package com.ling.intermediatecore.common;

import lombok.Getter;

/**
 * @Package com.ling.intermediatecore.common
 * @Author guoqing.ling
 * @Date 2026/12/15 8:12
 */
@Getter
public enum ResultCodeEnum {

    SUCCESS(200, "ok"),
    ;

    /**
     * 状态码
     */
    private final int code;

    /**
     * 信息
     */
    private final String message;

    ResultCodeEnum(int code, String message) {
        this.code = code;
        this.message = message;
    }

}
