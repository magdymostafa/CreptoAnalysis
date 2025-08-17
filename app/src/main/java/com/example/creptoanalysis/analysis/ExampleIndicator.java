package com.example.creptoanalysis.analysis;

import com.example.creptoanalysis.analysis.Analyzer.Signal;
import java.util.List;

public class ExampleIndicator {

    // خوارزمية مبدئية (مجرد مثال)
    public static Signal getSignal(List<Double> closes) {
        if (closes.size() < 2) return Signal.HOLD;

        double last = closes.get(closes.size() - 1);
        double prev = closes.get(closes.size() - 2);

        if (last > prev * 1.01) return Signal.BUY;
        else if (last < prev * 0.99) return Signal.SELL;
        else return Signal.HOLD;
    }
}
