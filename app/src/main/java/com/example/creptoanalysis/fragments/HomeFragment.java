package com.example.creptoanalysis.fragments;

import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.example.creptoanalysis.R;
import com.example.creptoanalysis.adapter.CoinAdapter;
import com.example.creptoanalysis.api.ApiClient;
import com.example.creptoanalysis.api.ApiService;
import com.example.creptoanalysis.model.Coin;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HomeFragment extends Fragment {

    private RecyclerView recyclerView;
    private SwipeRefreshLayout swipeRefresh;
    private CoinAdapter adapter;
    private Handler handler = new Handler();
    private final int REFRESH_INTERVAL = 30000; // 30s
    private Runnable refreshRunnable;






    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View v = inflater.inflate(R.layout.fragment_home, container, false);
        recyclerView = v.findViewById(R.id.recyclerViewCoins);
        swipeRefresh = v.findViewById(R.id.swipeRefreshLayout);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new com.example.creptoanalysis.adapter.CoinAdapter(getActivity(), new ArrayList<>());
        recyclerView.setAdapter(adapter);

        swipeRefresh.setOnRefreshListener(this::loadCoins);

        // auto refresh runnable
        refreshRunnable = () -> {
            loadCoins();
            handler.postDelayed(refreshRunnable, REFRESH_INTERVAL);
        };
        handler.post(refreshRunnable); // start

        return v;
    }

    private void loadCoins() {
        if (swipeRefresh != null) swipeRefresh.setRefreshing(true);

        ApiService api = ApiClient.getClient().create(ApiService.class);
        Call<List<Coin>> call = api.getAllCoins();

        call.enqueue(new Callback<List<Coin>>() {
            @Override
            public void onResponse(@NonNull Call<List<Coin>> call, @NonNull Response<List<Coin>> response) {
                if (swipeRefresh != null) swipeRefresh.setRefreshing(false);

                if (!response.isSuccessful() || response.body() == null) {
                    Toast.makeText(getContext(), "Failed to load data", Toast.LENGTH_SHORT).show();
                    Log.e("HomeFragment", "response not successful or empty");
                    return;
                }

                // 1) filter USDT pairs
                List<Coin> all = response.body();
                List<Coin> usdt = new ArrayList<>();
                for (Coin c : all) {
                    if (c.getSymbol() != null && c.getSymbol().endsWith("USDT")) {
                        usdt.add(c);
                    }
                }

                // 2) sort by priceChangePercent desc
                Collections.sort(usdt, new Comparator<Coin>() {
                    @Override
                    public int compare(Coin o1, Coin o2) {
                        double p1 = 0, p2 = 0;
                        try { p1 = Double.parseDouble(o1.getPriceChangePercent()); } catch (Exception ignored) {}
                        try { p2 = Double.parseDouble(o2.getPriceChangePercent()); } catch (Exception ignored) {}
                        return Double.compare(p2, p1);
                    }
                });

                // 3) limit top 100
                List<Coin> top = usdt.size() > 100 ? usdt.subList(0, 100) : usdt;

                adapter.updateData(top);
                Log.d("HomeFragment", "Loaded USDT coins: " + top.size());
            }

            @Override
            public void onFailure(@NonNull Call<List<Coin>> call, @NonNull Throwable t) {
                if (swipeRefresh != null) swipeRefresh.setRefreshing(false);
                Toast.makeText(getContext(), "Error: " + t.getMessage(), Toast.LENGTH_LONG).show();
                Log.e("HomeFragment", "onFailure: " + t.getMessage(), t);
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        handler.removeCallbacks(refreshRunnable);
    }
}
