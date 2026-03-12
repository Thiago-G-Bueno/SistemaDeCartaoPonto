# 🕐 Sistema de Cartão Ponto (JDBC)

Projeto didático para aprendizado de **Java + JDBC + MySQL**, desenvolvido passo a passo com explicações teóricas e práticas.

---

## 📋 **Visão Geral**

Sistema de controle de ponto que:
- ✅ Gerencia departamentos
- ✅ Gerencia funcionários (vinculados a departamentos)
- ✅ Registra entradas e saídas (ponto)
- ✅ Calcula horas trabalhadas por dia
- ✅ Exibe relatório formatado no console

---

## 🏗️ **Estrutura do Projeto**

```
SistemaDeCartaoPonto/
├── pom.xml                          ← Dependências Maven
├── README.md                        ← Este arquivo
├── RESUMO_ESTUDOS.md                ← Teoria completa + analogias
└── src/main/java/com/cartaoponto/
    ├── Main.java                    ← Ponto de entrada + Relatório
    ├── model/                       ← Entidades (tabelas)
    │   ├── Departamento.java
    │   ├── Funcionario.java
    │   └── RegistroPonto.java
    ├── dao/                         ← Acesso ao banco de dados
    │   ├── DepartamentoDAO.java
    │   ├── FuncionarioDAO.java
    │   └── RegistroPontoDAO.java
    └── util/                        ← Utilitários
        └── DatabaseConnection.java  ← Conexão JDBC
```

---

## 🚀 **Como Executar**

### **Pré-requisitos**
- JDK 17 ou superior
- MySQL Server instalado
- IntelliJ IDEA (ou outra IDE Java)

### **Passo 1: Criar o Banco de Dados**

No **MySQL Workbench**, execute o script SQL para criar:
- Banco de dados `cartao_ponto`
- Tabelas: `departamento`, `funcionario`, `registro_ponto`
- Dados de exemplo

### **Passo 2: Configurar a Conexão**

Edite o arquivo `DatabaseConnection.java`:

```java
private static final String SENHA = "admin";  // Sua senha do MySQL
```

### **Passo 3: Abrir na IntelliJ**

1. Abra a IntelliJ IDEA
2. Clique em **File → Open**
3. Selecione o arquivo `pom.xml`
4. Aguarde o Maven baixar as dependências

### **Passo 4: Executar**

1. Abra o arquivo `Main.java`
2. Clique no botão **▶ (Run)** ao lado da classe
3. Veja o relatório no console!

---

## 📊 **Exemplo de Saída**

```
╔════════════════════════════════════════════════════════════╗
║          RELATÓRIO DE HORAS TRABALHADAS                    ║
╚════════════════════════════════════════════════════════════╝

Data de referência: 11/03/2025

──────────────────────────────────────────────────────────────
FUNCIONÁRIO          | DEPARTAMENTO      | ENTRADA | SAÍDA  | TOTAL
──────────────────────────────────────────────────────────────
João Silva           | TI                | 08:00   | 17:30  | 9h50h
Maria Santos         | RH                | 08:15   | 18:00  | 9h75h

╔════════════════════════════════════════════════════════════╗
║          DETALHAMENTO INDIVIDUAL                           ║
╚════════════════════════════════════════════════════════════╝

📌 João Silva - Tecnologia da Informação
   Registros:
      🌅 Entrada: 11/03/2025 às 08:00
      🌆 Saída: 11/03/2025 às 17:30
   ⏱️  Total: 9h50h
```

---

## 🎯 **Conceitos Aprendidos**

| Conceito | Descrição |
|----------|-----------|
| **JDBC** | Conexão Java com banco de dados |
| **DAO Pattern** | Padrão de acesso a dados |
| **SQL JOIN** | Unir tabelas em uma consulta |
| **PreparedStatement** | SQL seguro com parâmetros |
| **LocalDateTime** | API moderna de data/hora do Java |
| **Duration** | Calcular diferença entre datas |

---

## 📖 **Material de Estudo**

Para a **teoria completa com analogias e explicações detalhadas**, consulte o arquivo:

👉 **[RESUMO_ESTUDOS.md](./RESUMO_ESTUDOS.md)**

---

## 🔧 **Tecnologias Usadas**

- **Java 17** - Linguagem
- **JDBC** - Acesso a banco de dados
- **MySQL 8** - Banco de dados relacional
- **Maven** - Gerenciador de dependências
- **IntelliJ IDEA** - IDE

---

## 📝 **Regras de Negócio**

1. **1 Departamento → N Funcionários**
2. **1 Funcionário → N Registros de Ponto**
3. Horas são calculadas pareando entrada/saída
4. Relatório exibe todos os funcionários e seus totais

---

## 👨‍💻 **Dicas para Iniciantes**

1. **Entenda o fluxo:** Main → DAO → Banco → DAO → Main
2. **Estude por partes:** Comece pelo `DepartamentoDAO` (mais simples)
3. **Use o debugger:** Coloque breakpoints e veja o código executando
4. **Modifique e teste:** Mude valores, adicione dados, quebre e conserte!

---

## 📞 **Dúvidas?**

Releia o `RESUMO_ESTUDOS.md` que contém:
- Explicações conceituais
- Analogias do mundo real
- Exemplos de código comentados
- Glossário de termos

---

**Bons estudos! 🚀**
