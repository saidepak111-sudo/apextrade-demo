package com.deepak.order.Config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import jakarta.servlet.http.HttpServletRequest;
@Configuration
public class OpenFiegnConfig implements RequestInterceptor{

    @Override
    public void apply(RequestTemplate arg0) {
        ServletRequestAttributes attributes= (ServletRequestAttributes)RequestContextHolder.getRequestAttributes();
        if (attributes!=null) {
            HttpServletRequest request=attributes.getRequest();
            String authorizationHeader = request.getHeader("Authorization");
            
    
            if (authorizationHeader != null && !authorizationHeader.isEmpty()) {
                arg0.header("Authorization", authorizationHeader);

            }
        }
    }
}
