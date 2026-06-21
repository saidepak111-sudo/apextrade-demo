package com.deepak.stockPriceManipulator.Exception;

public class StockNotFoundException  extends RuntimeException{
 public StockNotFoundException (String message) {
    super(message);
 }
}
