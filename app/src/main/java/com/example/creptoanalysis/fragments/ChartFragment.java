package com.example.creptoanalysis.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.creptoanalysis.R;

public class ChartFragment extends Fragment {

    private static final String ARG_COIN_ID = "coin_id";
    private String coinId;
    WebView webView;
    public static ChartFragment newInstance(String coinId) {
        ChartFragment fragment = new ChartFragment();
        Bundle args = new Bundle();
        args.putString(ARG_COIN_ID, coinId);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            coinId = getArguments().getString(ARG_COIN_ID);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_chart, container, false);

         webView = view.findViewById(R.id.webview_chart);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);

        // HTML يحتوي على مكتبة Lightweight Charts
        String html = "<!DOCTYPE html>" +
                "<html>" +
                "<head>" +
                "<meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">" +
                "<script src=\"https://unpkg.com/lightweight-charts/dist/lightweight-charts.standalone.production.js\"></script>" +
                "</head>" +
                "<body style='margin:0;padding:0;'>" +
                "<div id=\"chart\" style=\"width:100%; height:100%;\"></div>" +
                "<script>" +
                "var chart = LightweightCharts.createChart(document.getElementById('chart'), {width: window.innerWidth, height: window.innerHeight});" +
                "var candleSeries = chart.addCandlestickSeries();" +
                "// بيانات وهمية (تقدر تستبدلها من API Binance حسب coinId)" +
                "candleSeries.setData([" +
                "{ time: '2023-04-11', open: 80.01, high: 96.63, low: 76.64, close: 90.01 }," +
                "{ time: '2023-04-12', open: 90.01, high: 96.63, low: 86.64, close: 92.01 }," +
                "{ time: '2023-04-13', open: 92.01, high: 100.63, low: 88.64, close: 95.01 }" +
                "]);" +
                "</script>" +
                "</body>" +
                "</html>";

        webView.loadDataWithBaseURL(null, html, "text/html", "UTF-8", null);

        return view;


    }
    public void loadChart(String coinId) {
        if (webView != null) {
            String url = "https://www.tradingview.com/chart/?symbol=" + coinId;
            webView.loadUrl(url);
        }
    }


}
