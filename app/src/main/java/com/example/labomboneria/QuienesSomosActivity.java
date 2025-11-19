package com.example.labomboneria;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;


public class QuienesSomosActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quienes_somos);
        NavigationUtil.attachBackToMenu(this);
    }
}
