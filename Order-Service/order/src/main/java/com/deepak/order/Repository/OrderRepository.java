package com.deepak.order.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deepak.order.model.OrderStatusEnum;
import com.deepak.order.model.orderEntity;

public interface OrderRepository extends JpaRepository<orderEntity,Long>{

    List<orderEntity> findByOrderStatus(String string);

    Optional<orderEntity> findByUserIdAndSymbolAndOrderStatus(String user_id, String symbol, OrderStatusEnum pending);

    List<orderEntity> findByOrderStatus(OrderStatusEnum pending);

}
