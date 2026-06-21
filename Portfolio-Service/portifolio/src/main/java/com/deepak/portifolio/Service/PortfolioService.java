package com.deepak.portifolio.Service;

import com.deepak.portifolio.dto.PortfolioSummaryDto;

public interface PortfolioService {
boolean verifyFunds(String userId, double totalCost);
    
void processTrade(String userId, String symbol, String orderType, int quantity, double executionPrice);

PortfolioSummaryDto getUserPortfolio(String userId);
    
} 
