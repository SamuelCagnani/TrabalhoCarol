package com.example.chamados_ejturing;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AtendimentosListaActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ChamadoAdapter adapter;
    private BancoDados bancoDados;
    private TextView tvContador;
    private View layoutVazio;
    private SearchView searchView;
    private android.widget.ImageButton btnVoltar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_atendimentos_lista);

        bancoDados = new BancoDados(this);

        recyclerView = findViewById(R.id.rv_atendimentos_abertos);
        tvContador = findViewById(R.id.tv_contador_abertos);
        layoutVazio = findViewById(R.id.layout_vazio_atendimentos);
        searchView = findViewById(R.id.search_view_atendimentos);
        btnVoltar = findViewById(R.id.btn_voltar_atendimentos);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        btnVoltar.setOnClickListener(v -> finish());

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                filtrarAtendimentos(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filtrarAtendimentos(newText);
                return true;
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        carregarAtendimentos();
    }

    private void carregarAtendimentos() {
        ArrayList<Chamado> lista = bancoDados.getChamadosFiltrados("Aberto", null);
        int totalAbertos = bancoDados.getContagemPorStatus("Aberto");
        
        tvContador.setText(totalAbertos + (totalAbertos == 1 ? " chamado em aberto" : " chamados em aberto"));
        
        exibirLista(lista);
    }

    private void filtrarAtendimentos(String termo) {
        ArrayList<Chamado> lista;
        if (termo == null || termo.isEmpty()) {
            lista = bancoDados.getChamadosFiltrados("Aberto", null);
        } else {
            lista = bancoDados.pesquisarChamados(termo, "Aberto");
        }
        exibirLista(lista);
    }

    private void exibirLista(ArrayList<Chamado> lista) {
        if (lista.isEmpty()) {
            layoutVazio.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            layoutVazio.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
            adapter = new ChamadoAdapter(lista);
            recyclerView.setAdapter(adapter);
        }
    }
}