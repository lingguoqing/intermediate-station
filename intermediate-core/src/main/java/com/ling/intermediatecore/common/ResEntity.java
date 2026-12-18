package com.ling.intermediatecore.common;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ling.intermediatecore.model.vo.UserInfoVO;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 通用返回结果
 *
 * @Package com.ling.intermediatecore.common
 * @Author guoqing.ling
 * @Date 2026/12/15 8:20
 */
@Data
public class ResEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = -8262915293147582808L;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    private UserInfoVO userInfoVO;

}
