package com.RedisCaching.Redis.dto;

import com.RedisCaching.Redis.entity.Product;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductResponse (
         Long id,
         String name,
         String category,
         BigDecimal price,
         Integer stock
) implements Serializable {

    public static ProductResponse from(Product product){
        return new ProductResponse(product.getId(), product.getName(), product.getCategory(), product.getPrice(), product.getStock());
    }

}
