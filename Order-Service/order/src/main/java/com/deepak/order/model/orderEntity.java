package com.deepak.order.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="orders")
public class orderEntity {
@Id
@GeneratedValue(strategy = GenerationType.AUTO)
 private Long id;
 private String userId;
 private String symbol;
 private double quantity;
 private double TargetPrice;
@Enumerated(EnumType.STRING)
@Column(name = "order_type")
private OrderTypeEnum orderType;

@Enumerated(EnumType.STRING)
@Column(name = "order_status")
private OrderStatusEnum orderStatus;

}
