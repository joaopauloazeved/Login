package com.example.myapplication;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Configuracao extends AppCompatActivity implements View.OnClickListener {

    EditText campoNovoUsuario, campaNovaSenha1, campaNovaSenha2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_configuracao);

        campoNovoUsuario = findViewById(R.id.editText_novo_usuario);
        campaNovaSenha1  = findViewById(R.id.editText_nova_senha1);
        campaNovaSenha2  = findViewById(R.id.editText_nova_senha2);

        Button botaoSalvar   = findViewById(R.id.Button_salvar);
        Button botaoCancelar = findViewById(R.id.Button_cancelar);

        botaoSalvar.setOnClickListener(this);
        botaoCancelar.setOnClickListener(this);

    }

    @Override
    public void onClick(View v) {

        if (v.getId() == R.id.Button_salvar) {

            String novoUsuario = campoNovoUsuario.getText().toString();
            String novaSenha1  = campaNovaSenha1.getText().toString();
            String novaSenha2  = campaNovaSenha2.getText().toString();

            if (novoUsuario.isEmpty()) {
                Toast.makeText(this, "O usuário não pode ser vazio!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (novaSenha1.length() < 8) {
                Toast.makeText(this, "A senha deve ter no mínimo 8 caracteres!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!novaSenha1.equals(novaSenha2)) {
                Toast.makeText(this, "As senhas não coincidem!", Toast.LENGTH_SHORT).show();
                return;
            }

            SharedPreferences prefs = getSharedPreferences("dados", MODE_PRIVATE);
            SharedPreferences.Editor editor = prefs.edit();
            editor.putString("usuario", novoUsuario);
            editor.putString("senha", novaSenha1);
            editor.apply();

            Toast.makeText(this, "Salvo com sucesso!", Toast.LENGTH_SHORT).show();
            finish();
        }

        if (v.getId() == R.id.Button_cancelar) {
            finish();
        }
    }

}