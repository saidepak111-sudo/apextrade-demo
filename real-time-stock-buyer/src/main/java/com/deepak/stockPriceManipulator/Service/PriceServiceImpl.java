package com.deepak.stockPriceManipulator.Service;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.deepak.stockPriceManipulator.Repository.PriceRepository;
import com.deepak.stockPriceManipulator.dto.PriceDto;
import com.deepak.stockPriceManipulator.model.StockSymbol;
import com.deepak.stockPriceManipulator.Exception.*;
import lombok.RequiredArgsConstructor;
@RequiredArgsConstructor
@Service
public class PriceServiceImpl implements PriceService {
     private final PriceRepository priceRepository;
    @Override
    public double getCurrentPrice(String stockSymbol) {
        StockSymbol stock = priceRepository.findBySymbol(stockSymbol)
                                           .orElseThrow(()->new StockNotFoundException("This stock is not Avaible"));
        return stock.getCurrentPrice();
      
    }
   private double getRandomPrice(double basePrice) {    
        return basePrice + (Math.random() - 0.5) * 10; 
       
    }
    @Scheduled(fixedDelay = 500)
    public  void stockUpdater () {
      List<StockSymbol> obj=priceRepository.findAll()
                    .stream()
                     .map(stock -> {
                       double newPrice=getRandomPrice(stock.getCurrentPrice());
                       newPrice=Math.max(0.01,newPrice);
                     stock.setCurrentPrice(newPrice);
                     return stock;
                  })
                  .collect(Collectors.toList());
    priceRepository.saveAll(obj);
                
                    
    }
    @Override
    public List<PriceDto> getAll() {
       return priceRepository.findAll()
                      .stream()
                      .map(stock->new PriceDto(stock.getSymbol(),stock.getCurrentPrice()))
                      .toList();
    }

}
