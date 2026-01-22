package com.bookreader.utils;

import com.alibaba.fastjson2.JSON;
import com.bookreader.dto.ShareDto;
import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * 缓存工具类
 * @author gaolong.xie
 * @date 2026/1/21
 */
@Slf4j
public class CacheUtils {

    private static final Map<String, CacheEntry> cache = new HashMap<>();

    // 24小时 = 24 * 60 * 60 * 1000 毫秒
    private static final long EXPIRE_TIME = 24 * 60 * 60 * 1000L;

    /**
     * 缓存条目
     */
    private static class CacheEntry {
        private String value;
        private long createTime;

        public CacheEntry(String value, long createTime) {
            this.value = value;
            this.createTime = createTime;
        }

        public boolean isExpired() {
            return System.currentTimeMillis() - createTime > EXPIRE_TIME;
        }
    }

    /**
     * 生成16位随机key
     */
    public static String generateKey() {
        return generateKey("");
    }

    /**
     * 生成16位随机key（指定key的前缀）
     */
    public static String generateKey(String prefix) {
        String key;
        int maxAttempts = 100;
        int attempts = 0;

        do {
            String randomStr = UUID.randomUUID().toString().replace("-", "").substring(0, 12);
            // 字母随机大小写
            StringBuilder mixedCaseStr = new StringBuilder();
            for (int i = 0; i < randomStr.length(); i++) {
                char c = randomStr.charAt(i);
                // 50%概率转为大写，50%概率转为小写
                if (Math.random() < 0.5) {
                    mixedCaseStr.append(Character.toUpperCase(c));
                } else {
                    mixedCaseStr.append(Character.toLowerCase(c));
                }
            }

            if (prefix != null) {
                key = prefix + mixedCaseStr.toString();
            } else {
                key = mixedCaseStr.toString();
            }
            attempts++;
            if (attempts >= maxAttempts) {
                log.warn("生成随机key失败，已尝试{}次，使用当前key", maxAttempts);
                break;
            }
        } while (cache.containsKey(key));

        return key;
    }

    /**
     * 添加缓存
     */
    public static void put(String key, ShareDto value) {
        cache.put(key, new CacheEntry(JSON.toJSONString(value), System.currentTimeMillis()));
    }

    /**
     * 添加缓存（指定过期时间，单位毫秒）
     */
    public static void put(String key, ShareDto value, long expireTime) {
        cache.put(key, new CacheEntry(JSON.toJSONString(value), System.currentTimeMillis()));
    }

    /**
     * 获取缓存
     */
    public static ShareDto get(String key) {
        CacheEntry entry = cache.get(key);
        if (entry == null) {
            return null;
        }
        if (entry.isExpired()) {
            cache.remove(key);
            return null;
        }
        return JSON.parseObject(entry.value, ShareDto.class);
    }

    /**
     * 获取缓存（json字符串）
     */
    public static String getString(String key) {
        CacheEntry entry = cache.get(key);
        if (entry == null) {
            return null;
        }
        if (entry.isExpired()) {
            cache.remove(key);
            return null;
        }
        return entry.value;
    }

    /**
     * 删除缓存
     */
    public static void remove(String key) {
        cache.remove(key);
    }

    /**
     * 清空所有缓存
     */
    public static void clear() {
        cache.clear();
    }

    /**
     * 获取缓存数量
     */
    public static int size() {
        // 清理过期缓存
        cache.entrySet().removeIf(entry -> entry.getValue().isExpired());
        return cache.size();
    }

    /**
     * 检查key是否存在
     */
    public static boolean containsKey(String key) {
        CacheEntry entry = cache.get(key);
        if (entry == null || entry.isExpired()) {
            cache.remove(key);
            return false;
        }
        return true;
    }

    /**
     * 获取所有未过期的key
     */
    public static java.util.Set<String> keys() {
        cache.entrySet().removeIf(entry -> entry.getValue().isExpired());
        return cache.keySet();
    }
}
