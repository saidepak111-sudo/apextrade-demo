package com.deepak.stockPriceManipulator.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deepak.stockPriceManipulator.Service.PriceService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping("/api/stocks")
@RequiredArgsConstructor
public class PriceController {
private final PriceService priceService;
 @GetMapping("/{stockSymbol}")
 public double getMethodName(@PathVariable String stockSymbol) {
     return priceService.getCurrentPrice(stockSymbol);
 }
 
 @GetMapping
 public ResponseEntity<?> getAllStockPrices() {
     return new ResponseEntity<>(priceService.getAll(),HttpStatus.OK);
 }
 
}
