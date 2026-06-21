package com.deepak.stockPriceManipulator.Service;

import java.util.List;

import com.deepak.stockPriceManipulator.dto.PriceDto;

public interface PriceService {
    double getCurrentPrice(String stockSymbol);

    List<PriceDto> getAll();

}
