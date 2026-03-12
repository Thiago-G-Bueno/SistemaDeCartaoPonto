package com.cartaoponto.model;

import java.time.LocalDateTime;

/**
 * Representa um registro de ponto (entrada ou saída).
 * 
 * ANALOGIA: RegistroPonto é como um "carimbo" no relógio de ponto.
 * Cada funcionário tem VÁRIOS registros (um para entrada, outro para saída).
 */
public class RegistroPonto {
    
    // Atributos (colunas da tabela REGISTRO_PONTO)
    private int id;
    private Funcionario funcionario;  // Um registro pertence a UM funcionário
    private LocalDateTime dataHora;   // Data e hora do registro
    
    // Construtor vazio
    public RegistroPonto() {
    }
    
    // Construtor completo
    public RegistroPonto(int id, Funcionario funcionario, LocalDateTime dataHora) {
        this.id = id;
        this.funcionario = funcionario;
        this.dataHora = dataHora;
    }
    
    // Getters e Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public Funcionario getFuncionario() {
        return funcionario;
    }
    
    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }
    
    public LocalDateTime getDataHora() {
        return dataHora;
    }
    
    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }
    
    @Override
    public String toString() {
        return "RegistroPonto{" +
                "id=" + id +
                ", funcionario=" + (funcionario != null ? funcionario.getNome() : "N/A") +
                ", dataHora=" + dataHora +
                '}';
    }
}
