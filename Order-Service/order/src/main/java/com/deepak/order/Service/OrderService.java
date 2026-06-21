package com.deepak.order.Service;

import java.util.List;

import com.deepak.order.dto.OrderDto;
import com.deepak.order.dto.TradeRequestDto;
import com.deepak.order.model.orderEntity;



public interface OrderService {
   
    List<OrderDto> findAllOrders();
 void  purchaseOrder(
    Long  orderId,TradeRequestDto orderDto);
   void deleteOrder(Long orderId);
    Long updateOrder(Long orderId, OrderDto updatedOrderDto);
    orderEntity saveNewPendingOrder(OrderDto orderDto);
}