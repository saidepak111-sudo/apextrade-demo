package com.deepak.order.ipc;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.deepak.order.dto.TradeRequestDto;
@FeignClient(name="portfolio-service")
public interface PortfolioClient {
  @PostMapping("/{user_id}/processtrade")
  void orderToPortfolioPurchase(@PathVariable("user_id") String userId, @RequestBody TradeRequestDto order);
}