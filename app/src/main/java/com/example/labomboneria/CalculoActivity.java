package com.example.labomboneria;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.NumberFormat;
import java.util.Locale;

public class CalculoActivity extends AppCompatActivity {

    private EditText etCantidad, etPrecioUnitario, etDescuento;
    private TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculo);

        etCantidad = findViewById(R.id.etCantidad);
        etPrecioUnitario = findViewById(R.id.etPrecioUnitario);
        etDescuento = findViewById(R.id.etDescuento);
        tvResultado = findViewById(R.id.tvResultado);
        Button btnCalcular = findViewById(R.id.btnCalcular);

        btnCalcular.setOnClickListener(v -> calcular());

        NavigationUtil.attachBackToMenu(this);
    }

    private void calcular() {
        String sCant = etCantidad.getText().toString();
        String sPrecio = etPrecioUnitario.getText().toString();
        String sDesc = etDescuento.getText().toString();

        if (TextUtils.isEmpty(sCant) || TextUtils.isEmpty(sPrecio)) {
            tvResultado.setText("Total: completa cantidad y precio");
            return;
        }

        int cantidad = Integer.parseInt(sCant);
        double precio = Double.parseDouble(sPrecio);
        double descuento = TextUtils.isEmpty(sDesc) ? 0.0 : Double.parseDouble(sDesc);

        double subtotal = cantidad * precio;
        double total = subtotal * (1 - (descuento / 100.0));

        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("es", "CO"));
        tvResultado.setText("Total: " + nf.format(total));
    }
}
