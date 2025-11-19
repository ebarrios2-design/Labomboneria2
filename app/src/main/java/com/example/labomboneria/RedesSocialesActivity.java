package com.example.labomboneria;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;



public class RedesSocialesActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_redes_sociales);

        Button ig = findViewById(R.id.btnInstagram);
        Button fb = findViewById(R.id.btnFacebook);
        Button tk = findViewById(R.id.btnTikTok);

        ig.setOnClickListener(v -> abrir("escribe aquí")); // https://instagram.com/labomboneria
        fb.setOnClickListener(v -> abrir("escribe aquí")); // https://facebook.com/labomboneria
        tk.setOnClickListener(v -> abrir("escribe aquí")); // https://tiktok.com/@labomboneria

        NavigationUtil.attachBackToMenu(this);
    }

    private void abrir(String url) {
        Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        startActivity(i);
    }
}
