package com.deepak.portifolio.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.deepak.portifolio.Repository.UserPortfolioRepository;
import com.deepak.portifolio.dto.AssetElementDto;
import com.deepak.portifolio.dto.PortfolioSummaryDto;
import com.deepak.portifolio.enums.OrderTypeEnum;
import com.deepak.portifolio.model.AssetHolding;
import com.deepak.portifolio.model.UserPortfolio;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor

public class PortfolioServiceImpl implements PortfolioService {
    private final  UserPortfolioRepository userPortfolioRepository;

    @Override
    public boolean verifyFunds(String userId, double totalCost) {
    UserPortfolio user = userPortfolioRepository.findByUserId(userId)
            .orElseThrow(() -> new RuntimeException("Portfolio not found for user: " + userId));
    return user.getBalance()>=totalCost;
    }

    @Override
    public void processTrade(String userId, String symbol, String orderType, int quantity, double executionPrice) {
     UserPortfolio user=userPortfolioRepository.findByUserId(userId).orElseThrow();
     OrderTypeEnum action=OrderTypeEnum.valueOf(orderType);
     if (action.getCode()==1) {
       buyStock(user, symbol, quantity, executionPrice);
     }
     else if (action.getCode()==2) {
       sellStock(user, symbol, quantity, executionPrice);
     }

    }

  @Override
public PortfolioSummaryDto getUserPortfolio(String userId) {
    UserPortfolio user = userPortfolioRepository.findByUserId(userId)
            .orElseThrow(() -> new RuntimeException("Portfolio not found for user: " + userId));

    List<AssetElementDto> cleanAssets = user.getAssets().stream()
            .map(asset -> new AssetElementDto(asset.getSymbol(), asset.getQuantity()))
            .toList();

    return new PortfolioSummaryDto(user.getUserId(), user.getBalance(), cleanAssets);
}

    private void  buyStock (UserPortfolio user, String symbol, int quantity, double executionPrice) {
       if (user.getBalance()<executionPrice) {
        throw new RuntimeException("Insufficient funds to complete this transaction.");
       }
       AssetHolding existingAsset=user.getAssets()
                                .stream()
                                .filter(asset->asset.getSymbol().equalsIgnoreCase(symbol))
                                .findFirst()
                                .orElse(null);
          user.setBalance(user.getBalance() - executionPrice);
        if (existingAsset==null) {
            AssetHolding newAsset = new AssetHolding();
            newAsset.setSymbol(symbol.toUpperCase());
            newAsset.setQuantity(quantity);
            newAsset.setPortfolio(user);
            user.getAssets().add(newAsset);
        }
        else {
             existingAsset.setQuantity(existingAsset.getQuantity()+quantity);
        }
       userPortfolioRepository.save(user);
    }
    private void sellStock(UserPortfolio user, String symbol, int quantity, double totalRevenue) {
        AssetHolding existingAsset = user.getAssets().stream()
                .filter(asset -> asset.getSymbol().equalsIgnoreCase(symbol))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("You do not own any shares of " + symbol));

        if (existingAsset.getQuantity() < quantity) {
            throw new RuntimeException("You do not own enough shares to sell this amount.");
        }

        existingAsset.setQuantity(existingAsset.getQuantity() - quantity);

        if (existingAsset.getQuantity() == 0) {
            user.getAssets().remove(existingAsset);
        }

        user.setBalance(user.getBalance() + totalRevenue);

        userPortfolioRepository.save(user);
    }

}
