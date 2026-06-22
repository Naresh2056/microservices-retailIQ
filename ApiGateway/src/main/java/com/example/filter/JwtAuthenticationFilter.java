package com.example.filter;

import com.example.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

@Component
public class JwtAuthenticationFilter implements GlobalFilter, Ordered {

    @Autowired
    private JwtUtil jwtUtil;

    private static final List<String> PUBLIC_ENDPOINTS = List.of(
            "/loginapi/login",
            "/appuserapi/add"
    );

    private static final Map<String, List<String>> ROLE_ACCESS = Map.ofEntries(
            Map.entry("/user",                List.of("ADMIN")),
            Map.entry("/role",                List.of("ADMIN")),
            Map.entry("/auditlog",            List.of("ADMIN")),
            Map.entry("/product",             List.of("ADMIN", "ECOMMERCE_MANAGER", "STORE_ASSOCIATE")),
            Map.entry("/pricelist",           List.of("ADMIN", "ECOMMERCE_MANAGER", "MARKETING_MANAGER")),
            Map.entry("/promotion",           List.of("ADMIN", "ECOMMERCE_MANAGER", "MARKETING_MANAGER")),
            Map.entry("/promotionType",       List.of("ADMIN", "ECOMMERCE_MANAGER", "MARKETING_MANAGER")),
            Map.entry("/order",               List.of("ADMIN", "FULFILLMENT_MANAGER", "STORE_ASSOCIATE", "CUSTOMER_SERVICE_AGENT")),
            Map.entry("/fulfillment",         List.of("ADMIN", "FULFILLMENT_MANAGER", "STORE_ASSOCIATE")),
            Map.entry("/notification",        List.of("ADMIN", "CUSTOMER_SERVICE_AGENT")),
            Map.entry("/integration", List.of("ADMIN")) ,
            Map.entry("/location",            List.of("ADMIN", "FULFILLMENT_MANAGER", "INVENTORY_PLANNER", "STORE_ASSOCIATE")),
            Map.entry("/inventory",           List.of("ADMIN", "INVENTORY_PLANNER", "STORE_ASSOCIATE", "FULFILLMENT_MANAGER")),
            Map.entry("/customerprofile",     List.of("ADMIN", "CUSTOMER_SERVICE_AGENT", "STORE_ASSOCIATE")),
            Map.entry("/api/recommendation", List.of("ADMIN", "ECOMMERCE_MANAGER", "MARKETING_MANAGER")),
            Map.entry("/forecast", List.of("ADMIN", "INVENTORY_MANAGER", "STORE_ASSOCIATE")),
            Map.entry("/replenishment", List.of("ADMIN", "INVENTORY_MANAGER", "STORE_ASSOCIATE")),// ADD THIS
            Map.entry("/api/kpi", List.of("ADMIN"))
    );

    @Override
    public Mono<Void> filter(ServerWebExchange exchange,
                             GatewayFilterChain chain) {

        String path = exchange.getRequest().getURI().getPath();
        System.out.println("Gateway filter: " + path);

        for (String endpoint : PUBLIC_ENDPOINTS) {
            if (path.contains(endpoint)) {
                System.out.println("Public endpoint - skipping auth");
                return chain.filter(exchange);
            }
        }

        String authHeader = exchange.getRequest()
                .getHeaders()
                .getFirst("Authorization");

        System.out.println("Auth header present: " + (authHeader != null));

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            System.out.println("No token - 401");
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }

        String token = authHeader.substring(7);
        boolean valid = jwtUtil.validateToken(token);
        System.out.println("Token valid: " + valid);

        if (!valid) {
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }

        String username = jwtUtil.extractUsername(token);
        String role     = jwtUtil.extractRole(token);
        System.out.println("Username: " + username + " Role: " + role);

        for (Map.Entry<String, List<String>> entry : ROLE_ACCESS.entrySet()) {
            if (path.startsWith(entry.getKey())) {
                if (!entry.getValue().contains(role)) {
                    System.out.println("Access denied for role: " + role);
                    exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
                    return exchange.getResponse().setComplete();
                }
                break;
            }
        }

        ServerWebExchange modifiedExchange = exchange.mutate()
                .request(r -> r
                        .header("X-Username", username)
                        .header("X-Role", role))
                .build();

        return chain.filter(modifiedExchange);
    }

    @Override
    public int getOrder() {
        return -1;
    }
}