package com.itb.inf2bm.pizzariab.model.entity;

public class Produto {

    private Long id;
    private String nome;
    private String descricao;
    private double valorCompra;
    private double valorVenda;
    private int quandidadeEstoque;
    private boolean codStatus;
    private String tipo;

    public boolean isCodStatus() {
        return codStatus;
    }

    public void setCodStatus(boolean codStatus) {
        this.codStatus = codStatus;
    }

    public int getQuandidadeEstoque() {
        return quandidadeEstoque;
    }

    public void setQuandidadeEstoque(int quandidadeEstoque) {
        this.quandidadeEstoque = quandidadeEstoque;
    }

    public double getValorVenda() {
        return valorVenda;
    }

    public void setValorVenda(double valorVenda) {
        this.valorVenda = valorVenda;
    }

    public double getValorCompra() {
        return valorCompra;
    }

    public void setValorCompra(double valorCompra) {
        this.valorCompra = valorCompra;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
