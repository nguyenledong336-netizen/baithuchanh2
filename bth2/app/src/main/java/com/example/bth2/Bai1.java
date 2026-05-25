package com.example.bth2;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Bai1 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai1);

        findViewById(R.id.btnChinhSua).setOnClickListener(v ->
                Toast.makeText(this,
                        "Bạn nhấn Chỉnh sửa",
                        Toast.LENGTH_SHORT).show());

        findViewById(R.id.btnLienHe).setOnClickListener(v ->
                Toast.makeText(this,
                        "Bạn nhấn Liên hệ",
                        Toast.LENGTH_SHORT).show());
    }
}