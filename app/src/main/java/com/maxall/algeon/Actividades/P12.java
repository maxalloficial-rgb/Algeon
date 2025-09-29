package com.maxall.algeon.Actividades;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout.LayoutParams;

import com.maxall.algeon.R;

public class P12 extends AppCompatActivity {
    TextView preguntaTV, opcionATV, opcionBTV, opcionCTV, respuestaATV, respuestaBTV, respuestaCTV;
    CardView opcionACV, opcionBCV, opcionCCV;
    ImageView letraAImg, letraBImg, letraCImg;

    int Correcta = 0;
    int Incorrecta = 0;
    int preguntaActual = 0;

    // Preguntas, opciones y respuesta correcta
    String[] preguntas = {
            "¿Cuántos lados tiene un triángulo?",
            "¿Cuántos lados tiene un cuadrado?",
            "¿Qué figura tiene todos los lados iguales y cuatro ángulos rectos?",
            "¿Qué figura tiene 3 lados y 3 ángulos?",
            "¿Cómo se llama un círculo aplastado verticalmente?",
            "¿Qué figura tiene 6 lados?",
            "¿Qué figura tiene todos los lados iguales pero no ángulos rectos?",
            "¿Cuántos lados tiene un pentágono?",
            "¿Qué figura tiene 8 lados?",
            "¿Qué figura tiene lados paralelos opuestos y 4 lados?"
    };

    String[][] opciones = {
            {"3", "4", "5"},
            {"3", "4", "6"},
            {"Cuadrado", "Rectángulo", "Triángulo"},
            {"Triángulo", "Cuadrado", "Pentágono"},
            {"Elipse", "Círculo", "Triángulo"},
            {"Hexágono", "Octágono", "Pentágono"},
            {"Rombo", "Cuadrado", "Triángulo"},
            {"5", "6", "7"},
            {"Octágono", "Hexágono", "Círculo"},
            {"Rectángulo", "Triángulo", "Círculo"}
    };

    String[] respuestasCorrectas = {"A","B","A","A","A","A","A","A","A","A"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.p12);

        // Asignar vistas
        preguntaTV = findViewById(R.id.alco6);

        opcionACV = findViewById(R.id.alco8);
        opcionBCV = findViewById(R.id.alco12);
        opcionCCV = findViewById(R.id.alco16);

        opcionATV = findViewById(R.id.alco11);
        opcionBTV = findViewById(R.id.alco15);
        opcionCTV = findViewById(R.id.alco19);

        respuestaATV = findViewById(R.id.alco10);
        respuestaBTV = findViewById(R.id.alco14);
        respuestaCTV = findViewById(R.id.alco18);

        letraAImg = findViewById(R.id.alco9);
        letraBImg = findViewById(R.id.alco13);
        letraCImg = findViewById(R.id.alco17);

        mostrarPregunta();

        // Clicks en opciones
        opcionACV.setOnClickListener(view -> seleccionar("A", opcionATV, opcionBTV, letraAImg));
        opcionBCV.setOnClickListener(view -> seleccionar("B", opcionBTV, opcionATV, letraBImg));
        opcionCCV.setOnClickListener(view -> seleccionar("C", opcionCTV, opcionATV, letraCImg));
    }

    private void mostrarPregunta() {
        if (preguntaActual >= preguntas.length) {
            preguntaTV.setText("¡Has terminado el test!");
            opcionACV.setVisibility(View.GONE);
            opcionBCV.setVisibility(View.GONE);
            opcionCCV.setVisibility(View.GONE);
            return;
        }

        preguntaTV.setText(preguntas[preguntaActual]);
        respuestaATV.setText(opciones[preguntaActual][0]);
        respuestaBTV.setText(opciones[preguntaActual][1]);
        respuestaCTV.setText(opciones[preguntaActual][2]);

        // Normalizar posición
        normalidad(opcionATV, letraAImg);
        normalidad(opcionBTV, letraBImg);
        normalidad(opcionCTV, letraCImg);
    }

    private void seleccionar(String seleccion, TextView tvSeleccion, TextView tvOtro, ImageView img) {
        if (seleccion.equals(respuestasCorrectas[preguntaActual])) {
            animacionCorrecta(tvSeleccion, tvOtro, img);
        } else {
            animacionIncorrecta(tvSeleccion, tvOtro, img);
        }
    }

    private void animacionCorrecta(TextView BT1, TextView BT2, ImageView BT3) {
        Correcta++;
        LayoutParams layoutParams = (LayoutParams) BT1.getLayoutParams();
        layoutParams.horizontalBias = 1.0f;
        BT1.setLayoutParams(layoutParams);

        MediaPlayer mediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.rs2);
        mediaPlayer.start();

        BT3.setImageResource(R.color.col0p3c4);

        new Handler().postDelayed(() -> {
            preguntaActual++;
            mostrarPregunta();
        }, 3000);
    }

    private void animacionIncorrecta(TextView BT1, TextView BT2, ImageView BT3) {
        Incorrecta++;
        LayoutParams layoutParams = (LayoutParams) BT1.getLayoutParams();
        layoutParams.horizontalBias = 1.0f;
        BT1.setLayoutParams(layoutParams);

        MediaPlayer mediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.rs3);
        mediaPlayer.start();

        BT3.setImageResource(R.color.col0p1c5);

        new Handler().postDelayed(() -> {
            preguntaActual++;
            mostrarPregunta();
        }, 3000);
    }

    private void normalidad(TextView BT1, ImageView BT3) {
        LayoutParams layoutParams = (LayoutParams) BT1.getLayoutParams();
        layoutParams.horizontalBias = 0.0f;
        BT1.setLayoutParams(layoutParams);

        BT3.setImageResource(android.R.color.transparent);
    }
}
