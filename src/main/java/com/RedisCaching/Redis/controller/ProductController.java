package com.RedisCaching.Redis.controller;

import com.RedisCaching.Redis.dto.ProductResponse;
import com.RedisCaching.Redis.service.CachedProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final CachedProductService cachedProductService;

    @GetMapping("/{id}")
    public ProductResponse getProductById(@PathVariable("id") Long id){
        return cachedProductService.getProductById(id);
    }
}
