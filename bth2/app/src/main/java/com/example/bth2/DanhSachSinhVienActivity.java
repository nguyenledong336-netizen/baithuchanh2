package com.example.bth2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class DanhSachSinhVienActivity extends AppCompatActivity {

    Button btnThem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_danh_sach_sinh_vien);

        btnThem = findViewById(R.id.btnThem);

        btnThem.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DanhSachSinhVienActivity.this,
                    ThemSinhVienActivity.class
            );

            startActivity(intent);

        });
    }
}