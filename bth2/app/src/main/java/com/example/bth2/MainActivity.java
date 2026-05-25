package com.example.bth2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnBai1, btnBai2, btnBai3, btnBai4, btnBai5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnBai1 = findViewById(R.id.btnBai1);
        btnBai2 = findViewById(R.id.btnBai2);
        btnBai3 = findViewById(R.id.btnBai3);
        btnBai4 = findViewById(R.id.btnBai4);
        btnBai5 = findViewById(R.id.btnBai5);

        btnBai1.setOnClickListener(v ->
                startActivity(new Intent(this, Bai1.class)));

        btnBai2.setOnClickListener(v ->
                startActivity(new Intent(this, Bai2.class)));

        btnBai3.setOnClickListener(v ->
                startActivity(new Intent(this, Bai3.class)));

        btnBai4.setOnClickListener(v ->
                startActivity(new Intent(this, Bai4.class)));

        btnBai5.setOnClickListener(v ->
                startActivity(new Intent(this, Bai5.class)));
    }
}