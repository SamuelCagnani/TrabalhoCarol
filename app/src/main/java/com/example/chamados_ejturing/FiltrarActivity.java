package com.example.chamados_ejturing;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

import java.util.Calendar;

public class FiltrarActivity extends AppCompatActivity {

    private Spinner spinnerStatus;
    private EditText etData;
    private MaterialButton btnAplicar, btnLimpar;
    private android.widget.ImageButton btnVoltar;
    private android.widget.TextView tvVazio;
    private android.widget.LinearLayout layoutFiltros;
    private BancoDados bancoDados;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_filtrar);

        spinnerStatus = findViewById(R.id.spinner_status);
        etData = findViewById(R.id.et_data_filtro);
        btnAplicar = findViewById(R.id.btn_aplicar_filtro);
        btnLimpar = findViewById(R.id.btn_limpar_filtro);
        btnVoltar = findViewById(R.id.btn_voltar_filtrar);
        tvVazio = findViewById(R.id.tv_vazio_filtrar);
        layoutFiltros = findViewById(R.id.layout_filtros);

        bancoDados = new BancoDados(this);

        btnVoltar.setOnClickListener(v -> finish());

        if (bancoDados.getTodosChamados().isEmpty()) {
            tvVazio.setVisibility(android.view.View.VISIBLE);
            layoutFiltros.setVisibility(android.view.View.GONE);
        } else {
            tvVazio.setVisibility(android.view.View.GONE);
            layoutFiltros.setVisibility(android.view.View.VISIBLE);
            setupSpinner();
            etData.setOnClickListener(v -> showDatePicker());
        }

        btnAplicar.setOnClickListener(v -> {
            String status = spinnerStatus.getSelectedItem().toString();
            String data = etData.getText().toString();

            if (status.equals("Todos")) status = null;
            if (data.isEmpty()) data = null;

            Intent intent = new Intent(FiltrarActivity.this, ListarChamadosActivity.class);
            intent.putExtra("FILTER_STATUS", status);
            intent.putExtra("FILTER_DATA", data);
            startActivity(intent);
            finish();
        });

        btnLimpar.setOnClickListener(v -> {
            spinnerStatus.setSelection(0);
            etData.setText("");
        });
    }

    private void setupSpinner() {
        String[] statusOptions = {"Todos", "Aberto", "Em Atendimento", "Finalizado"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, statusOptions);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStatus.setAdapter(adapter);
    }

    private void showDatePicker() {
        final Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year1, monthOfYear, dayOfMonth) -> {
                    String formattedDate = String.format("%02d/%02d/%04d", dayOfMonth, (monthOfYear + 1), year1);
                    etData.setText(formattedDate);
                }, year, month, day);
        datePickerDialog.show();
    }
}