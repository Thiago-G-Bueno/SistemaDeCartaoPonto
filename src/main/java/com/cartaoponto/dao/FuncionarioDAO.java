package com.cartaoponto.dao;

import com.cartaoponto.model.Departamento;
import com.cartaoponto.model.Funcionario;
import com.cartaoponto.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para Funcionario.
 * 
 * Usa JOIN para buscar o funcionário JÁ com o departamento.
 */
public class FuncionarioDAO {
    
    /**
     * Lista todos os funcionários com seus departamentos.
     * 
     * @return Lista de Funcionarios
     */
    public List<Funcionario> listarTodosComDepartamento() {
        List<Funcionario> funcionarios = new ArrayList<>();
        
        // SQL com JOIN para trazer funcionário + departamento juntos
        String sql = """
            SELECT 
                f.id, f.matricula, f.nome,
                d.id as dept_id, d.nome as dept_nome
            FROM funcionario f
            INNER JOIN departamento d ON f.departamento_id = d.id
            ORDER BY f.nome
        """;
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                // 1. Cria o departamento
                Departamento dept = new Departamento();
                dept.setId(rs.getInt("dept_id"));
                dept.setNome(rs.getString("dept_nome"));
                
                // 2. Cria o funcionário
                Funcionario func = new Funcionario();
                func.setId(rs.getInt("id"));
                func.setMatricula(rs.getString("matricula"));
                func.setNome(rs.getString("nome"));
                func.setDepartamento(dept);  // Associa o departamento
                
                // 3. Adiciona na lista
                funcionarios.add(func);
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao listar funcionários: " + e.getMessage());
        }
        
        return funcionarios;
    }
    
    /**
     * Busca um funcionário específico pelo ID.
     * 
     * @param id O ID do funcionário
     * @return O Funcionario encontrado, ou null se não existir
     */
    public Funcionario buscarPorId(int id) {
        Funcionario funcionario = null;
        
        String sql = """
            SELECT 
                f.id, f.matricula, f.nome,
                d.id as dept_id, d.nome as dept_nome
            FROM funcionario f
            INNER JOIN departamento d ON f.departamento_id = d.id
            WHERE f.id = ?
        """;
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    // Cria o departamento
                    Departamento dept = new Departamento();
                    dept.setId(rs.getInt("dept_id"));
                    dept.setNome(rs.getString("dept_nome"));
                    
                    // Cria o funcionário
                    funcionario = new Funcionario();
                    funcionario.setId(rs.getInt("id"));
                    funcionario.setMatricula(rs.getString("matricula"));
                    funcionario.setNome(rs.getString("nome"));
                    funcionario.setDepartamento(dept);
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao buscar funcionário: " + e.getMessage());
        }
        
        return funcionario;
    }
    
    /**
     * Insere um novo funcionário no banco.
     * 
     * @param funcionario O funcionário a ser inserido
     */
    public void inserir(Funcionario funcionario) {
        String sql = "INSERT INTO funcionario (matricula, nome, departamento_id) VALUES (?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, funcionario.getMatricula());
            stmt.setString(2, funcionario.getNome());
            stmt.setInt(3, funcionario.getDepartamento().getId());
            
            int linhasAfetadas = stmt.executeUpdate();
            System.out.println("✅ Funcionário inserido! Linhas afetadas: " + linhasAfetadas);
            
        } catch (SQLException e) {
            System.out.println("Erro ao inserir funcionário: " + e.getMessage());
        }
    }
}
