package com.yu.takeout.utils;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.util.concurrent.TimeUnit;

@Component
@AllArgsConstructor
@Slf4j
public class RedisCacheUtil {

    private final RedisTemplate<String, Object> redisTemplate;
    private final ObjectMapper objectMapper;

    /**
     * 从 Redis 取值并自动转为指定类型
     * 注意：key 不存在 或 值为 null 时都返回 null
     */
    public <T> T get(String key, Class<T> clazz) {
        Object obj = redisTemplate.opsForValue().get(key);
        if (obj == null) {
            return null;  // key 不存在 或 存的是 null
        }

        // 如果 obj 已经是目标类型，直接返回
        if (clazz.isInstance(obj)) {
            return clazz.cast(obj);
        }
        // 否则用 ObjectMapper 转换（处理 LinkedHashMap 等情况）
        return objectMapper.convertValue(obj, clazz);
    }

    /**
     * 写入缓存（value 为 null 时自动缓存空值标记）
     */
    public void set(String key, Object value, long timeout, TimeUnit unit) {
        redisTemplate.opsForValue().set(key, value, timeout, unit);
    }

    /**
     * 删除缓存
     */
    public void delete(String key) {
        redisTemplate.delete(key);
    }

}
