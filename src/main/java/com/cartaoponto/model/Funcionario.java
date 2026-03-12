package com.cartaoponto.model;

/**
 * Representa um funcionário da empresa.
 * 
 * ANALOGIA: Funcionário é como uma "etiqueta" com os dados de uma pessoa.
 * Cada funcionário pertence a um departamento.
 */
public class Funcionario {
    
    // Atributos (colunas da tabela FUNCIONARIO)
    private int id;
    private String matricula;
    private String nome;
    private Departamento departamento;  // Um funcionário tem UM departamento
    
    // Construtor vazio
    public Funcionario() {
    }
    
    // Construtor completo
    public Funcionario(int id, String matricula, String nome, Departamento departamento) {
        this.id = id;
        this.matricula = matricula;
        this.nome = nome;
        this.departamento = departamento;
    }
    
    // Getters e Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getMatricula() {
        return matricula;
    }
    
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public Departamento getDepartamento() {
        return departamento;
    }
    
    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }
    
    @Override
    public String toString() {
        return "Funcionario{" +
                "id=" + id +
                ", matricula='" + matricula + '\'' +
                ", nome='" + nome + '\'' +
                ", departamento=" + (departamento != null ? departamento.getNome() : "N/A") +
                '}';
    }
}
