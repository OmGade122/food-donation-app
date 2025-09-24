package com.example.fooddonation;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnDonate, btnAvailableFood, btnNGO, btnNeedFood;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize buttons
        btnDonate = findViewById(R.id.btnDonate);
        btnAvailableFood = findViewById(R.id.btnAvailableFood);
        btnNGO = findViewById(R.id.btnNGO);
        btnNeedFood = findViewById(R.id.btnNeedFood);

        // Navigate to Donate Activity
        btnDonate.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DonateActivity.class);
            startActivity(intent);
        });

        // Navigate to Available Food Activity
        btnAvailableFood.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AvailableFoodActivity.class);
            startActivity(intent);
        });

        // Navigate to NGO Activity
        btnNGO.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, NGOActivity.class);
            startActivity(intent);
        });

        // Navigate to Need Food Activity
        btnNeedFood.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, NeedFoodActivity.class);
            startActivity(intent);
        });
    }
}
