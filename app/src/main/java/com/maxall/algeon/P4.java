package com.maxall.algeon;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class P4 extends AppCompatActivity {
    ImageView btn1, btn2, btn7, btn8, btn9, btn10;
    CardView btn3, btn4, btn5, btn6;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.p4);

        btn1 = findViewById(R.id.alco19);
        btn2 = findViewById(R.id.alco21);
        btn3 = findViewById(R.id.alco23);
        btn4 = findViewById(R.id.alco4);
        btn5 = findViewById(R.id.alco8);
        btn6 = findViewById(R.id.alco12);
        btn7 = findViewById(R.id.alco16);
        btn8 = findViewById(R.id.alco29);
        btn9 = findViewById(R.id.alco30);
        btn10 = findViewById(R.id.alco31);


        // Me envía al creador de salas
        btn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(P4.this, P5.class);
                startActivity(intent);
            }
        });

        // Me envía a la sección de libros
        btn5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(P4.this, P5.class);
                startActivity(intent);
            }
        });

        // Hace visibles las comidas
        btn6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                btn8.setVisibility(View.VISIBLE);
                btn9.setVisibility(View.VISIBLE);
                btn10.setVisibility(View.VISIBLE);
            }
        });

        // Me envía a la sección de la tienda
        btn7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(P4.this, P5.class);
                startActivity(intent);
            }
        });
    }
}