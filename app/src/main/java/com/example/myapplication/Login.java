package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Login extends AppCompatActivity implements View.OnClickListener{

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        Button botaoConfig = findViewById(R.id.Button_config);
        Button botaoExit   = findViewById(R.id.Button_exit);

        botaoConfig.setOnClickListener(this);
        botaoExit.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {

        if (v.getId() == R.id.Button_config) {
            Intent intent = new Intent(this, Configuracao.class);
            startActivity(intent);
        }

        if (v.getId() == R.id.Button_exit) {
            finish();
        }
    }
}

