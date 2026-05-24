package com.example.lr19;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnUpr1).setOnClickListener(v -> startActivity(new Intent(this, Upr1Activity.class)));
        findViewById(R.id.btnUpr2).setOnClickListener(v -> startActivity(new Intent(this, Upr2Activity.class)));
        findViewById(R.id.btnUpr3).setOnClickListener(v -> startActivity(new Intent(this, Upr3Activity.class)));
    }
}