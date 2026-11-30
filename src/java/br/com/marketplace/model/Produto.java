/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.marketplace.model;

public class Produto {
    
    private int id;
    private int produtorId;
    private String nome;
    private double preco;
    private double peso;
    private int qtdeEstoque;
    private String produtorNome = "";
    private String nomePropriedade = "";
    
    public Produto() {
        this.id = 0;
        this.produtorId = 0;
        this.nome = "";
        this.preco = 0;
        this.peso = 0;
        this.qtdeEstoque = 0;
    }
    
    public Produto(int id, int produtorId, String nome, double preco, double peso, int qtdeEstoque) {
        this.id = id;
        this.produtorId = produtorId;
        this.nome = nome;
        this.preco = preco;
        this.peso = peso;
        this.qtdeEstoque = qtdeEstoque;
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public int getProdutorId() {
        return produtorId;
    }
    
    public void setProdutorId(int produtorId) {
        this.produtorId = produtorId;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public double getPreco() {
        return preco;
    }
    
    public void setPreco(double preco) {
        this.preco = preco;
    }
    
    public double getPeso() {
        return peso;
    }
    
    public void setPeso(double peso) {
        this.peso = peso;
    }
    
    public int getQtdeEstoque() {
        return qtdeEstoque;
    }
    
    public void setQtdeEstoque(int qtdeEstoque) {
        this.qtdeEstoque = qtdeEstoque;
    }
    
    public String getProdutorNome() { 
        return produtorNome; 
    }
    
    public void setProdutorNome(String produtorNome) { 
        this.produtorNome = produtorNome; 
    }

    public String getNomePropriedade() { 
        return nomePropriedade; 
    }
    
    public void setNomePropriedade(String nomePropriedade) { 
        this.nomePropriedade = nomePropriedade; 
    }
}
