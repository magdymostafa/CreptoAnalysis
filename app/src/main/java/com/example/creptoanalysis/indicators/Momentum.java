package com.example.creptoanalysis.indicators;

import com.example.creptoanalysis.analysis.Analyzer.Signal;
import java.util.List;

public class Momentum {
    public static Signal getSignal(List<Double> closes) {
        return closes.get(closes.size()-1) > closes.get(0) ? Signal.BUY : Signal.SELL;
    }
}
