package com.dev.api_gateway;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.filter.factory.StripPrefixGatewayFilterFactory;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ApiGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiGatewayApplication.class, args);
	}

	@Value("${AUTH_SERVICE_URL}")
	private String authServiceUrl;

	@Value("${USER_SERVICE_URL}")
	private String userServiceUrl;

	@Value("${PRODUCT_SERVICE_URL}")
	private String productServiceUrl;

	@Value("${ORDER_SERVICE_URL}")
	private String orderServiceUrl;

	@Value("${PAYMENT_SERVICE_URL}")
	private String paymentServiceUrl;

	@Bean
	public RouteLocator myRoutes(RouteLocatorBuilder builder) {
		return builder.routes()
				.route(p -> p
						.path("/api/v1/auth/**")
						.filters(f -> f.stripPrefix(1))
						.uri(authServiceUrl))
				.route(p -> p
					.path("/api/v1/users/**")
						.filters(f -> f.stripPrefix(1))
					.uri(userServiceUrl))
				.route(p -> p
					.path("/api/v1/products/**")
						.filters(f -> f.stripPrefix(1))
					.uri(productServiceUrl))
				.route(p -> p
					.path("/api/v1/orders/**")
						.filters(f -> f.stripPrefix(1))
					.uri(orderServiceUrl))
				.route(p -> p
					.path("/api/v1/payments/**")
						.filters(f -> f.stripPrefix(1))
					.uri(paymentServiceUrl))
				.build();
	}

}
