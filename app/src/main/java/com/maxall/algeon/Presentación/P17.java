package com.maxall.algeon.Presentación;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.maxall.algeon.P1;
import com.maxall.algeon.P2;
import com.maxall.algeon.R;

import de.hdodenhof.circleimageview.CircleImageView;

public class P17 extends AppCompatActivity {

    private TextView avanzar, titulo, subtitulo;
    private ImageView imagenCentral;
    private CircleImageView c1, c2, c3, c4;

    private int step = 1; // Inicia mostrando la primera imagen

    // Datos
    private int[] imagenes = {
            R.drawable.imnvn8,
            R.drawable.imnvn10,
            R.drawable.imnvn9,
            R.drawable.imnvn34
    };

    private String[] titulos = {
            "Amigos de estudio",
            "Hora del festin",
            "Moda divertida",
            "Mente agil"
    };

    private String[] subtitulos = {
            "Aprende y resuelve tareas mientras tu mascota te ayuda y crecen juntos.",
            "Prepara su comida favorita y disfruta viendo como devora cada bocado, lista para la proxima leccion.",
            "Elige atuendos originales y convierte a tu mascota en la estrella del dia, porque aprenderemos con elegancia.",
            "Enfrentate a acertijos y desafios mientras tu mascota participa y te anima."
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.p17);

        avanzar = findViewById(R.id.alco6);
        titulo = findViewById(R.id.alco8);
        subtitulo = findViewById(R.id.alco9);
        imagenCentral = findViewById(R.id.alco7);

        c1 = findViewById(R.id.alco2);
        c2 = findViewById(R.id.alco3);
        c3 = findViewById(R.id.alco4);
        c4 = findViewById(R.id.alco5);

        // Mostrar la primera imagen al inicio
        actualizarVista();

        avanzar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (step < 4) {
                    step++;
                    actualizarVista();
                } else {
                    // Si ya mostró las 4, ir a P1
                    Intent intent = new Intent(P17.this, P2.class);
                    startActivity(intent);
                    finish(); // Evita volver atrás a esta pantalla
                }
            }
        });
    }

    private void actualizarVista() {
        // Actualizar los indicadores
        c1.setImageResource(step >= 1 ? R.color.col0p5c1 : R.color.col0p5c4);
        c2.setImageResource(step >= 2 ? R.color.col0p5c1 : R.color.col0p5c4);
        c3.setImageResource(step >= 3 ? R.color.col0p5c1 : R.color.col0p5c4);
        c4.setImageResource(step >= 4 ? R.color.col0p5c1 : R.color.col0p5c4);

        // Mostrar imagen y texto correspondientes
        int index = step - 1;
        imagenCentral.setImageResource(imagenes[index]);
        titulo.setText(titulos[index]);
        subtitulo.setText(subtitulos[index]);
    }
}
