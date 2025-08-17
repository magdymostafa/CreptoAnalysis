package com.example.creptoanalysis;

import com.example.creptoanalysis.indicators.CMO;
import com.example.creptoanalysis.indicators.IndicatorUtils;
import java.util.List;
import com.example.creptoanalysis.indicators.MACD;
import com.example.creptoanalysis.indicators.Momentum;
import com.example.creptoanalysis.indicators.RSI;
import com.example.creptoanalysis.indicators.VWAP;

public class Analyzer {

    public static com.example.creptoanalysis.analysis.Analyzer.Signal analyzeCoin(List<Double> closes) {
        int score = 0;

        score += RSI.getSignal(closes, 14).getValue();
        score += MACD.getSignal(closes).getValue();
        score += CMO.getSignal(closes).getValue();
        score += VWAP.getSignal(closes).getValue();
        score += Momentum.getSignal(closes).getValue();

        if (score >= 5) return com.example.creptoanalysis.analysis.Analyzer.Signal.BUY_STRONG;
        else if (score >= 3) return com.example.creptoanalysis.analysis.Analyzer.Signal.BUY;
        else if (score <= -5) return com.example.creptoanalysis.analysis.Analyzer.Signal.SELL_STRONG;
        else if (score <= -3) return com.example.creptoanalysis.analysis.Analyzer.Signal.SELL;
        else return com.example.creptoanalysis.analysis.Analyzer.Signal.HOLD;
    }

}
