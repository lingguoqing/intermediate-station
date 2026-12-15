package com.ling.intermediatecore.common;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @Package com.ling.intermediatecore.common
 * @Author guoqing.ling
 * @Date 2026/12/15 8:27
 */
@Data
public class DeleteRequest implements Serializable {

    @Serial
    private static final long serialVersionUID = -5967659134385409914L;

    private Long id;

}
