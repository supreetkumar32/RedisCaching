package com.RedisCaching.Redis.service;

import com.RedisCaching.Redis.dto.ProductResponse;
import com.RedisCaching.Redis.repository.ProductRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class NormalProductService {

    private final ProductRepo productRepo;

    public ProductResponse getProductById(Long id){
        return ProductResponse.from(productRepo.findById(id).orElseThrow());
    }

}
