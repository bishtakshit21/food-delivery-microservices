package com.project.restaurantMicroservice.security;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Arrays;

@Component
public class roleCheckInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (!(handler instanceof HandlerMethod handlerMethod)) {
            return true;
        }

        // Check method-level @RequireRole first, then class-level
        requiredRole requireRole = handlerMethod.getMethodAnnotation(requiredRole.class);
        if (requireRole == null) {
            requireRole = handlerMethod.getBeanType().getAnnotation(requiredRole.class);
        }

        // No @RequireRole on this endpoint -> public or any authenticated user allowed
        if (requireRole == null) {
            return true;
        }

        String userRole = request.getHeader("X-User-Role");
        if (userRole == null || userRole.isBlank()) {
            response.sendError(HttpStatus.FORBIDDEN.value(), "Missing X-User-Role header");
            return false;
        }

        boolean authorized = Arrays.stream(requireRole.value())
                .anyMatch(allowed -> allowed.equalsIgnoreCase(userRole.trim()));

        if (!authorized) {
            response.sendError(HttpStatus.FORBIDDEN.value(), "Insufficient permissions for role: " + userRole);
            return false;
        }

        return true;
    }
}
