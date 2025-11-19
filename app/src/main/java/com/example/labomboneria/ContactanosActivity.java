package com.example.labomboneria;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;


public class ContactanosActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contactanos);

        Button btnCorreo = findViewById(R.id.btnEnviarCorreo);
        btnCorreo.setOnClickListener(v -> {
            String destinatario = "escribe aquí"; // ejemplo: contacto@labomboneria.com
            Intent emailIntent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:" + destinatario));
            emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Consulta desde la app");
            startActivity(Intent.createChooser(emailIntent, "Enviar correo"));
        });

        NavigationUtil.attachBackToMenu(this);
    }
}
