package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    EditText campoUsuario, campoSenha;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        campoUsuario = findViewById(R.id.Name_usuario);
        campoSenha   = findViewById(R.id.Senha_usuario);

        Button botaoentrar = findViewById(R.id.Button_entrar);
        Button botaosair = findViewById(R.id.Button_sair);

        botaoentrar.setOnClickListener(this);
        botaosair.setOnClickListener(this);
    }

    public void onClick(View v) {

        String usuarioDigitado = campoUsuario.getText().toString();
        String senhaDigitada   = campoSenha.getText().toString();

        SharedPreferences prefs = getSharedPreferences("dados", MODE_PRIVATE);
        String usuarioSalvo = prefs.getString("usuario", " ");
        String senhaSalva   = prefs.getString("senha",   " ");

        if (usuarioDigitado.equals(usuarioSalvo) && senhaDigitada.equals(senhaSalva)) {
            Intent intent = new Intent(this, Login.class);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Usuário ou senha incorretos!", Toast.LENGTH_SHORT).show();
        }
        if (v.getId() == R.id.Button_sair) {
            finish();
        }
    }
}
