package com.example.chamados_ejturing;

public class Chamado {
    private int id;
    private String titulo;
    private String dataCadastro;
    private String descricao;
    private String local;
    private String tipo; // Infraestrutura ou TI
    private String status; // Aberto, Em Atendimento, Concluído
    private String solucao;

    // Construtor para novos cadastros (o status já começa como "Aberto")
    public Chamado(String titulo, String dataCadastro, String descricao, String local, String tipo) {
        this.titulo = titulo;
        this.dataCadastro = dataCadastro;
        this.descricao = descricao;
        this.local = local;
        this.tipo = tipo;
        this.status = "Aberto";
        this.solucao = "";
    }

    // Construtor completo (usado para ler do banco)
    public Chamado(int id, String titulo, String dataCadastro, String descricao, String local, String tipo, String status, String solucao) {
        this.id = id;
        this.titulo = titulo;
        this.dataCadastro = dataCadastro;
        this.descricao = descricao;
        this.local = local;
        this.tipo = tipo;
        this.status = status;
        this.solucao = solucao;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(String dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSolucao() {
        return solucao;
    }

    public void setSolucao(String solucao) {
        this.solucao = solucao;
    }
}
