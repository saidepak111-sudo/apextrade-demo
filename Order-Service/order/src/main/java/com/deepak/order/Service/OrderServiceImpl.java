package com.deepak.order.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.deepak.order.Repository.OrderRepository;
import com.deepak.order.dto.OrderDto;
import com.deepak.order.dto.TradeRequestDto;
import com.deepak.order.ipc.PortfolioClient;
import com.deepak.order.model.orderEntity;
import com.deepak.order.model.OrderStatusEnum;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
   
    private final OrderRepository orderRepository;
    private final PortfolioClient portfolioClient;
    @Override
    public List<OrderDto> findAllOrders() {
       return orderRepository.findAll()
               .stream()
               .map(order -> new OrderDto(
                   order.getSymbol(),
                   order.getUserId(),
                   order.getOrderType().name(), 
                   order.getQuantity(),
                   order.getTargetPrice(),
                   order.getOrderStatus().name() 
               )).toList();
    }
@Override
    @Transactional
    public void purchaseOrder(Long orderId, TradeRequestDto orderDto) { // 💡 Change first parameter to orderId
        orderEntity order = orderRepository.findById(orderId)
            .orElseThrow(() -> new RuntimeException("Order not found with ID: " + orderId));

        if (order.getOrderStatus() != com.deepak.order.model.OrderStatusEnum.PENDING) {
            return; 
        }

        portfolioClient.orderToPortfolioPurchase(order.getUserId(), orderDto);

        order.setOrderStatus(com.deepak.order.model.OrderStatusEnum.COMPLETED);
        orderRepository.save(order);
    }
    @Override
    @Transactional
    public Long updateOrder(Long orderId, OrderDto updatedOrderDto) {
        orderEntity existingOrder = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with ID: " + orderId));
        
        if (existingOrder.getOrderStatus() != OrderStatusEnum.PENDING) {
            throw new IllegalStateException("Cannot update an order that is already " + existingOrder.getOrderStatus());
        }

        existingOrder.setQuantity(updatedOrderDto.quantity());
        existingOrder.setTargetPrice(updatedOrderDto.TargetPrice());
        
        return orderRepository.save(existingOrder).getId();
    }

    @Override
    @Transactional
    public void deleteOrder(Long orderId) {
        orderEntity existingOrder = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with ID: " + orderId));
        
        if (existingOrder.getOrderStatus() != OrderStatusEnum.PENDING) {
            throw new IllegalStateException("Cannot cancel an order that is already " + existingOrder.getOrderStatus());
        }

        existingOrder.setOrderStatus(OrderStatusEnum.REJECTED);
        orderRepository.save(existingOrder);
    }

    @Override
    @Transactional
    public orderEntity saveNewPendingOrder(OrderDto orderDto) {
        orderEntity newOrder = new orderEntity();
        newOrder.setSymbol(orderDto.symbol().toUpperCase());
        newOrder.setUserId(orderDto.userId());
        newOrder.setOrderType(com.deepak.order.model.OrderTypeEnum.valueOf(orderDto.orderType().toUpperCase())); 
        newOrder.setQuantity(orderDto.quantity());
        newOrder.setTargetPrice(orderDto.TargetPrice());
        newOrder.setOrderStatus(com.deepak.order.model.OrderStatusEnum.PENDING);

        return orderRepository.save(newOrder);
    }
}