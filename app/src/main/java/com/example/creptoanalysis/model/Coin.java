package com.example.creptoanalysis.model;

import com.google.gson.annotations.SerializedName;

public class Coin {
    @SerializedName("symbol")
    private String symbol;

    @SerializedName("lastPrice")
    private String lastPrice;

    @SerializedName("priceChangePercent")
    private String priceChangePercent;

    public String getSymbol() { return symbol; }
    public String getLastPrice() { return lastPrice; }
    public String getPriceChangePercent() { return priceChangePercent; }
}
