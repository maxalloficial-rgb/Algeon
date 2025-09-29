package com.maxall.algeon.Actividades;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.maxall.algeon.R;

import java.util.Random;

public class P8 extends AppCompatActivity {
    EditText btn1;          // Donde se agrega la palabra
    TextView btn2;          // Donde se envía la palabra

    TextView btn3, btn4, btn5, btn6, btn7, btn8, btn9, btn10, btn11, btn12, btn13, btn14, btn15, btn16, btn17, btn18; //Todas las casillas de palabras

    TextView[] textViews;   // Array para elegir al azar
    Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.p8);

        // Inicializar widgets
        btn1 = findViewById(R.id.alco20);     // EditText
        btn2 = findViewById(R.id.alco21);   // TextView "Enviar"

        // Inicializar todos los TextViews donde se pondrán las palabras
        btn3 = findViewById(R.id.alco3);
        btn4 = findViewById(R.id.alco4);
        btn5 = findViewById(R.id.alco5);
        btn6 = findViewById(R.id.alco6);
        btn7 = findViewById(R.id.alco7);
        btn8 = findViewById(R.id.alco8);
        btn9 = findViewById(R.id.alco9);
        btn10 = findViewById(R.id.alco10);
        btn11 = findViewById(R.id.alco11);
        btn12 = findViewById(R.id.alco12);
        btn13 = findViewById(R.id.alco13);
        btn14 = findViewById(R.id.alco14);
        btn15 = findViewById(R.id.alco15);
        btn16 = findViewById(R.id.alco16);
        btn17 = findViewById(R.id.alco17);
        btn18 = findViewById(R.id.alco18);

        // Guardar todos los TextViews donde se pondrán las palabras en un array
        textViews = new TextView[]{
                btn3, btn4, btn5, btn6, btn7, btn8, btn9, btn10, btn11, btn12, btn13, btn14, btn15, btn16, btn17, btn18
        };

        // Listener para "Enviar"
        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String palabra = btn1.getText().toString().trim();
                if (!palabra.isEmpty()) {
                    // Elegir un TextView al azar
                    int index = random.nextInt(textViews.length);
                    textViews[index].setText(palabra);

                    // Limpiar EditText
                    btn1.setText("");
                }
            }
        });
    }
}
