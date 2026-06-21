package com.deepak.apigateway.Security;

import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.function.Predicate;

@Component
public class RouteValidator {

    public static final List<String> allowedUri = List.of(
            "/api/auth/register",
            "/api/auth/login",
            "/eureka" 
    );

    public final Predicate<ServerHttpRequest> isSecured = request -> {
        String path = request.getURI().getPath();
        
        return allowedUri.stream()
                .noneMatch(uri -> path.equals(uri) || path.startsWith(uri + "/"));
    };
}