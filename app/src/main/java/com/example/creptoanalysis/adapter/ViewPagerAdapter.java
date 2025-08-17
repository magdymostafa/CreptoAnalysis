package com.example.creptoanalysis.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.creptoanalysis.fragments.AlertFragment;
import com.example.creptoanalysis.fragments.ChartFragment;
import com.example.creptoanalysis.fragments.HomeFragment;
import com.example.creptoanalysis.fragments.SettingsFragment;

public class ViewPagerAdapter extends FragmentStateAdapter {

    public ViewPagerAdapter(@NonNull FragmentActivity fa) {
        super(fa);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0: return new HomeFragment();
            case 1: return new ChartFragment();
            case 2: return new com.example.creptoanalysis.fragments.AnalysisFragment();
            case 3: return new AlertFragment();
            case 4: return new SettingsFragment();
            default: return new HomeFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 5; // عدد الفراجمنتات
    }
}
