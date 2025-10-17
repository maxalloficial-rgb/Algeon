package com.maxall.algeon;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ProgressBar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.maxall.algeon.Presentación.P17;

public class P1 extends AppCompatActivity {
    private ProgressBar progressBar;
    private SharedPreferences sharedPreferences;
    private static final String PREFS_NAME = "AlgeonPrefs";
    private static final String KEY_LOGGED_IN = "loggedIn";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.p1);

        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        progressBar = findViewById(R.id.alco7);

        // Verificar si el usuario ya está logueado
        boolean isLoggedIn = sharedPreferences.getBoolean(KEY_LOGGED_IN, false);
        if (!isLoggedIn) {
            // Si no está logueado, mandar a P17
            Intent intent = new Intent(P1.this, P17.class);
            startActivity(intent);
            finish(); // Evitar que vuelva a P1 con el botón atrás
        } else {
            // Si ya está logueado, iniciar la barra de progreso normal
            startProgressBar(progressBar);
        }
    }

    private void startProgressBar(ProgressBar progressBar) {
        final int totalTime = 2000; // 2000 ms (2 segundos)
        final int steps = 100;      // de 0 a 100
        final int delay = totalTime / steps; // 20 ms por paso

        new Thread(() -> {
            for (int i = 0; i <= steps; i++) {
                int progress = i;
                runOnUiThread(() -> progressBar.setProgress(progress));
                try {
                    Thread.sleep(delay);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            // Cuando termine la barra de progreso, cambiar a P2.java
            runOnUiThread(() -> {
                Intent intent = new Intent(P1.this, P2.class);
                startActivity(intent);
                finish();
            });
        }).start();
    }
}
