package com.example.creptoanalysis.analysis;

import com.example.creptoanalysis.indicators.RSI;
import com.example.creptoanalysis.indicators.MACD;
import com.example.creptoanalysis.indicators.CMO;
import com.example.creptoanalysis.indicators.VWAP;
import com.example.creptoanalysis.indicators.Momentum;

import java.util.List;

public class Analyzer {

    public enum Signal {
        SELL_STRONG(-2), SELL(-1), HOLD(0), BUY(1), BUY_STRONG(2);

        private final int value;
        Signal(int v) { value = v; }
        public int getValue() { return value; }
    }

    public static class Result {
        public Signal signal;
        public int score;
        public Result(Signal s, int sc) { signal = s; score = sc; }
    }

    // تحليل العملة مع حساب score
    public static Result analyzeCoinWithScore(List<Double> closes) {
        int score = 0;

        // جمع نتائج كل مؤشر
        score += RSI.getSignal(closes, 14).getValue();
        score += MACD.getSignal(closes).getValue();
        score += CMO.getSignal(closes).getValue();
        score += VWAP.getSignal(closes).getValue();
        score += Momentum.getSignal(closes).getValue();

        Signal finalSignal;
        if (score >= 5) finalSignal = Signal.BUY_STRONG;
        else if (score >= 3) finalSignal = Signal.BUY;
        else if (score <= -5) finalSignal = Signal.SELL_STRONG;
        else if (score <= -3) finalSignal = Signal.SELL;
        else finalSignal = Signal.HOLD;

        return new Result(finalSignal, score);
    }
}
