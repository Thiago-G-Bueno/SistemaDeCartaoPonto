package com.cartaoponto.dao;

import com.cartaoponto.model.Funcionario;
import com.cartaoponto.model.RegistroPonto;
import com.cartaoponto.util.DatabaseConnection;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para RegistroPonto.
 * 
 * Lida com registros de entrada e saída de funcionários.
 */
public class RegistroPontoDAO {
    
    /**
     * Lista todos os registros de ponto de um funcionário, ordenados por data.
     * 
     * @param funcionarioId ID do funcionário
     * @return Lista de RegistroPonto
     */
    public List<RegistroPonto> listarPorFuncionario(int funcionarioId) {
        List<RegistroPonto> registros = new ArrayList<>();
        
        // SQL ordenado por data/hora
        String sql = """
            SELECT 
                rp.id, rp.data_hora,
                f.id as func_id, f.matricula, f.nome
            FROM registro_ponto rp
            INNER JOIN funcionario f ON rp.funcionario_id = f.id
            WHERE rp.funcionario_id = ?
            ORDER BY rp.data_hora
        """;
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, funcionarioId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    // Cria o funcionário
                    Funcionario func = new Funcionario();
                    func.setId(rs.getInt("func_id"));
                    func.setMatricula(rs.getString("matricula"));
                    func.setNome(rs.getString("nome"));
                    
                    // Cria o registro
                    RegistroPonto registro = new RegistroPonto();
                    registro.setId(rs.getInt("id"));
                    registro.setFuncionario(func);
                    registro.setDataHora(rs.getTimestamp("data_hora").toLocalDateTime());
                    
                    registros.add(registro);
                }
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao listar registros: " + e.getMessage());
        }
        
        return registros;
    }
    
    /**
     * Lista TODOS os registros de ponto (de todos os funcionários).
     * 
     * @return Lista de RegistroPonto
     */
    public List<RegistroPonto> listarTodos() {
        List<RegistroPonto> registros = new ArrayList<>();
        
        String sql = """
            SELECT 
                rp.id, rp.data_hora,
                f.id as func_id, f.matricula, f.nome
            FROM registro_ponto rp
            INNER JOIN funcionario f ON rp.funcionario_id = f.id
            ORDER BY f.nome, rp.data_hora
        """;
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                // Cria o funcionário
                Funcionario func = new Funcionario();
                func.setId(rs.getInt("func_id"));
                func.setMatricula(rs.getString("matricula"));
                func.setNome(rs.getString("nome"));
                
                // Cria o registro
                RegistroPonto registro = new RegistroPonto();
                registro.setId(rs.getInt("id"));
                registro.setFuncionario(func);
                registro.setDataHora(rs.getTimestamp("data_hora").toLocalDateTime());
                
                registros.add(registro);
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao listar todos os registros: " + e.getMessage());
        }
        
        return registros;
    }
    
    /**
     * Insere um novo registro de ponto.
     * 
     * @param registro O registro a ser inserido
     */
    public void inserir(RegistroPonto registro) {
        String sql = "INSERT INTO registro_ponto (funcionario_id, data_hora) VALUES (?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, registro.getFuncionario().getId());
            stmt.setTimestamp(2, Timestamp.valueOf(registro.getDataHora()));
            
            int linhasAfetadas = stmt.executeUpdate();
            System.out.println("✅ Registro inserido! Linhas afetadas: " + linhasAfetadas);
            
        } catch (SQLException e) {
            System.out.println("Erro ao inserir registro: " + e.getMessage());
        }
    }
    
    /**
     * Calcula as horas trabalhadas em um dia específico.
     * 
     * @param funcionarioId ID do funcionário
     * @param data A data para calcular (formato: YYYY-MM-DD)
     * @return Número de horas trabalhadas (ou 0 se não houver registros)
     */
    public double calcularHorasTrabalhadas(int funcionarioId, LocalDate data) {
        double totalHoras = 0;
        
        // Busca todos os registros do dia
        List<RegistroPonto> registros = listarPorFuncionario(funcionarioId);
        
        // Filtra apenas os registros da data especificada
        List<LocalDateTime> registrosDoDia = new ArrayList<>();
        for (RegistroPonto rp : registros) {
            if (rp.getDataHora().toLocalDate().equals(data)) {
                registrosDoDia.add(rp.getDataHora());
            }
        }
        
        // Ordena por horário
        registrosDoDia.sort(LocalDateTime::compareTo);
        
        // Pareia entrada/saída e calcula horas
        // Ex: [08:00, 12:00, 13:00, 17:00] → (12-8) + (17-13) = 4 + 4 = 8 horas
        for (int i = 0; i < registrosDoDia.size() - 1; i += 2) {
            LocalDateTime entrada = registrosDoDia.get(i);
            LocalDateTime saida = registrosDoDia.get(i + 1);
            
            // Calcula diferença em horas
            long minutos = java.time.Duration.between(entrada, saida).toMinutes();
            totalHoras += minutos / 60.0;
        }
        
        return totalHoras;
    }
}
