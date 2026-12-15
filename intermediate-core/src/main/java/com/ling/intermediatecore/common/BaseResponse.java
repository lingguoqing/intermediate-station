package com.ling.intermediatecore.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.ling.intermediatecore.utils.TimeZoneUtil;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @Package com.ling.intermediatecore.common
 * @Author guoqing.ling
 * @Date 2026/12/15 8:10
 */
@Data
@JsonInclude(value = JsonInclude.Include.NON_NULL)
@NoArgsConstructor
public class BaseResponse<T> implements Serializable {

    @Serial
    private static final long serialVersionUID = -8988398902381107967L;

    private int code;
    private String message;
    private T data;
    private Long timestamp = TimeZoneUtil.getTimestamp(LocalDateTime.now());


    /**
     * @param code    状态码
     * @param message 信息
     * @param data    数据
     */
    public BaseResponse(int code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    /**
     * @param code    状态码
     * @param message 信息
     */
    public BaseResponse(int code, String message) {
        this.code = code;
        this.message = message;
    }

    /**
     * @param resultCodeEnum 错误码
     */
    public BaseResponse(ResultCodeEnum resultCodeEnum) {
        this(resultCodeEnum.getCode(), resultCodeEnum.getMessage());
    }

    /**
     * @param resultCodeEnum 错误码
     * @param data           数据
     */
    public BaseResponse(ResultCodeEnum resultCodeEnum, T data) {
        this(resultCodeEnum.getCode(), resultCodeEnum.getMessage(), data);
    }

}
