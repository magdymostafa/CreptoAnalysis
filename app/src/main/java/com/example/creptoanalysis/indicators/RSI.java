package com.example.creptoanalysis.indicators;

import com.example.creptoanalysis.analysis.Analyzer.Signal;
import java.util.List;

public class RSI {
    public static Signal getSignal(List<Double> closes, int period) {
        if (closes.size() < period + 1) return Signal.HOLD;

        double gains = 0, losses = 0;
        for (int i = closes.size() - period; i < closes.size(); i++) {
            double change = closes.get(i) - closes.get(i - 1);
            if (change > 0) gains += change;
            else losses -= change;
        }

        double rs = (losses == 0) ? 100 : (gains / losses);
        double rsi = 100 - (100 / (1 + rs));

        if (rsi > 70) return Signal.SELL_STRONG;
        if (rsi > 60) return Signal.SELL;
        if (rsi < 30) return Signal.BUY_STRONG;
        if (rsi < 40) return Signal.BUY;
        return Signal.HOLD;
    }
}
