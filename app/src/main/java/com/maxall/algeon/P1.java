package com.maxall.algeon;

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
    private ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.p1);

        progressBar = findViewById(R.id.progressBar);
        imageView = findViewById(R.id.bi12323);

        startProgressBar();
    }

    private void startProgressBar() {
        final int totalTime = 3000; // 2000 ms (2 segundos)
        final int steps = 100;      // de 0 a 100
        final int delay = totalTime / steps; // 20 ms por paso

        final float startBias = 0.146f;
        final float endBias = 0.855f;

        new Thread(() -> {
            for (int i = 0; i <= steps; i++) {
                int progress = i;
                float bias = startBias + (endBias - startBias) * (progress / 100f);

                runOnUiThread(() -> {
                    // Avanzar ProgressBar
                    progressBar.setProgress(progress);

                    // Mover la ImageView en el ConstraintLayout
                    ConstraintLayout layout = (ConstraintLayout) imageView.getParent();
                    ConstraintSet set = new ConstraintSet();
                    set.clone(layout);
                    set.setHorizontalBias(imageView.getId(), bias);
                    set.applyTo(layout);
                });

                try {
                    Thread.sleep(delay);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }
}