package com.maxall.algeon;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.ProgressBar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class P1 extends AppCompatActivity {
    private ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.p1);

        progressBar = findViewById(R.id.progressBar);

        startProgressBar(progressBar); // Llamada a la función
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

            // Cuando termine la barra de progreso, cambiar a P4.java
            runOnUiThread(() -> {
                Intent intent = new Intent(P1.this, P4.class);
                startActivity(intent);
            });
        }).start();
    }

}