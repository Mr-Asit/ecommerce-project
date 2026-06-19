package com.example.gateway1.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class FallbackController {
    @RequestMapping("/fallback/product")
    public Mono<String> fallback() {
        return Mono.just("Fallback response for product service");
    }
}
