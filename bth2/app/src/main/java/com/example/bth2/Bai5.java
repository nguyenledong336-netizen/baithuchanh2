package com.example.bth2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class Bai5 extends AppCompatActivity {

    Button btnSinhVien;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai5);

        btnSinhVien = findViewById(R.id.btnSinhVien);

        btnSinhVien.setOnClickListener(v -> {

            Intent intent = new Intent(
                    Bai5.this,
                    DanhSachSinhVienActivity.class
            );

            startActivity(intent);

        });
    }
}