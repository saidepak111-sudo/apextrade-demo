package com.deepak.order.dto;


public record OrderDto(String symbol,String userId,
String orderType,
 double quantity,
 double TargetPrice,
String orderStatus) {

}
