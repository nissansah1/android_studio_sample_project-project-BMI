package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        TextView Result;
        EditText EdtWeight, EdtHeightFt, EdtHeightIn;
        Button BtnCalc;
        LinearLayout Main;

        EdtWeight = findViewById(R.id.edtweight);
        EdtHeightFt = findViewById(R.id.edtheightft);
        EdtHeightIn = findViewById(R.id.edtheightIn);
        BtnCalc = findViewById(R.id.btncalc);
        Result = findViewById(R.id.result);
Main = findViewById(R.id.main);


        BtnCalc.setOnClickListener(v -> {
            int wt = Integer.parseInt(EdtWeight.getText().toString());
            int ft = Integer.parseInt(EdtHeightFt.getText().toString());
            int in = Integer.parseInt(EdtHeightIn.getText().toString());

            int totIn = ft * 12 + in;
            double totCm = totIn * 2.53;
            double totM = totCm / 100;
            double bmi = wt / (totM * totM);

            if (bmi > 25) {
                Result.setText("You're OverWeight");
                Main.setBackgroundColor(getResources().getColor(R.color.red));
            } else if (bmi < 18) {
                Result.setText("You're UnderWeight");
                Main.setBackgroundColor(getResources().getColor(R.color.yellow));

            } else {
                Result.setText("You're Healthy");
                Main.setBackgroundColor(getResources().getColor(R.color.green));
            }


        });
    }

}
