package com.example.labomboneria;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;



public class VideoActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video);

        Button btn = findViewById(R.id.btnAbrirYoutube);
        btn.setOnClickListener(v -> {
            String url = "escribe aquí"; // Ej: https://www.youtube.com/watch?v=XXXX
            Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(i);
        });

        NavigationUtil.attachBackToMenu(this);
    }
}
