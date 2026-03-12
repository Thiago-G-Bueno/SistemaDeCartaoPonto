package com.cartaoponto;

import com.cartaoponto.dao.DepartamentoDAO;
import com.cartaoponto.dao.FuncionarioDAO;
import com.cartaoponto.dao.RegistroPontoDAO;
import com.cartaoponto.model.Departamento;
import com.cartaoponto.model.Funcionario;
import com.cartaoponto.model.RegistroPonto;
import com.cartaoponto.util.DatabaseConnection;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Classe principal do sistema.
 * É aqui que o programa começa a executar!
 * 
 * RELATÓRIO FINAL - Sistema de Cartão Ponto
 */
public class Main {
    public static void main(String[] args) {
        // ============================================
        // RELATÓRIO DE HORAS TRABALHADAS
        // ============================================
        
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║          RELATÓRIO DE HORAS TRABALHADAS                    ║");
        System.out.println("║          Sistema de Cartão Ponto                           ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println();
        
        // Criar DAOs
        FuncionarioDAO funcDao = new FuncionarioDAO();
        RegistroPontoDAO pontoDao = new RegistroPontoDAO();
        
        // Data do relatório
        LocalDate dataRelatorio = LocalDate.of(2025, 3, 11);
        DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm");
        
        System.out.println("Data de referência: " + dataRelatorio.format(formatoData));
        System.out.println();
        
        // Listar todos os funcionários
        List<Funcionario> funcionarios = funcDao.listarTodosComDepartamento();
        
        System.out.println("─".repeat(70));
        System.out.println("FUNCIONÁRIO          | DEPARTAMENTO           | ENTRADA  | SAÍDA    | TOTAL");
        System.out.println("─".repeat(70));
        
        double totalGeralHoras = 0;
        
        for (Funcionario func : funcionarios) {
            // Buscar registros do funcionário na data do relatório
            List<RegistroPonto> registros = pontoDao.listarPorFuncionario(func.getId());
            
            LocalDateTime entrada = null;
            LocalDateTime saida = null;
            
            // Encontrar entrada e saída do dia
            for (RegistroPonto rp : registros) {
                if (rp.getDataHora().toLocalDate().equals(dataRelatorio)) {
                    if (entrada == null) {
                        entrada = rp.getDataHora();  // Primeiro registro = entrada
                    } else {
                        saida = rp.getDataHora();    // Segundo registro = saída
                    }
                }
            }
            
            // Calcular horas trabalhadas
            double horasTrabalhadas = 0;
            if (entrada != null && saida != null) {
                long minutos = java.time.Duration.between(entrada, saida).toMinutes();
                horasTrabalhadas = minutos / 60.0;
                totalGeralHoras += horasTrabalhadas;
            }
            
            // Formatando a saída
            String nomeFunc = func.getNome().substring(0, Math.min(20, func.getNome().length()));
            String nomeDept = func.getDepartamento().getNome().substring(0, Math.min(22, func.getDepartamento().getNome().length()));
            
            String entradaStr = (entrada != null) ? entrada.format(formatoHora) : "--:--";
            String saidaStr = (saida != null) ? saida.format(formatoHora) : "--:--";
            String totalStr = String.format("%.2f", horasTrabalhadas).replace('.', 'h') + "h";
            
            System.out.printf("%-20s   | %-22s   | %s   | %s   | %s%n", 
                nomeFunc, nomeDept, entradaStr, saidaStr, totalStr);
        }
        
        System.out.println("─".repeat(70));
        System.out.printf("%-46s | %s%n", "TOTAL GERAL DE HORAS", String.format("%.2f", totalGeralHoras).replace('.', 'h') + "h");
        System.out.println();
        
        // ============================================
        // DETALHAMENTO POR FUNCIONÁRIO
        // ============================================
        
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║          DETALHAMENTO INDIVIDUAL                           ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println();
        
        for (Funcionario func : funcionarios) {
            System.out.println("📌 " + func.getNome() + " - " + func.getDepartamento().getNome());
            System.out.println("   Matrícula: " + func.getMatricula());
            
            List<RegistroPonto> registros = pontoDao.listarPorFuncionario(func.getId());
            
            if (registros.isEmpty()) {
                System.out.println("   Nenhum registro encontrado.");
            } else {
                System.out.println("   Registros:");
                for (RegistroPonto rp : registros) {
                    String tipo = rp.getDataHora().getHour() < 12 ? "🌅 Entrada" : "🌆 Saída";
                    System.out.println("      " + tipo + ": " + rp.getDataHora().format(formatoData) + " às " + rp.getDataHora().format(formatoHora));
                }
                
                double horas = pontoDao.calcularHorasTrabalhadas(func.getId(), dataRelatorio);
                System.out.println("   ⏱️  Total trabalhadas em " + dataRelatorio.format(formatoData) + ": " + String.format("%.2f", horas).replace('.', 'h') + "h");
            }
            
            System.out.println();
        }
        
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║          FIM DO RELATÓRIO                                  ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }
}
