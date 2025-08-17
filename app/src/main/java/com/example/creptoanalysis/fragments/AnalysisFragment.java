package com.example.creptoanalysis.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.example.creptoanalysis.R;
import com.example.creptoanalysis.adapter.CoinAnalysisAdapter;
import com.example.creptoanalysis.analysis.Analyzer;
import com.example.creptoanalysis.data.BinanceApi;
import com.example.creptoanalysis.model.CoinAnalysis;

import java.util.ArrayList;
import java.util.List;

public class AnalysisFragment extends Fragment {

    private RecyclerView recyclerView;
    private CoinAnalysisAdapter adapter;
    private SwipeRefreshLayout swipeRefresh;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_analysis, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        swipeRefresh = view.findViewById(R.id.swipe_refresh);

        loadData();

        swipeRefresh.setOnRefreshListener(this::loadData);

        return view;
    }

    private void loadData() {
        swipeRefresh.setRefreshing(true);

        new Thread(() -> {
            BinanceApi api = new BinanceApi();
            List<CoinAnalysis> list = new ArrayList<>();

            // مثال أعلى 10 عملات متغيرة
            String[] symbols = {"BTCUSDT","ETHUSDT","BNBUSDT","XRPUSDT","ADAUSDT",
                    "SOLUSDT","DOGEUSDT","DOTUSDT","MATICUSDT","LTCUSDT"};

            for (String symbol : symbols) {
                List<Double> closes = api.getEightHourCloses(symbol, 50);
                double lastPrice = closes.get(closes.size() - 1);
                Analyzer.Result result = Analyzer.analyzeCoinWithScore(closes);
                list.add(new CoinAnalysis(symbol, lastPrice, result.signal, result.score));
            }

            // ترتيب حسب score تنازلي
            list.sort((c1, c2) -> Integer.compare(c2.getScore(), c1.getScore()));

            requireActivity().runOnUiThread(() -> {
                adapter = new CoinAnalysisAdapter(list);
                recyclerView.setAdapter(adapter);
                swipeRefresh.setRefreshing(false);
            });
        }).start();
    }
}
