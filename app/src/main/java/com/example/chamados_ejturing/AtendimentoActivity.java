package com.example.chamados_ejturing;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.ArrayList;

public class AtendimentoActivity extends AppCompatActivity {

    private TextView tvTitulo, tvDescricao, tvVazio;
    private EditText etSolucao;
    private RadioGroup rgStatus;
    private RadioButton rbAberto, rbEmAtendimento, rbFinalizado;
    private MaterialButton btnRegistrar;
    private android.widget.ImageButton btnVoltar, btnExcluir;
    private android.view.View scrollAtendimento;
    private BancoDados bancoDados;
    private int chamadoId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_atendimento);

        bancoDados = new BancoDados(this);

        // Referenciando componentes
        tvTitulo = findViewById(R.id.tv_detalhes_titulo);
        tvDescricao = findViewById(R.id.tv_detalhes_descricao);
        tvVazio = findViewById(R.id.tv_vazio_atendimento);
        etSolucao = findViewById(R.id.et_solucao);
        rgStatus = findViewById(R.id.rg_status_atendimento);
        rbAberto = findViewById(R.id.rb_aberto);
        rbEmAtendimento = findViewById(R.id.rb_em_atendimento);
        rbFinalizado = findViewById(R.id.rb_finalizado);
        btnRegistrar = findViewById(R.id.btn_registrar);
        btnVoltar = findViewById(R.id.btn_voltar_atendimento);
        btnExcluir = findViewById(R.id.btn_excluir_chamado);
        scrollAtendimento = findViewById(R.id.scroll_atendimento);

        btnVoltar.setOnClickListener(v -> finish());

        chamadoId = getIntent().getIntExtra("CHAMADO_ID", -1);

        if (chamadoId != -1) {
            exibirConteudo(true);
            carregarDadosChamado();
        } else {
            exibirConteudo(false);
        }

        btnRegistrar.setOnClickListener(v -> registrarAtendimento());
        
        btnExcluir.setOnClickListener(v -> confirmarExclusao());
    }

    private void exibirConteudo(boolean exibir) {
        tvVazio.setVisibility(exibir ? android.view.View.GONE : android.view.View.VISIBLE);
        scrollAtendimento.setVisibility(exibir ? android.view.View.VISIBLE : android.view.View.GONE);
        btnRegistrar.setVisibility(exibir ? android.view.View.VISIBLE : android.view.View.GONE);
        btnExcluir.setVisibility(exibir ? android.view.View.VISIBLE : android.view.View.GONE);
    }

    private void carregarDadosChamado() {
        ArrayList<Chamado> todos = bancoDados.getTodosChamados();
        for (Chamado c : todos) {
            if (c.getId() == chamadoId) {
                tvTitulo.setText(c.getTitulo());
                tvDescricao.setText(c.getDescricao());
                etSolucao.setText(c.getSolucao());
                
                String status = c.getStatus();
                if ("Aberto".equals(status)) {
                    rbAberto.setChecked(true);
                } else if ("Em Atendimento".equals(status)) {
                    rbEmAtendimento.setChecked(true);
                } else if ("Finalizado".equals(status) || "Concluído".equals(status)) {
                    rbFinalizado.setChecked(true);
                }
                break;
            }
        }
    }

    private void registrarAtendimento() {
        String solucao = etSolucao.getText().toString().trim();
        String novoStatus = "Aberto";

        if (rbAberto.isChecked()) {
            novoStatus = "Aberto";
        } else if (rbEmAtendimento.isChecked()) {
            novoStatus = "Em Atendimento";
        } else if (rbFinalizado.isChecked()) {
            novoStatus = "Finalizado";
        }

        if (solucao.isEmpty() && !novoStatus.equals("Aberto")) {
            Toast.makeText(this, "Por favor, descreva as ações tomadas na solução.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            bancoDados.registrarAtendimento(chamadoId, novoStatus, solucao);
            
            new MaterialAlertDialogBuilder(this)
                .setTitle("Atualizado!")
                .setMessage("O chamado foi atualizado para o status: " + novoStatus)
                .setPositiveButton("OK", (dialog, which) -> finish())
                .setCancelable(false)
                .show();
                
        } catch (Exception e) {
            Toast.makeText(this, "Erro ao registrar atendimento: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    private void confirmarExclusao() {
        new MaterialAlertDialogBuilder(this)
            .setTitle("Excluir Chamado?")
            .setMessage("Tem certeza que deseja apagar permanentemente este chamado? Esta ação não pode ser desfeita.")
            .setNegativeButton("Cancelar", null)
            .setPositiveButton("Sim, Excluir", (dialog, which) -> {
                try {
                    bancoDados.excluirChamado(chamadoId);
                    Toast.makeText(this, "Chamado removido com sucesso", Toast.LENGTH_SHORT).show();
                    finish();
                } catch (Exception e) {
                    Toast.makeText(this, "Erro ao excluir: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            })
            .show();
    }
}