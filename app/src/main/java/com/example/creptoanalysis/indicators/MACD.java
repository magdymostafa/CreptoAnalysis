package com.example.creptoanalysis.indicators;

import com.example.creptoanalysis.analysis.Analyzer.Signal;
import java.util.List;

public class MACD {
    public static Signal getSignal(List<Double> closes) {
        if (closes.size() < 26) return Signal.HOLD;

        double ema12 = ema(closes, 12);
        double ema26 = ema(closes, 26);
        double macd = ema12 - ema26;
        double signalLine = ema(closes.subList(closes.size() - 9, closes.size()), 9);

        if (macd > signalLine) return Signal.BUY;
        else if (macd < signalLine) return Signal.SELL;
        return Signal.HOLD;
    }

    private static double ema(List<Double> data, int period) {
        double k = 2.0 / (period + 1);
        double ema = data.get(0);
        for (int i = 1; i < data.size(); i++) {
            ema = data.get(i) * k + ema * (1 - k);
        }
        return ema;
    }
}
