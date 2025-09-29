package com.maxall.algeon;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.maxall.algeon.Actividades.P11;
import com.maxall.algeon.Actividades.P12;
import com.maxall.algeon.Actividades.P8;
import com.maxall.algeon.Actividades.P9;
import com.maxall.algeon.Actividades.p10;

public class P5 extends AppCompatActivity {
    LinearLayout btn3, btn4, btn5, btn6, btn7, btn8, btn9, btn10, btn11, btn12, btn13;
    ImageView btn1, btn14, btn16;
    Switch btn2;
    TextView btn15, btn17, btn18, btn19, btn20;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.p5);

        btn1 = findViewById(R.id.alco3);
        btn2 = findViewById(R.id.alco6);
        btn3 = findViewById(R.id.alco7);
        btn4 = findViewById(R.id.alco10);
        btn5 = findViewById(R.id.alco13);
        btn6 = findViewById(R.id.alco16);
        btn7 = findViewById(R.id.alco19);
        btn8 = findViewById(R.id.alco22);
        btn9 = findViewById(R.id.alco25);
        btn10 = findViewById(R.id.alco28);
        btn11 = findViewById(R.id.alco31);
        btn12 = findViewById(R.id.alco34);
        btn13 = findViewById(R.id.alco37);
        btn14 = findViewById(R.id.alco41);
        btn15 = findViewById(R.id.alco42);
        btn16 = findViewById(R.id.alco41);
        btn17 = findViewById(R.id.alco44);
        btn18 = findViewById(R.id.alco45);
        btn19 = findViewById(R.id.alco46);
        btn20 = findViewById(R.id.alco47);



        // Me envía a la sección de la lluvia de ideas
        btn6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(P5.this, P8.class);
                startActivity(intent);
            }
        });
        // Me envía a la sección de las diapositivas
        btn7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(P5.this, P9.class);
                startActivity(intent);
            }
        });
        // Me envía a la sección de la liga del saber
        btn8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(P5.this, p10.class);
                startActivity(intent);
            }
        });
        // Me envía a la sección de la papa caliente
        btn9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(P5.this, P11.class);
                startActivity(intent);
            }
        });
        // Me envía a la sección del test
        btn11.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(P5.this, P12.class);
                startActivity(intent);
            }
        });
        // Me envía a la sección de las diapositivas
        btn12.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(P5.this, P9.class);
                startActivity(intent);
            }
        });
    }
}