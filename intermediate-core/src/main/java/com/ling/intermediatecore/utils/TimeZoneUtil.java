package com.ling.intermediatecore.utils;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

/**
 * @Package com.ling.intermediatecore.utils
 * @Author guoqing.ling
 * @Date 2026/12/15 8:11
 */
public class TimeZoneUtil {

    /**
     * 时间转时间戳
     */
    public static long getTimestamp(LocalDateTime localDateTime) {
        Instant instant = localDateTime.atZone(ZoneId.systemDefault()).toInstant();
        return instant.toEpochMilli();
    }

}
