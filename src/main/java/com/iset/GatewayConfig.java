package com.iset;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {
    
    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
            .route("customer_custom_route", r -> r
                .path("/my-custom-customers", "/my-custom-customers/**")
                .filters(f -> f
                    .rewritePath("/my-custom-customers$", "/customers")
                    .rewritePath("/my-custom-customers/(?<segment>.*)", "/customers/${segment}"))
                .uri("lb://CUSTOMER-SERVICE"))
            
            .route("inventory_custom_route", r -> r
                .path("/my-products", "/my-products/**")
                .filters(f -> f
                    .rewritePath("/my-products$", "/products")
                    .rewritePath("/my-products/(?<segment>.*)", "/products/${segment}"))
                .uri("lb://INVENTORY-SERVICE"))
            
            .route("billing_service_route", r -> r
                .path("/billing-service/**", "/BILLING-SERVICE/**")
                .filters(f -> f
                    .rewritePath("/billing-service/(?<segment>.*)", "/${segment}")
                    .rewritePath("/BILLING-SERVICE/(?<segment>.*)", "/${segment}"))
                .uri("lb://BILLING-SERVICE"))
            
            .build();
    }
}