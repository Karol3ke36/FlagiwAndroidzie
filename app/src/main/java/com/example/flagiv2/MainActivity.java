package com.example.flagiv2;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private int licznikklikniec = 0;
    private TextView textViewPytanie;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        textViewPytanie = findViewById(R.id.textview);
    }

    public void test(View view) {
        Toast.makeText(this, "Kliknieto Przycisk", Toast.LENGTH_SHORT).show();
        view.setVisibility(View.INVISIBLE);
        licznikklikniec++;
        if (licznikklikniec == 4){
            textViewPytanie.setText("Brawo Jetes Debeściak!!!");
        }
    }

    public void test1(View view) {
        Toast.makeText(this, "To ten guzik", Toast.LENGTH_SHORT).show();
    }
}