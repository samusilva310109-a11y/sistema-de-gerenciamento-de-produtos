package br.com.samuel.main.model;

import java.util.Objects;

public class Produto {
    protected int codigo;
    protected String descricao;
    protected double preco;
    protected int quantidade;
    protected String marca;
    protected String nome;

    //Construtor
    public Produto(int codigo, String descricao, String marca, String nome, int quantidade, double preco ) {
        if (Objects.equals(descricao, "")) {
            descricao = null;
        }

        this.codigo = codigo;
        this.descricao = descricao;
        this.preco = preco;
        this.quantidade = quantidade;
        this.marca = marca;
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Produto{" +
                "codigo=" + codigo +
                ", descricao='" + descricao + '\'' +
                ", preco=" + preco +
                ", quantidade=" + quantidade +
                ", marca='" + marca + '\'' +
                ", nome='" + nome + '\'' +
                '}';
    }

    // Métodos getters
    public int getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public String getMarca() {
        return marca;
    }

    public String getNome() {
        return nome;
    }

}
