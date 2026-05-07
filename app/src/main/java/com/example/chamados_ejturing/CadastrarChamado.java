package com.example.chamados_ejturing;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class CadastrarChamado extends AppCompatActivity {

    private EditText etTitulo, etDescricao, etLocal;
    private RadioButton rbTi, rbInfra;
    private MaterialButton btnSalvar;
    private android.widget.ImageButton btnVoltar;
    private BancoDados bancoDados;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastrar_chamado);

        bancoDados = new BancoDados(this);
        
        // Inicialização dos componentes
        etTitulo = findViewById(R.id.et_titulo);
        etDescricao = findViewById(R.id.et_descricao);
        etLocal = findViewById(R.id.et_local);
        rbTi = findViewById(R.id.rb_ti);
        rbInfra = findViewById(R.id.rb_infra);
        btnSalvar = findViewById(R.id.btn_salvar);
        btnVoltar = findViewById(R.id.btn_voltar_cadastrar);

        btnVoltar.setOnClickListener(v -> finish());

        btnSalvar.setOnClickListener(v -> salvar());
    }

    private void salvar() {
        String titulo = etTitulo.getText().toString().trim();
        String local = etLocal.getText().toString().trim();
        String descricao = etDescricao.getText().toString().trim();

        String tipo = "";
        if (rbInfra.isChecked()) {
            tipo = "Infraestrutura";
        } else if (rbTi.isChecked()) {
            tipo = "TI";
        }

        // Validação
        if (titulo.isEmpty() || local.isEmpty() || descricao.isEmpty() || tipo.isEmpty()) {
            Toast.makeText(this, "Por favor, preencha todos os campos obrigatórios!", Toast.LENGTH_SHORT).show();
            return;
        }

        String dataAtual = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());

        Chamado novoChamado = new Chamado(titulo, dataAtual, descricao, local, tipo);

        try {
            bancoDados.salvarChamado(novoChamado);
            
            new com.google.android.material.dialog.MaterialAlertDialogBuilder(this)
                .setTitle("Sucesso!")
                .setMessage("Seu chamado foi registrado com sucesso.")
                .setPositiveButton("OK", (dialog, which) -> finish())
                .setCancelable(false)
                .show();

        } catch (Exception e) {
            Toast.makeText(this, "Erro ao salvar chamado: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}