package com.deepak.order.ipc;

import org.springframework.cloud.client.loadbalancer.LoadBalancerInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.web.client.RestClient;

@Configuration
public class StockRestClient {


    @Primary
    @Bean(name = "regularRestClient")
    public RestClient restClient() {
        return RestClient.create();
    }


    @Bean(name = "stockLoadBalancedRestClient")
    public RestClient loadbalancedRestClient(LoadBalancerInterceptor loadBalancerInterceptor) {
        return RestClient.builder()
                .requestInterceptor(loadBalancerInterceptor) // This attaches the Spring Cloud load balancer
                .build();
    }
}