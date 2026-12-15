package com.ling.intermediatecore.common;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @Package com.ling.intermediatecore.common
 * @Author guoqing.ling
 * @Date 2026/12/15 8:05
 */
@Data
public class ResponseResult implements Serializable {
    @Serial
    private static final long serialVersionUID = 1760736413911553396L;

    public static <T> BaseResponse<T> success() {
        return new BaseResponse<>(ResultCodeEnum.SUCCESS);
    }

    /**
     * 成功
     *
     * @param data 数据
     * @param <T>  泛型
     * @return
     */
    public static <T> BaseResponse<T> success(T data) {
        return new BaseResponse<>(ResultCodeEnum.SUCCESS, data);
    }

    public static <T> BaseResponse<T> success(int code, String message) {
        return new BaseResponse<>(code, message);
    }

    public static <T> BaseResponse<T> success(int code, String message, T data) {
        return new BaseResponse<>(code, message, data);
    }

    public static <T> BaseResponse<T> success(ResultCodeEnum resultCodeEnum, T data) {
        return new BaseResponse<>(resultCodeEnum, data);
    }

    public static <T> BaseResponse<T> error(int code, String message) {
        return new BaseResponse<>(code, message);
    }

    public static <T> BaseResponse<T> error(int code, String message, T data) {
        return new BaseResponse<>(code, message, data);
    }

    public static <T> BaseResponse<T> error(ResultCodeEnum resultCodeEnum) {
        return new BaseResponse<>(resultCodeEnum);
    }

    public static <T> BaseResponse<T> error(ResultCodeEnum resultCodeEnum, T data) {
        return new BaseResponse<>(resultCodeEnum, data);
    }

}
