package com.deepak.portifolio.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deepak.portifolio.Service.PortfolioService;
import com.deepak.portifolio.dto.TradeRequestDto;

import lombok.RequiredArgsConstructor;
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/portfolio")
public class PortfolioController {
    private final PortfolioService portfolioService;

    @GetMapping("/{user_id}")
    public ResponseEntity<?> getPortfolio(@PathVariable("user_id") String userId) {
        return new ResponseEntity<>(portfolioService.getUserPortfolio(userId), HttpStatus.OK);
    }

    @PostMapping("/{user_id}/processtrade")
    public ResponseEntity<?> purchaseStock(@PathVariable("user_id") String userId,
                                           @RequestBody TradeRequestDto tradeRequestDto) {
        portfolioService.processTrade(userId, tradeRequestDto.symbol(), tradeRequestDto.orderType(), tradeRequestDto.quantity(), tradeRequestDto.executionPrice());
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{user_id}/canpurchase/{totalcost}")
    public ResponseEntity<?> getPortfolio(@PathVariable("user_id") String userId, @PathVariable double totalcost) {
        return new ResponseEntity<>(portfolioService.verifyFunds(userId, totalcost), HttpStatus.OK);
    }
}
