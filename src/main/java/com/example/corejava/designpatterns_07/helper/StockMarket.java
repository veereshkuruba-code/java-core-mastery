package com.example.corejava.designpatterns_07.helper;

import java.util.ArrayList;
import java.util.List;

public class StockMarket
        implements Subject {

    private final List<Observer> observers =
            new ArrayList<>();

    private int stockPrice;

    @Override
    public void subscribe(
            Observer observer) {

        observers.add(observer);
    }

    @Override
    public void unsubscribe(
            Observer observer) {

        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {

        for (Observer observer : observers) {

            observer.update(stockPrice);
        }
    }

    public void setStockPrice(
            int stockPrice) {

        this.stockPrice = stockPrice;

        notifyObservers();
    }
}