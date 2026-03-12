package com.cartaoponto.model;

/**
 * Representa um departamento da empresa.
 * 
 * ANALOGIA: Departamento é como uma "pasta" onde guardamos funcionários.
 * Ex: Pasta "TI", Pasta "RH", Pasta "Financeiro"
 */
public class Departamento {
    
    // Atributos (colunas da tabela DEPARTAMENTO)
    private int id;
    private String nome;
    
    // Construtor vazio (necessário para JDBC)
    public Departamento() {
    }
    
    // Construtor completo
    public Departamento(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }
    
    // Getters e Setters (permitem acessar os atributos)
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    // toString() - para imprimir o objeto no console
    @Override
    public String toString() {
        return "Departamento{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                '}';
    }
}
