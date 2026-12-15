package com.ling.intermediatecore.common;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @Package com.ling.intermediatecore.common
 * @Author guoqing.ling
 * @Date 2026/12/15 8:18
 */
@Data
public class PageReqEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = -1120638093591579441L;

    private Integer page = 1;

    private Integer pageSize;

    private Integer sort = 0;

    private String keyword;

    public void setPageSize(Integer pageSize) {
        if (pageSize == null || pageSize <= 0) {
            this.pageSize = 10;
        } else {
            if (pageSize > 1000) {
                this.pageSize = 1000;
            } else {
                this.pageSize = pageSize;
            }
        }
    }

}
