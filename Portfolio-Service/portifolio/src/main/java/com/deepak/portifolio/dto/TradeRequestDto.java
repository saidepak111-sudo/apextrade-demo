package com.deepak.portifolio.dto;

public record TradeRequestDto(
    String symbol,
    String orderType, 
    int quantity,
    double executionPrice
) {}