package com.maxall.algeon.Tienda;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.maxall.algeon.R;

public class P16 extends AppCompatActivity {

    private EditText etUser, etPass;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.p16);

        // Ajuste de los márgenes del sistema
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Referencias a los elementos del layout
        etUser = findViewById(R.id.alco1);
        etPass = findViewById(R.id.alco2);
        btnLogin = findViewById(R.id.alco3);

        // Evento de clic en el botón
        btnLogin.setOnClickListener(v -> {
            String correo = etUser.getText().toString().trim();
            String password = etPass.getText().toString().trim();

            // Validación simple
            if (correo.isEmpty() || password.isEmpty()) {
                Toast.makeText(P16.this, "Por favor, complete todos los campos", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(P16.this, "No tiene una cuenta registrada en Mi Seña", Toast.LENGTH_LONG).show();
            }
        });
    }
}

