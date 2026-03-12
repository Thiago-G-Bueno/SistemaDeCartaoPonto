# 📚 RESUMO DE ESTUDOS - Sistema de Cartão Ponto (JDBC)

> **Material completo para revisão e consulta**  
> Desenvolvido com explicações passo a passo e analogias didáticas

---

## 🎯 **ÍNDICE**

1. [Introdução ao JDBC](#1-introdução-ao-jdbc)
2. [Os 5 Passos do JDBC](#2-os-5-passos-do-jdbc)
3. [Padrão DAO](#3-padrão-dao)
4. [Entidades do Sistema](#4-entidades-do-sistema)
5. [SQL JOIN](#5-sql-join)
6. [Data e Hora no Java](#6-data-e-hora-no-java)
7. [Glossário de Termos](#7-glossário-de-termos)
8. [Código de Referência](#8-código-de-referência)

---

## 1. INTRODUÇÃO AO JDBC

### **O que é JDBC?**

**JDBC** = *Java Database Connectivity*

É a tecnologia que permite ao Java se comunicar com bancos de dados relacionais.

### **Analogia do Garçom 🍽️**

```
┌─────────────┐     ┌─────────────┐     ┌─────────────┐
│   VOCÊ      │     │    JDBC     │     │   BANCO DE  │
│  (Cliente)  │────▶│  (Garçom)   │────▶│   DADOS     │
│             │     │             │     │   (Cozinha) │
└─────────────┘     └─────────────┘     └─────────────┘
     Você faz              Leva seu         Cozinha
     o pedido              pedido           prepara
```

**Como funciona:**
1. Você (código Java) faz um pedido (SQL)
2. O garçom (JDBC) leva seu pedido à cozinha (banco)
3. A cozinha prepara e o garçom traz o prato (ResultSet)

### **Componentes Principais**

| Componente | Função | Analogia |
|------------|--------|----------|
| `DriverManager` | Gerencia os drivers | O "chefe dos garçons" |
| `Connection` | Conexão com o banco | O "cabo de telefone" |
| `PreparedStatement` | Comando SQL preparado | O "pedido anotado" |
| `ResultSet` | Resultados da consulta | O "prato servido" |

---

## 2. OS 5 PASSOS DO JDBC

### **Passo 1: Carregar o Driver**

```java
// A IntelliJ faz isso automaticamente!
// Mas tradicionalmente era:
Class.forName("com.mysql.cj.jdbc.Driver");
```

**O que faz:** Avisar ao Java que vamos usar MySQL.

---

### **Passo 2: Conectar**

```java
Connection conn = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/cartao_ponto",
    "root",
    "admin"
);
```

**Analogia:** Discar o número do telefone e estabelecer a ligação.

**URL de Conexão:**
```
jdbc:mysql://localhost:3306/cartao_ponto?useTimezone=true&serverTimezone=America/Sao_Paulo
│       │         │        │      │
│       │         │        │      └─ Nome do banco
│       │         │        └─ Porta (3306 é padrão do MySQL)
│       │         └─ Servidor (localhost = seu PC)
│       └─ Protocolo (MySQL)
└─ Indica que é JDBC
```

---

### **Passo 3: Criar o Statement**

```java
String sql = "SELECT * FROM funcionario WHERE id = ?";
PreparedStatement stmt = conn.prepareStatement(sql);
stmt.setInt(1, 5);  // Substitui o ? por 5
```

**Por que `PreparedStatement`?**
- ✅ Previne **SQL Injection** (ataques)
- ✅ Mais eficiente para consultas repetidas
- ✅ Substitui parâmetros automaticamente

**Analogia:** É como um formulário com campos em branco que você preenche.

---

### **Passo 4: Executar e Processar**

```java
// Para SELECT (retorna dados)
ResultSet rs = stmt.executeQuery();

while (rs.next()) {
    int id = rs.getInt("id");
    String nome = rs.getString("nome");
    System.out.println(nome);
}

// Para INSERT/UPDATE/DELETE (não retorna dados)
int linhas = stmt.executeUpdate();
```

**ResultSet** é como uma **tabela iterável**:
```
┌─────┬──────────┬─────────────┐
│ id  │ matricula│ nome        │
├─────┼──────────┼─────────────┤
│  1  │   001    │ João Silva  │ ← rs.next() move para cá
│  2  │   002    │ Maria Santos│ ← depois para cá
└─────┴──────────┴─────────────┘
```

---

### **Passo 5: Fechar Conexão**

```java
// JEITO ANTIGO (não use mais!)
rs.close();
stmt.close();
conn.close();

// JEITO MODERNO (try-with-resources) - USE ESTE!
try (Connection conn = ...;
     PreparedStatement stmt = ...;
     ResultSet rs = ...) {
    // código aqui
} // Fecha TUDO automaticamente!
```

**Analogia:** 
- ❌ Jeito antigo: Devolver carro alugado manualmente (pode esquecer!)
- ✅ Try-with-resources: Carro se devolve sozinho no final!

---

## 3. PADRÃO DAO

### **O que é DAO?**

**DAO** = *Data Access Object* (Objeto de Acesso a Dados)

É um **padrão de projeto** que separa a lógica de acesso ao banco do resto do código.

### **Analogia da Camada 🍰**

```
┌─────────────────────────────────────┐
│  APRESENTAÇÃO (Main.java)           │  ← Camada superior
│  - Exibe relatórios                 │     (o que usuário vê)
│  - Chama os DAOs                    │
├─────────────────────────────────────┤
│  DAO (DepartamentoDAO, etc.)        │  ← Camada do meio
│  - Faz consultas SQL                │     (regra de acesso)
│  - Converte ResultSet em objetos    │
├─────────────────────────────────────┤
│  BANCO DE DADOS (MySQL)             │  ← Camada inferior
│  - Armazena dados                   │     (persistência)
└─────────────────────────────────────┘
```

### **Vantagens do DAO**

| Vantagem | Explicação |
|----------|-----------|
| **Organização** | Cada DAO cuida de uma tabela |
| **Manutenção** | Se mudar o SQL, mexe só no DAO |
| **Reuso** | Vários lugares usam o mesmo DAO |
| **Testabilidade** | Fácil testar cada DAO separado |

### **Métodos Típicos de um DAO**

```java
public class XDAO {
    List<X> listarTodos();           // SELECT * FROM x
    X buscarPorId(int id);           // SELECT * FROM x WHERE id = ?
    void inserir(X objeto);          // INSERT INTO x ...
    void atualizar(X objeto);        // UPDATE x SET ...
    void excluir(int id);            // DELETE FROM x WHERE id = ?
}
```

---

## 4. ENTIDADES DO SISTEMA

### **Diagrama do Banco de Dados**

```
┌─────────────────┐
│  DEPARTAMENTO   │
├─────────────────┤
│  id (PK)        │
│  nome           │
└─────────────────┘
        │
        │ 1:N
        ▼
┌─────────────────┐
│   FUNCIONARIO   │
├─────────────────┤
│  id (PK)        │
│  matricula      │
│  nome           │
│  departamento_id│ (FK → departamento.id)
└─────────────────┘
        │
        │ 1:N
        ▼
┌─────────────────┐
│  REGISTRO_PONTO │
├─────────────────┤
│  id (PK)        │
│  funcionario_id │ (FK → funcionario.id)
│  data_hora      │
└─────────────────┘
```

### **Relacionamentos**

| Relacionamento | Tipo | Explicação |
|---------------|------|-----------|
| Departamento → Funcionário | 1:N | 1 dept tem N funcionários |
| Funcionário → RegistroPonto | 1:N | 1 func tem N registros |

### **Classes Model (Java)**

Cada tabela vira uma **classe Java**:

```java
// Departamento.java
public class Departamento {
    private int id;
    private String nome;
    // getters e setters...
}

// Funcionario.java
public class Funcionario {
    private int id;
    private String matricula;
    private String nome;
    private Departamento departamento;  // Relacionamento!
    // getters e setters...
}

// RegistroPonto.java
public class RegistroPonto {
    private int id;
    private Funcionario funcionario;  // Relacionamento!
    private LocalDateTime dataHora;
    // getters e setters...
}
```

---

## 5. SQL JOIN

### **O que é JOIN?**

**JOIN** une dados de **duas ou mais tabelas** em uma única consulta.

### **Analogia da Planilha 📊**

Imagine duas planilhas Excel:

**Planilha A - Funcionários:**
| id | nome | dept_id |
|----|------|---------|
| 1 | João | 2 |

**Planilha B - Departamentos:**
| id | nome |
|----|------|
| 2 | TI |

**JOIN** é como usar **PROCV** no Excel para trazer o nome do departamento junto!

### **Tipos de JOIN**

```sql
-- INNER JOIN (o mais comum)
-- Traz apenas quando há correspondência em AMBAS tabelas
SELECT f.nome, d.nome as dept_nome
FROM funcionario f
INNER JOIN departamento d ON f.departamento_id = d.id;

-- LEFT JOIN
-- Traz TODOS da esquerda, mesmo sem correspondência
SELECT f.nome, d.nome as dept_nome
FROM funcionario f
LEFT JOIN departamento d ON f.departamento_id = d.id;
```

### **No Nosso Código**

```java
String sql = """
    SELECT 
        f.id, f.matricula, f.nome,
        d.id as dept_id, d.nome as dept_nome
    FROM funcionario f
    INNER JOIN departamento d ON f.departamento_id = d.id
    WHERE f.id = ?
""";
```

**Por que `as dept_id`?** 
- Ambas tabelas têm `id` e `nome`
- Os **apelidos (as)** evitam ambiguidade
- No Java usamos: `rs.getInt("dept_id")`

---

## 6. DATA E HORA NO JAVA

### **API Moderna (Java 8+)**

Esqueça `Date` e `Calendar`! Use a API moderna:

| Classe | Uso |
|--------|-----|
| `LocalDate` | Só data (ex: 2025-03-11) |
| `LocalTime` | Só hora (ex: 14:30) |
| `LocalDateTime` | Data + hora (ex: 2025-03-11 14:30) |
| `Duration` | Diferença entre dois momentos |

### **Exemplos de Uso**

```java
// Criar uma data
LocalDate data = LocalDate.of(2025, 3, 11);  // 11/03/2025

// Criar data/hora
LocalDateTime dataHora = LocalDateTime.of(2025, 3, 11, 8, 0);

// Obter data/hora atual
LocalDateTime agora = LocalDateTime.now();

// Calcular diferença
Duration diff = Duration.between(entrada, saida);
long minutos = diff.toMinutes();
double horas = minutos / 60.0;

// Formatadores
DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm");

String dataFormatada = data.format(formatoData);  // "11/03/2025"
```

### **No Banco de Dados**

```java
// MySQL DATETIME → Java LocalDateTime
LocalDateTime dt = rs.getTimestamp("data_hora").toLocalDateTime();

// Java LocalDateTime → MySQL DATETIME
stmt.setTimestamp(1, Timestamp.valueOf(localDateTime));
```

---

## 7. GLOSSÁRIO DE TERMOS

| Termo | Significado |
|-------|-----------|
| **JDBC** | Java Database Connectivity |
| **DAO** | Data Access Object |
| **Connection** | Conexão com o banco |
| **PreparedStatement** | SQL compilado com parâmetros |
| **ResultSet** | Resultado de uma consulta SELECT |
| **JOIN** | Unir tabelas em uma consulta |
| **FK (Foreign Key)** | Chave estrangeira (liga tabelas) |
| **PK (Primary Key)** | Chave primária (identificador único) |
| **AUTO_INCREMENT** | Campo que aumenta sozinho (1, 2, 3...) |
| **try-with-resources** | Bloco try que fecha recursos automaticamente |
| **SQL Injection** | Ataque que insere SQL malicioso |
| **Maven** | Gerenciador de dependências Java |
| **pom.xml** | Arquivo de configuração do Maven |

---

## 8. CÓDIGO DE REFERÊNCIA

### **DatabaseConnection.java**

```java
public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/cartao_ponto";
    private static final String USUARIO = "root";
    private static final String SENHA = "admin";
    
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
```

### **Padrão de Método DAO**

```java
public List<Objeto> listarTodos() {
    List<Objeto> lista = new ArrayList<>();
    String sql = "SELECT * FROM tabela ORDER BY id";
    
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {
        
        while (rs.next()) {
            Objeto obj = new Objeto();
            obj.setAtributo(rs.getTipo("coluna"));
            lista.add(obj);
        }
    } catch (SQLException e) {
        System.out.println("Erro: " + e.getMessage());
    }
    
    return lista;
}
```

### **Cálculo de Horas**

```java
// Parear entrada/saída e calcular total
for (int i = 0; i < registros.size() - 1; i += 2) {
    LocalDateTime entrada = registros.get(i);
    LocalDateTime saida = registros.get(i + 1);
    
    long minutos = Duration.between(entrada, saida).toMinutes();
    totalHoras += minutos / 60.0;
}
```

---

## 📝 **CHECKLIST DE APRENDIZADO**

Marque o que você dominou:

- [ ] Entendi o que é JDBC e para que serve
- [ ] Sei os 5 passos do JDBC
- [ ] Entendi o padrão DAO
- [ ] Sei fazer um SELECT com JDBC
- [ ] Sei fazer um INSERT com JDBC
- [ ] Entendi o que é JOIN no SQL
- [ ] Sei usar LocalDateTime e Duration
- [ ] Entendi try-with-resources
- [ ] Consigo ler e entender o código do projeto

---

## 🎓 **PRÓXIMOS PASSOS (Sugestões)**

Depois de dominar este projeto, tente:

1. **Adicionar funcionalidades:**
   - Método `atualizar()` nos DAOs
   - Método `excluir()` nos DAOs
   - Busca por nome (LIKE)

2. **Melhorar o relatório:**
   - Filtrar por período (data inicial/final)
   - Calcular horas extras
   - Exportar para CSV

3. **Aprender mais:**
   - Transações no JDBC (commit/rollback)
   - Connection Pool (HikariCP)
   - JPA/Hibernate (ORM)

---

**Bons estudos! 🚀**

*Material criado durante aula prática de JDBC - Sistema de Cartão Ponto*
