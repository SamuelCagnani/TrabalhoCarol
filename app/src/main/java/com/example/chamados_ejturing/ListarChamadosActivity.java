package com.example.chamados_ejturing;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ListarChamadosActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ChamadoAdapter adapter;
    private BancoDados bancoDados;
    private android.view.View layoutVazio;
    private android.widget.ImageButton btnVoltar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listar_chamados);

        recyclerView = findViewById(R.id.rv_chamados);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        layoutVazio = findViewById(R.id.tv_vazio_listar);
        btnVoltar = findViewById(R.id.btn_voltar_listar);

        bancoDados = new BancoDados(this);

        btnVoltar.setOnClickListener(v -> finish());
        
        findViewById(R.id.btn_abrir_filtro).setOnClickListener(v -> {
            startActivity(new Intent(this, FiltrarActivity.class));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        
        String filterStatus = getIntent().getStringExtra("FILTER_STATUS");
        String filterData = getIntent().getStringExtra("FILTER_DATA");
        
        if (filterStatus != null || filterData != null) {
            carregarChamadosFiltrados(filterStatus, filterData);
        } else {
            carregarChamados();
        }
    }

    private void carregarChamados() {
        ArrayList<Chamado> lista = bancoDados.getTodosChamados();
        if (lista.isEmpty()) {
            layoutVazio.setVisibility(android.view.View.VISIBLE);
            recyclerView.setVisibility(android.view.View.GONE);
        } else {
            layoutVazio.setVisibility(android.view.View.GONE);
            recyclerView.setVisibility(android.view.View.VISIBLE);
            adapter = new ChamadoAdapter(lista);
            recyclerView.setAdapter(adapter);
        }
    }

    private void carregarChamadosFiltrados(String status, String data) {
        ArrayList<Chamado> lista = bancoDados.getChamadosFiltrados(status, data);
        if (lista.isEmpty()) {
            layoutVazio.setVisibility(android.view.View.VISIBLE);
            recyclerView.setVisibility(android.view.View.GONE);
        } else {
            layoutVazio.setVisibility(android.view.View.GONE);
            recyclerView.setVisibility(android.view.View.VISIBLE);
            adapter = new ChamadoAdapter(lista);
            recyclerView.setAdapter(adapter);
        }
    }
}