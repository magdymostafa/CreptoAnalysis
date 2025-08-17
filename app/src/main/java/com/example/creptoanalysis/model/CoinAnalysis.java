package com.example.creptoanalysis.model;

import com.example.creptoanalysis.analysis.Analyzer.Signal;

public class CoinAnalysis {
    private String symbol;
    private double price;
    private Signal signal;
    private int score; // جديد

    public CoinAnalysis(String symbol, double price, Signal signal, int score) {
        this.symbol = symbol;
        this.price = price;
        this.signal = signal;
        this.score = score;
    }

    public String getSymbol() { return symbol; }
    public double getPrice() { return price; }
    public Signal getSignal() { return signal; }
    public int getScore() { return score; } // جديد
}
