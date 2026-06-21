package com.deepak.order.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.deepak.order.Repository.OrderRepository;
import com.deepak.order.dto.TradeRequestDto;
import com.deepak.order.model.OrderStatusEnum;
import com.deepak.order.model.OrderTypeEnum;
import com.deepak.order.model.orderEntity;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service 
@RequiredArgsConstructor
public class OrderTrigger {
    
    private final OrderRepository orderRepository;
    private final OrderService orderService;
    @Qualifier("stockLoadBalancedRestClient")
    private final RestClient restClient;

    @Value("${stock.base.uri:http://localhost:8080}")
    private String stockUri;

    @Scheduled(fixedDelay = 500)
    public void triggerThePurchase() {
     
        List<orderEntity> orderList = orderRepository.findByOrderStatus(OrderStatusEnum.PENDING);
                      
        for (var order : orderList) {
           
            try {
                String symbol = order.getSymbol();
              
                double currentPrice = restClient.get()
                                     .uri(stockUri+"/api/stocks/{symbol}", symbol) 
                                     .retrieve()
                                     .body(Double.class);                   
                
                boolean isTargetHit = false;

                if (order.getOrderType() == OrderTypeEnum.BUY && currentPrice <= order.getTargetPrice()) {
                    isTargetHit = true;
                }
                else if (order.getOrderType() == OrderTypeEnum.SELL && currentPrice >= order.getTargetPrice()) {
                    isTargetHit = true;
                }

                if (isTargetHit) {
                    log.info("Target Hit! Processing order ID: {} for {}", order.getId(), order.getUserId());
                    TradeRequestDto orderDto = new TradeRequestDto(
                        order.getSymbol(), 
                        order.getOrderType().name(), 
                        (int) order.getQuantity(), 
                        currentPrice 
                    );
                    
                  
                    orderService.purchaseOrder(order.getId(), orderDto);
                }
            } catch (Exception e) {
                log.error("Failed to process matching threshold for Order ID: {}. Error: {}", order.getId(), e.getMessage());
            }
        }
    }
}