package com.example.labomboneria;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        Button btnTema = findViewById(R.id.btnTemaPrincipal);
        Button btnMision = findViewById(R.id.btnMisionVision);
        Button btnQS = findViewById(R.id.btnQuienesSomos);
        Button btnGal = findViewById(R.id.btnGaleria);
        Button btnVid = findViewById(R.id.btnVideo);
        Button btnCon = findViewById(R.id.btnContactanos);
        Button btnRed = findViewById(R.id.btnRedes);
        Button btnCalc = findViewById(R.id.btnCalculo);
        Button btnSalir = findViewById(R.id.btnSalir);

        btnTema.setOnClickListener(v -> startActivity(new Intent(this, TemaPrincipalActivity.class)));
        btnMision.setOnClickListener(v -> startActivity(new Intent(this, MisionVisionActivity.class)));
        btnQS.setOnClickListener(v -> startActivity(new Intent(this, QuienesSomosActivity.class)));
        btnVid.setOnClickListener(v -> startActivity(new Intent(this, VideoActivity.class)));
        btnCon.setOnClickListener(v -> startActivity(new Intent(this, ContactanosActivity.class)));
        btnRed.setOnClickListener(v -> startActivity(new Intent(this, RedesSocialesActivity.class)));
        btnCalc.setOnClickListener(v -> startActivity(new Intent(this, CalculoActivity.class)));
        btnSalir.setOnClickListener(v -> {
            Intent i = new Intent(this, LoginActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(i);
            finish();
        });
    }
}
