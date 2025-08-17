package com.example.creptoanalysis;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.example.creptoanalysis.adapter.ViewPagerAdapter;
import com.example.creptoanalysis.fragments.ChartFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private BottomNavigationView bottomNav;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        viewPager = findViewById(R.id.view_pager);
        bottomNav = findViewById(R.id.bottom_navigation);

        // ربط الـ Adapter
        ViewPagerAdapter adapter = new ViewPagerAdapter(this);
        viewPager.setAdapter(adapter);





        // لما تضغط على bottom nav يغير الصفحة
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                viewPager.setCurrentItem(0, true);
            } else if (id == R.id.nav_fav) {
                viewPager.setCurrentItem(1, true);
            } else if (id == R.id.nav_search) {
                viewPager.setCurrentItem(2, true);
            } else if (id == R.id.nav_alert) {
                viewPager.setCurrentItem(3, true);
            } else if (id == R.id.nav_settings) {
                viewPager.setCurrentItem(4, true);
            }
            return true;
        });

        // لما تسحب بين الصفحات يغير الاختيار في bottom nav
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                switch (position) {
                    case 0: bottomNav.setSelectedItemId(R.id.nav_home); break;
                    case 1: bottomNav.setSelectedItemId(R.id.nav_fav); break;
                    case 2: bottomNav.setSelectedItemId(R.id.nav_search); break;
                    case 3: bottomNav.setSelectedItemId(R.id.nav_alert); break;
                    case 4: bottomNav.setSelectedItemId(R.id.nav_settings); break;
                }
            }
        });
    }



    public ViewPager2 getViewPager() {
        return viewPager;
    }


    public void openChartFragment(String coinId) {
        // خليه ينقل للصفحة رقم 1 (اللي هي ChartFragment في ViewPager2)
        viewPager.setCurrentItem(1, true);

        // ابعت coinId للـ Fragment
        ChartFragment chartFragment = (ChartFragment) getSupportFragmentManager()
                .findFragmentByTag("f1"); // f0 = الصفحة الأولى, f1 = الثانية, الخ

        if (chartFragment != null) {
            chartFragment.loadChart(coinId);
        }
    }

}
