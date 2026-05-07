package com.example.chamados_ejturing;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.card.MaterialCardView;

public class Menu extends AppCompatActivity {

    private MaterialCardView cardNovoChamado, cardListar, cardAtendimento, cardFiltrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        cardNovoChamado = findViewById(R.id.card_novo_chamado);
        cardListar = findViewById(R.id.card_listar);
        cardAtendimento = findViewById(R.id.card_atendimento);
        cardFiltrar = findViewById(R.id.card_filtrar);

        cardNovoChamado.setOnClickListener(v -> {
            startActivity(new Intent(Menu.this, CadastrarChamado.class));
        });

        cardListar.setOnClickListener(v -> {
            startActivity(new Intent(Menu.this, ListarChamadosActivity.class));
        });

        cardAtendimento.setOnClickListener(v -> {
            startActivity(new Intent(Menu.this, AtendimentosListaActivity.class));
        });

        cardFiltrar.setOnClickListener(v -> {
            startActivity(new Intent(Menu.this, FiltrarActivity.class));
        });
    }
}