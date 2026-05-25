package com.example.bth2;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

public class Bai4 extends AppCompatActivity {

    Button btnInfo, btnHistory, btnSetting;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai4);

        btnInfo = findViewById(R.id.btnInfo);
        btnHistory = findViewById(R.id.btnHistory);
        btnSetting = findViewById(R.id.btnSetting);

        loadFragment(new InfoFragment());

        btnInfo.setOnClickListener(v ->
                loadFragment(new InfoFragment()));

        btnHistory.setOnClickListener(v ->
                loadFragment(new HistoryFragment()));

        btnSetting.setOnClickListener(v ->
                loadFragment(new SettingFragment()));
    }

    private void loadFragment(Fragment fragment) {

        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.frameLayout, fragment)
                .commit();
    }
}