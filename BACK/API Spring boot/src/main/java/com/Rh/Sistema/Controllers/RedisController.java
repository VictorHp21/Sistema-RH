package com.Rh.Sistema.Controllers;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/redis")
public class RedisController {
    private final StringRedisTemplate redis;

    public RedisController(StringRedisTemplate redis) {
        this.redis = redis;
    }

    @GetMapping("/teste")
    public String testar(){
        redis.opsForValue().set(
                "mensagem",
                "Redis conectado com sucesso!"
        );

        return redis.opsForValue().get("mensagem");
    }
}
