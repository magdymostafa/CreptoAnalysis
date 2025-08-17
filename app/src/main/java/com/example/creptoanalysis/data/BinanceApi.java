package com.example.creptoanalysis.data;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONArray;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class BinanceApi {

    private static final String BASE_URL = "https://api.binance.com/api/v3/klines";
    private final OkHttpClient client = new OkHttpClient();

    // جلب بيانات 8 ساعات
    public List<Double> getEightHourCloses(String symbol, int limit) {
        List<Double> closes = new ArrayList<>();
        String url = BASE_URL + "?symbol=" + symbol.toUpperCase() + "&interval=8h&limit=" + limit;

        Request request = new Request.Builder()
                .url(url)
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) throw new IOException("Unexpected code " + response);

            String jsonData = response.body().string();
            JSONArray arr = new JSONArray(jsonData);

            for (int i = 0; i < arr.length(); i++) {
                JSONArray candle = arr.getJSONArray(i);
                double close = candle.getDouble(4); // العنصر الخامس = Close
                closes.add(close);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return closes;
    }
}
