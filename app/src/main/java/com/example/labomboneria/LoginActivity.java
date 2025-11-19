package com.example.labomboneria;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etUser, etPass;
    private TextView tvLoginError;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUser = findViewById(R.id.etUser);
        etPass = findViewById(R.id.etPass);
        tvLoginError = findViewById(R.id.tvLoginError);
        Button btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {
            String user = etUser.getText().toString().trim();
            String pass = etPass.getText().toString();

            // Credenciales de ejemplo (cámbialas)
            String validUser = "123";
            String validPass = "123";

            if (TextUtils.isEmpty(user) || TextUtils.isEmpty(pass)) {
                tvLoginError.setText("Por favor completa usuario y contraseña");
                tvLoginError.setVisibility(TextView.VISIBLE);
            } else if (user.equals(validUser) && pass.equals(validPass)) {
                startActivity(new Intent(LoginActivity.this, MenuActivity.class));
                finish();
            } else {
                tvLoginError.setText("Credenciales inválidas");
                tvLoginError.setVisibility(TextView.VISIBLE);
            }
        });
    }
}
