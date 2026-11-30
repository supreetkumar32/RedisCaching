package com.RedisCaching.Redis.service;

import com.RedisCaching.Redis.dto.ProductResponse;
import com.RedisCaching.Redis.entity.Product;
import com.RedisCaching.Redis.repository.ProductRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.data.redis.core.StringRedisTemplate;
import tools.jackson.databind.ObjectMapper;

import java.io.Serializable;
import java.time.Duration;

@Service
@RequiredArgsConstructor
@Slf4j
public class NormalProductService implements Serializable {

    private final ProductRepo productRepo;
    private final StringRedisTemplate redisTemplate;
    private final ObjectMapper objectMapper=new ObjectMapper();

    public ProductResponse getProductById(Long id){

        log.info("Getting product by id: {}",id);
        String key="manual:product:"+id;
        String cachedJson=redisTemplate.opsForValue().get(key);

        if(cachedJson!=null){
            log.info("Product found in cache : CACHE HIT");
            return objectMapper.readValue(cachedJson,ProductResponse.class);
        }

        log.info("Product not found in cache : CACHE MISS");
        Product product= productRepo.findById(id).orElseThrow();
        var productResponse= ProductResponse.from(product);

        String json= objectMapper.writeValueAsString(productResponse);
        redisTemplate.opsForValue().set(key,json, Duration.ofMinutes(10));

        return productResponse;
    }

}
