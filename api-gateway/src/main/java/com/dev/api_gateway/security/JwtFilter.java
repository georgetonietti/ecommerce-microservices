package com.dev.api_gateway.security;

import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.support.ServerWebExchangeUtils;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.net.URI;
import java.util.List;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class JwtFilter implements GlobalFilter {

    private final JwtValidator validator;

    private static final List<String> PUBLIC_ROUTES = List.of(
            "/api/v1/auth"
    );

    private boolean isPublicRoute(ServerWebExchange exchange) {
        Set<URI> urls = exchange.getAttribute(
                ServerWebExchangeUtils.GATEWAY_ORIGINAL_REQUEST_URL_ATTR
        );

        if (urls == null || urls.isEmpty()) {
            return false;
        }

        String path = urls.iterator().next().getPath();

        return PUBLIC_ROUTES.stream()
                .anyMatch(route -> path.equals(route) || path.startsWith(route + "/"));
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        boolean isPublic = isPublicRoute(exchange);

        if (isPublic) {
            return chain.filter(exchange);
        }

        String authHeader = exchange.getRequest()
                .getHeaders()
                .getFirst(HttpHeaders.AUTHORIZATION);

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }

        String token = authHeader.replace("Bearer ", "");

        try {
            Claims claims = validator.validate(token);

            String email = claims.getSubject();

            ServerWebExchange mutated = exchange.mutate()
                    .request(r -> r.header("X-User-Email", email))
                    .build();

            return chain.filter(mutated);

        } catch (Exception e) {
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }
    }
}
