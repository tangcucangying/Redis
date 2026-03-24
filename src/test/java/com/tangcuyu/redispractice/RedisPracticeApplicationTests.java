package com.tangcuyu.redispractice;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.StringRedisTemplate;

@SpringBootTest
class RedisPracticeApplicationTests {

    @Autowired
    private StringRedisTemplate redisTemplate; // 它的 Key/Value 序列化全是 String，不会有乱码

    @Test
    void contextLoads() {
        redisTemplate.opsForValue().set("test1", "12345888");
        System.out.println(redisTemplate.opsForValue().get("test1"));
    }

}
