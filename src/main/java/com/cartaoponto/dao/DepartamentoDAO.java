package com.cartaoponto.dao;

import com.cartaoponto.model.Departamento;
import com.cartaoponto.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO = Data Access Object (Objeto de Acesso a Dados)
 * 
 * ANALOGIA: Pense no DAO como um "garçom" que leva seus pedidos até o banco de dados.
 * 
 * DepartamentoDAO é responsável por buscar dados da tabela DEPARTAMENTO.
 */
public class DepartamentoDAO {
    
    /**
     * Lista todos os departamentos do banco de dados.
     * 
     * @return Lista de Departamentos
     */
    public List<Departamento> listarTodos() {
        // Lista onde vamos guardar os departamentos
        List<Departamento> departamentos = new ArrayList<>();
        
        // SQL: comando que vamos enviar ao banco
        String sql = "SELECT * FROM departamento ORDER BY id";
        
        // try-with-resources: fecha automaticamente no final
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            // Enquanto houver resultados...
            while (rs.next()) {
                // Cria um novo Departamento
                Departamento dept = new Departamento();
                
                // Preenche com os dados do banco
                dept.setId(rs.getInt("id"));
                dept.setNome(rs.getString("nome"));
                
                // Adiciona na lista
                departamentos.add(dept);
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao listar departamentos: " + e.getMessage());
        }
        
        return departamentos;
    }
    
    /**
     * Busca um departamento específico pelo ID.
     * 
     * @param id O ID do departamento
     * @return O Departamento encontrado, ou null se não existir
     */
    public Departamento buscarPorId(int id) {
        Departamento departamento = null;
        
        // SQL com parâmetro (?)
        String sql = "SELECT * FROM departamento WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            // Substitui o ? pelo id
            stmt.setInt(1, id);
            
            // Executa e pega o resultado
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    departamento = new Departamento();
                    departamento.setId(rs.getInt("id"));
                    departamento.setNome(rs.getString("nome"));
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao buscar departamento: " + e.getMessage());
        }
        
        return departamento;
    }
}
