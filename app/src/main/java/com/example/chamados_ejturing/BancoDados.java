package com.example.chamados_ejturing;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class BancoDados extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "sistema_chamados";
    private static final int DATABASE_VERSION = 1;

    public BancoDados(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE chamados (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "titulo TEXT," +
                "data_cadastro TEXT," +
                "descricao TEXT," +
                "local TEXT," +
                "tipo TEXT," +
                "status TEXT," +
                "solucao TEXT)");
    }

    // SALVAR: Usado na sua tela de Cadastro
    public void salvarChamado(Chamado c) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("titulo", c.getTitulo());
        v.put("data_cadastro", c.getDataCadastro());
        v.put("descricao", c.getDescricao());
        v.put("local", c.getLocal());
        v.put("tipo", c.getTipo());
        v.put("status", c.getStatus());
        v.put("solucao", "");
        db.insert("chamados", null, v);
        db.close();
    }

    // LISTAR TODOS: Usado na tela de listagem geral
    public ArrayList<Chamado> getTodosChamados() {
        return consultarChamados(null, null);
    }

    // LISTAR COM FILTROS: Usado na tela de busca por Status ou Data
    public ArrayList<Chamado> getChamadosFiltrados(String status, String data) {
        String selecao = "";
        ArrayList<String> argumentos = new ArrayList<>();

        if (status != null) {
            selecao += "status = ?";
            argumentos.add(status);
        }
        if (data != null) {
            if (!selecao.isEmpty()) selecao += " AND ";
            selecao += "data_cadastro = ?";
            argumentos.add(data);
        }

        return consultarChamados(selecao, argumentos.toArray(new String[0]));
    }

    // PESQUISA POR TERMO E STATUS
    public ArrayList<Chamado> pesquisarChamados(String termo, String status) {
        String selecao = "(titulo LIKE ? OR descricao LIKE ? OR local LIKE ?)";
        ArrayList<String> argumentos = new ArrayList<>();
        argumentos.add("%" + termo + "%");
        argumentos.add("%" + termo + "%");
        argumentos.add("%" + termo + "%");

        if (status != null) {
            selecao += " AND status = ?";
            argumentos.add(status);
        }

        return consultarChamados(selecao, argumentos.toArray(new String[0]));
    }

    // CONTADOR DE CHAMADOS POR STATUS
    public int getContagemPorStatus(String status) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM chamados WHERE status = ?", new String[]{status});
        int count = 0;
        if (cursor.moveToFirst()) {
            count = cursor.getInt(0);
        }
        cursor.close();
        return count;
    }

    // ATENDIMENTO: Atualiza status e solução
    public void registrarAtendimento(int id, String novoStatus, String solucao) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("status", novoStatus);
        v.put("solucao", solucao);
        db.update("chamados", v, "id = ?", new String[]{String.valueOf(id)});
        db.close();
    }

    // EXCLUIR CHAMADO
    public void excluirChamado(int id) {
        SQLiteDatabase db = getWritableDatabase();
        db.delete("chamados", "id = ?", new String[]{String.valueOf(id)});
        db.close();
    }

    // Método auxiliar para evitar repetição de código nas consultas
    private ArrayList<Chamado> consultarChamados(String selection, String[] args) {
        ArrayList<Chamado> lista = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query("chamados", null, selection, args, null, null, "id DESC");

        if (cursor.moveToFirst()) {
            do {
                Chamado c = new Chamado(
                        cursor.getInt(0), cursor.getString(1), cursor.getString(2),
                        cursor.getString(3), cursor.getString(4), cursor.getString(5),
                        cursor.getString(6), cursor.getString(7)
                );
                lista.add(c);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {}
}
