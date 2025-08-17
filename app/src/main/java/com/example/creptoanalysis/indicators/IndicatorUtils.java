package com.example.creptoanalysis.indicators;

public class IndicatorUtils {
    public static final int SELL_STRONG = -2;
    public static final int SELL = -1;
    public static final int HOLD = 0;
    public static final int BUY = 1;
    public static final int BUY_STRONG = 2;

    public static String getSignalText(int signal) {
        switch (signal) {
            case SELL_STRONG: return "بيع قوي";
            case SELL: return "بيع";
            case BUY: return "شراء";
            case BUY_STRONG: return "شراء قوي";
            default: return "انتظار";
        }
    }
}
