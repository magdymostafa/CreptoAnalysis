package com.example.creptoanalysis.adapter;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.example.creptoanalysis.MainActivity;
import com.example.creptoanalysis.R;
import com.example.creptoanalysis.model.Coin;
import java.text.DecimalFormat;
import java.util.List;

public class CoinAdapter extends RecyclerView.Adapter<CoinAdapter.VH> {

    private Context ctx;
    private List<Coin> list;
    private DecimalFormat priceFmt = new DecimalFormat("#,##0.000000");

    public CoinAdapter(Context ctx, List<Coin> list) {
        this.ctx = ctx;
        this.list = list;
    }

    public void updateData(List<Coin> newList) {
        this.list = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(ctx).inflate(R.layout.item_coin, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Coin c = list.get(position);
        String symbol = c.getSymbol();
        holder.tvCoinName.setText(symbol);
        // show base asset as symbol without USDT if present
        String base = symbol;
        if (symbol != null && symbol.endsWith("USDT") && symbol.length() > 4) {
            base = symbol.substring(0, symbol.length() - 4);
        }
        holder.tvCoinSymbol.setText(base);

        String priceStr = c.getLastPrice();
        double price = 0;
        try { price = Double.parseDouble(priceStr); } catch (Exception ignored) {}
        holder.tvCoinPrice.setText("$ "+priceFmt.format(price));

        String changeStr = c.getPriceChangePercent();
        holder.tvCoinChange.setText((TextUtils.isEmpty(changeStr) ? "0" : changeStr) + "%");
        try {
            double change = Double.parseDouble(changeStr);
            if (change >= 0) holder.tvCoinChange.setTextColor(Color.parseColor("#2ebd85"));
            else holder.tvCoinChange.setTextColor(Color.parseColor("#ef5350"));
        } catch (Exception e) {
            holder.tvCoinChange.setTextColor(Color.GRAY);
        }

        // click -> open chart (MainActivity must implement openChartFragment(symbol))
        holder.itemView.setOnClickListener(v -> {
            if (ctx instanceof MainActivity) {
                ((MainActivity) ctx).openChartFragment(symbol);
            } else if (ctx instanceof FragmentActivity) {
                // fallback
            }
        });
    }

    @Override
    public int getItemCount() {
        return list == null ? 0 : list.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvCoinName, tvCoinSymbol, tvCoinPrice, tvCoinChange;
        VH(@NonNull View itemView) {
            super(itemView);
            tvCoinName = itemView.findViewById(R.id.tvCoinName);
            tvCoinSymbol = itemView.findViewById(R.id.tvCoinSymbol);
            tvCoinPrice = itemView.findViewById(R.id.tvCoinPrice);
            tvCoinChange = itemView.findViewById(R.id.tvCoinChange);
        }
    }
}
