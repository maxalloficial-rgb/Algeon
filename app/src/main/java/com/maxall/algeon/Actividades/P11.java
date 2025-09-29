package com.maxall.algeon.Actividades;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.maxall.algeon.R;

import pl.droidsonroids.gif.GifImageView;

public class P11 extends AppCompatActivity {

    GifImageView btn1;
    ImageView btn2;
    GifImageView btn3;
    TextView btn4;

    int Estadobtn3 = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.p11);

        // Inicializar vistas
        btn1 = findViewById(R.id.alco1);
        btn2 = findViewById(R.id.alco2);
        btn3 = findViewById(R.id.alco3);
        btn4 = findViewById(R.id.alco4);

        // Inicialmente la btn2 está encendida
        btn1.setVisibility(GifImageView.VISIBLE);
        btn2.setImageResource(R.drawable.rs81); // btn2 encendida

        MediaPlayer Fuego = MediaPlayer.create(getApplicationContext(), R.raw.rs10);
        Fuego.start();

        btn4.setOnClickListener(view -> {
            if (Estadobtn3 == 0) {
                Estadobtn3 = 1;

                // Animación btn3
                btn3.setImageResource(R.drawable.rs85); // cubeta lista
                MediaPlayer agua = MediaPlayer.create(getApplicationContext(), R.raw.rs11);
                agua.start();

                new Handler().postDelayed(() -> {
                    btn3.setImageResource(R.drawable.rs83); // cubeta tirando agua

                    new Handler().postDelayed(() -> {
                        btn3.setImageResource(R.drawable.rs84); // cubeta vacía
                        Estadobtn3 = 0;

                        // Apagar btn1 y btn2
                        btn1.setVisibility(GifImageView.GONE);
                        btn2.setImageResource(R.drawable.rs80); // papa apagada

                    }, 1000);

                }, 1000);
            }
        });
    }
}
