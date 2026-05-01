package model;

import java.util.Date;

public class OutrasFormacoes {

    private int idOutrasFormacoes;
    private int idUsuario;
    private Date inicio;
    private Date fim;
    private String descricao;

    // Construtor vazio
    public OutrasFormacoes() {
    }

    // Construtor completo
    public OutrasFormacoes(int idOutrasFormacoes, int idUsuario, Date inicio, Date fim, String descricao) {
        this.idOutrasFormacoes = idOutrasFormacoes;
        this.idUsuario = idUsuario;
        this.inicio = inicio;
        this.fim = fim;
        this.descricao = descricao;
    }

    // GETTERS E SETTERS

    public int getIdOutrasFormacoes() {
        return idOutrasFormacoes;
    }

    public void setIdOutrasFormacoes(int idOutrasFormacoes) {
        this.idOutrasFormacoes = idOutrasFormacoes;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Date getInicio() {
        return inicio;
    }

    public void setInicio(Date inicio) {
        this.inicio = inicio;
    }

    public Date getFim() {
        return fim;
    }

    public void setFim(Date fim) {
        this.fim = fim;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}