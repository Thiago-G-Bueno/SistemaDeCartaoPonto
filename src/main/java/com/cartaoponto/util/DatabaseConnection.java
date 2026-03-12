package com.cartaoponto.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe responsável por criar e gerenciar conexões com o banco de dados.
 * 
 * ANALOGIA: Pense nesta classe como um "porteiro" do banco de dados.
 * Ele abre a porta (conexão) quando você precisa entrar.
 */
public class DatabaseConnection {
    
    // Configurações de conexão
    // URL = endereço do banco + nome do banco
    private static final String URL = "jdbc:mysql://localhost:3306/cartao_ponto?useTimezone=true&serverTimezone=America/Sao_Paulo";
    private static final String USUARIO = "root";
    private static final String SENHA = "admin";
    
    /**
     * Obtém uma conexão com o banco de dados.
     * 
     * @return Connection ativa com o MySQL
     * @throws SQLException se não conseguir conectar
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
    
    /**
     * Testa se a conexão está funcionando.
     * Use isso para verificar se tudo está configurado corretamente.
     */
    public static void testarConexao() {
        try (Connection conn = getConnection()) {
            if (conn != null) {
                System.out.println("✅ Conexão realizada com sucesso!");
                System.out.println("   Banco: " + conn.getCatalog());
            }
        } catch (SQLException e) {
            System.out.println("❌ Erro ao conectar: " + e.getMessage());
        }
    }
}
