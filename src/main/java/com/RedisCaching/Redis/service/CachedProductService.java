package com.RedisCaching.Redis.service;

import com.RedisCaching.Redis.dto.ProductResponse;
import com.RedisCaching.Redis.entity.Product;
import com.RedisCaching.Redis.repository.ProductRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.io.Serializable;

@Service
@RequiredArgsConstructor
@Slf4j
public class CachedProductService implements Serializable {

    private final ProductRepo productRepo;

    //get the product by id
    @Cacheable(value="products",key="#id")
    public ProductResponse getProductById(Long id){

        log.info("Getting product with id: {}", id);
        var product= productRepo.findById(id).orElseThrow(()->new RuntimeException("Product not found"));
        var productResponse= ProductResponse.from(product);
        return productResponse;

    }

}
