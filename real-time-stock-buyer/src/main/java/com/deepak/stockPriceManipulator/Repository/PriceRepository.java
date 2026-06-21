package com.deepak.stockPriceManipulator.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deepak.stockPriceManipulator.model.StockSymbol;

public interface PriceRepository extends JpaRepository<StockSymbol, Long> {

    Optional<StockSymbol> findBySymbol(String stockSymbol);

}
