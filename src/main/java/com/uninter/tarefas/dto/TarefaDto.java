package com.uninter.tarefas.dto;

public class TarefaDto {
    private String titulo;
    private String descricao;
    private String responsavel;
    private boolean concluida;

    public TarefaDto() {
    }

    public TarefaDto(String titulo, String descricao, String responsavel, boolean concluida) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.responsavel = responsavel;
        this.concluida = concluida;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }
}
