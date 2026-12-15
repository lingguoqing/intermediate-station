package com.ling.intermediatecore.common;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @Package com.ling.intermediatecore.common
 * @Author guoqing.ling
 * @Date 2026/12/15 8:25
 */
@Data
public class BaseEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 7166777911562028154L;

    @TableLogic
    @TableField(fill = FieldFill.INSERT)
    private Integer isDelete = 0;

    @TableField(fill = FieldFill.INSERT)
    private Long createId;

    @TableField(fill = FieldFill.UPDATE)
    private Long updateId;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

}
