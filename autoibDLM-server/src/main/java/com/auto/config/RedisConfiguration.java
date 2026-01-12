package com.auto.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;

@Configuration
@Slf4j
public class RedisConfiguration {

    @Bean
    public RedisTemplate redisTemplate(RedisConnectionFactory redisConnectionFactory){
        log.info("开始创建redis模板对象...");
        RedisTemplate redisTemplate = new RedisTemplate();
        // 设置redis的连接工厂对象
        redisTemplate.setConnectionFactory(redisConnectionFactory);
        // 设置redis key的序列化器 注意这里设置的是redis key的序列化器 所以key可以正常显示 而值不可以正常显示
        redisTemplate.setKeySerializer(redisTemplate.getStringSerializer());
        return redisTemplate;
    }

//    @Bean RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory redisConnectionFactory) {
//        // 要注意序列化的问题 由于redis底层是以字节数组的方式存储的
//        // 但是redisTemplate封装的redis操作是针对所有的对象进行操作的
//        // 但是redis底层是无法直接存储对象的 所以redisTemplate会进行序列化操作
//        // redisTemplate底层默认使用jdk的序列化器 但是这个序列化器序列化后的数据是乱码的
//        // 注意序列化 反序列化 与 编码解码的区别
//        // 序列化/反序列化是将对象转化成可传输的字节和字符流 以及重建为对象的过程
//        // 编码/解码是解决的字符如何通过字节存储的过程
//        RedisTemplate<String, Object> redisTemplate = new RedisTemplate<>();
//        // 设置连接工厂
//        redisTemplate.setConnectionFactory(redisConnectionFactory);
//        // 创建JSON序列化工具
//        GenericJackson2JsonRedisSerializer jsonRedisSerializer = new GenericJackson2JsonRedisSerializer();
//        // 设置key的序列化
//        redisTemplate.setKeySerializer(RedisSerializer.string());
//        redisTemplate.setHashKeySerializer(RedisSerializer.string());
//        // 设置Value的序列化 注意有时候我们不需要设置value的序列化器 因为有时候我们只允许
          // 在业务中来操作数据 避免直接在redis客户端软件上修改
//        redisTemplate.setValueSerializer(jsonRedisSerializer);
//        redisTemplate.setHashValueSerializer(jsonRedisSerializer);
//        // 返回模板对象
          // 尽管JSON的序列化方式可以满足我们的需求 但仍然存在一些问题
          // 它在存储对象数据的时候 会将类的全线定名也存储在redis中(即它是哪个类对象 这样才能自动实现序列化与反序列化)
          // 但是这个类名的存储占用的空间比较大
          // 为了节省内存空间，我们并不会使用JSON序列化器来处理value 而是统一使用String序列化器 要求只能存储String
          // 类型的key和value 当需要存储java对象时, 手动完成对象的序列化与反序列化
          // 由此 Spring默认提供了一个StringRedisTemplate类 它的key和value的序列化方式默认就是String方式
          // 省去了手动设置RedisTemplate的key和value序列化器的方式
          // 当需要存储对象时 需要手动序列化与反序列化 主要使用SpringMVC提供的ObjectMapper类
          // 如下所示
//        return redisTemplate;
//    }
    /*
    private static final ObjectMapper mapper = new ObjectMapper();
    mapper.writeValueAsString(obj); // 序列化
    mapper.readValue(字符串名, 对象.class); // 反序列化
     */
}
