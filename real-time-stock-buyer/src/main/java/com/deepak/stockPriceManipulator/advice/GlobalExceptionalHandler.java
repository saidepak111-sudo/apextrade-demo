package com.deepak.stockPriceManipulator.advice;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.deepak.stockPriceManipulator.Exception.StockNotFoundException;

@RestControllerAdvice
public class GlobalExceptionalHandler {
@ExceptionHandler(StockNotFoundException.class)
public Map<String,String> stockNotFoundExceptionHandler (StockNotFoundException exception) {
    Map<String,String> error=new HashMap<String,String>() ;
    error.put(exception.getClass().toString(),exception.getMessage());
    return error;
}
}
