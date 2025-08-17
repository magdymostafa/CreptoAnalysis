package com.example.creptoanalysis.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.creptoanalysis.R;
import com.example.creptoanalysis.model.CoinAnalysis;
import android.graphics.Color;
import java.util.List;

public class CoinAnalysisAdapter extends RecyclerView.Adapter<CoinAnalysisAdapter.ViewHolder> {

    private final List<CoinAnalysis> coinList;

    public CoinAnalysisAdapter(List<CoinAnalysis> coinList) {
        this.coinList = coinList;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_coin_analysis, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        CoinAnalysis coin = coinList.get(position);
        holder.tvSymbol.setText(coin.getSymbol());
        holder.tvPrice.setText(String.format("%.4f", coin.getPrice()));
        holder.tvScore.setText(String.valueOf(coin.getScore()));
        holder.tvSignal.setText(coin.getSignal().name());

        // اللون حسب التحليل
        switch (coin.getSignal()) {
            case BUY: case BUY_STRONG:
                holder.tvSignal.setTextColor(Color.GREEN); break;
            case SELL: case SELL_STRONG:
                holder.tvSignal.setTextColor(Color.RED); break;
            default:
                holder.tvSignal.setTextColor(Color.BLACK);
        }
    }

    @Override
    public int getItemCount() { return coinList.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvSymbol, tvPrice, tvScore, tvSignal;
        ViewHolder(View itemView) {
            super(itemView);
            tvSymbol = itemView.findViewById(R.id.tvSymbol);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            tvScore = itemView.findViewById(R.id.tvScore);
            tvSignal = itemView.findViewById(R.id.tvSignal);
        }
    }
}
