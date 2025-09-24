package uno.linze.interview_questions.util;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.TimeUnit;

@Component
public class RedisUtil {

    private final RedisTemplate<String, Object> redisTemplate;

    public RedisUtil(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    // ============================= String 类型 ===============================

    /**
     * 设置键值对，并设置过期时间（单位：秒）
     * @param key   键
     * @param value 值
     * @param timeout 过期时间（秒）
     */
    public void set(String key, Object value, long timeout) {
        redisTemplate.opsForValue().set(key, value, timeout, TimeUnit.SECONDS);
    }

    /**
     * 设置键值对，不设置过期时间
     * @param key   键
     * @param value 值
     */
    public void set(String key, Object value) {
        redisTemplate.opsForValue().set(key, value);
    }

    /**
     * 获取键对应的值
     * @param key 键
     * @return 值
     */
    public Object get(String key) {
        return redisTemplate.opsForValue().get(key);
    }

    // ============================= Hash 类型 ===============================

    /**
     * 向哈希中存入数据
     * @param key   哈希的键
     * @param field 字段
     * @param value 值
     */
    public void hSet(String key, String field, Object value) {
        redisTemplate.opsForHash().put(key, field, value);
    }

    /**
     * 从哈希中获取数据
     * @param key   哈希的键
     * @param field 字段
     * @return 字段对应的值
     */
    public Object hGet(String key, String field) {
        return redisTemplate.opsForHash().get(key, field);
    }

    /**
     * 获取哈希中所有数据
     * @param key 哈希的键
     * @return 所有键值对
     */
    public Map<Object, Object> hGetAll(String key) {
        return redisTemplate.opsForHash().entries(key);
    }

    // ============================= List 类型 ===============================

    /**
     * 向列表左侧推入数据
     * @param key   列表的键
     * @param value 值
     * @return 推入后的列表长度
     */
    public Long lPush(String key, Object value) {
        return redisTemplate.opsForList().leftPush(key, value);
    }

    /**
     * 从列表右侧取出数据
     * @param key 列表的键
     * @return 取出的值
     */
    public Object rPop(String key) {
        return redisTemplate.opsForList().rightPop(key);
    }

    // ============================= Common 方法 ===============================

    /**
     * 删除键
     * @param key 键
     */
    public void delete(String key) {
        redisTemplate.delete(key);
    }
}
