package com.deepak.order.dto;

public record TradeRequestDto(
    String symbol,
    String orderType, 
    int quantity,
    double executionPrice
) {}