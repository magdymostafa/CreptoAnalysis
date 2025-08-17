package com.example.creptoanalysis.api;

import com.example.creptoanalysis.model.Coin;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {
    @GET("api/v3/ticker/24hr")
    Call<List<Coin>> getAllCoins();
}
