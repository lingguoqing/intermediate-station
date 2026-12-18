package com.ling.intermediategateway.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ling.intermediatecore.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 网关路由表
 * @TableName config_info_route
 */
@EqualsAndHashCode(callSuper = true)
@TableName(value ="config_info_route")
@Data
public class ConfigInfoRoute extends BaseEntity {
    @Serial
    private static final long serialVersionUID = -993843555948617591L;
    /**
     * id
     */
    @TableId(type = IdType.AUTO)
    private int id;

    /**
     * 路由id
     */
    private String routeId;

    /**
     * uri路径
     */
    private String uri;

    /**
     * 排序
     */
    private Integer orders;

    /**
     * 描述
     */
    private String description;

    /**
     * 是否拦截 1 是 0 否
     */
    private int intercept;

    /**
     * 状态：Y-有效，N-无效
     */
    private int status;

    /**
     * 判定器
     */
    private String predicates;

    /**
     * 过滤器
     */
    private String filters;

}