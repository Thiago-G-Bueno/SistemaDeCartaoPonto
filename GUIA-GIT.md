# 📘 GUIA COMPLETO DE GIT & GITHUB

> **Material de referência para todos os seus projetos**  
> Aprenda Git de uma vez por todas!

---

## 🎯 **ÍNDICE**

1. [Git vs GitHub - Qual a diferença?](#1-git-vs-github---qual-a-diferença)
2. [Conceitos Fundamentais](#2-conceitos-fundamentais)
3. [Fluxo Completo (Passo a Passo)](#3-fluxo-completo-passo-a-passo)
4. [Tabela de Comandos](#4-tabela-de-comandos)
5. [Como Atualizar Projetos no Futuro](#5-como-atualizar-projetos-no-futuro)
6. [Dicas e Solução de Problemas](#6-dicas-e-solução-de-problemas)

---

## 1. GIT VS GITHUB - QUAL A DIFERENÇA?

### **Git** 🖥️

**O que é:** Sistema de controle de versões

**Onde fica:** No **seu computador**

**Para que serve:**
- Salvar versões do código
- Voltar no tempo se algo der errado
- Trabalhar em equipe sem conflitos

**Analogia:**
```
Git = Sistema de Save Points de um jogo
Você salva em vários pontos e pode voltar se perder!
```

---

### **GitHub** ☁️

**O que é:** Site para hospedar repositórios Git

**Onde fica:** Na **internet** (nuvem)

**Para que serve:**
- Backup do seu código
- Portfólio para empresas verem
- Colaborar com outras pessoas

**Analogia:**
```
GitHub = Google Drive do código
Você faz upload dos seus arquivos para acessar de qualquer lugar!
```

---

### **Resumo Visual:**

```
┌─────────────────────┐         ┌─────────────────────┐
│  SEU COMPUTADOR     │         │  INTERNET           │
│                     │         │                     │
│  🖥️ Git (local)     │ ──▶     │  ☁️ GitHub (nuvem)  │
│  - Versiona         │  PUSH   │  - Hospeda          │
│  - Salva versões    │         │  - Mostra portfólio │
│                     │ ◀──     │                     │
└─────────────────────┘  PULL   └─────────────────────┘
```

---

## 2. CONCEITOS FUNDAMENTAIS

### **Repositório (Repo)** 📁

**O que é:** Pasta do seu projeto (pode ter vários arquivos dentro)

**Tipos:**
- **Local:** No seu computador
- **Remoto:** No GitHub

**Analogia:**
```
Repositório = Uma pasta no seu computador
Só que com "superpoderes" de versionamento!
```

---

### **Commit** 💾

**O que é:** Um "save point" do seu código

**Analogia:**
```
Jogo: Você passou de fase! Salva o jogo.
Git: Você terminou uma feature! Salva o código (commit).
```

**Cada commit tem:**
- Um **ID único** (ex: `abc1234`)
- Uma **mensagem** (o que você mudou)
- Um **autor** (você!)
- Uma **data/hora**

---

### **Branch** 🌿

**O que é:** Uma "linha do tempo alternativa"

**Analogia:**
```
Universo Paralelo de Filme:
- Branch main: Universo principal (código oficial)
- Branch feature: Universo alternativo (teste uma ideia)

Se der errado no alternativo, o principal está seguro!
```

**Branchs comuns:**
- `main` → Código principal (sempre funciona)
- `develop` → Em desenvolvimento
- `feature/nome` → Testando uma funcionalidade

---

### **Push** ⬆️

**O que é:** Enviar commits do seu PC para o GitHub

**Analogia:**
```
Push = Upload para a nuvem
É como salvar um arquivo no Google Drive!
```

---

### **Pull** ⬇️

**O que é:** Baixar commits do GitHub para seu PC

**Analogia:**
```
Pull = Download da nuvem
É como baixar um arquivo do Google Drive!
```

---

### **Remote (Origem)** 🔗

**O que é:** O "endereço" do repositório no GitHub

**Analogia:**
```
Remote = Endereço de entrega

Quando você faz push, o Git precisa saber:
"Para qual endereço no GitHub eu envio?"
```

---

## 3. FLUXO COMPLETO (PASSO A PASSO)

### **Cenário: Criar um novo projeto no GitHub**

```
┌─────────────────────────────────────────────────────────────┐
│  FLUXO COMPLETO - DO ZERO AO GITHUB                         │
├─────────────────────────────────────────────────────────────┤
│  1. Criar repositório no GitHub (site)                      │
│  2. git config --global user.name "Seu Nome"                │
│  3. git config --global user.email "seu@email.com"          │
│  4. cd C:\pasta\do\projeto                                  │
│  5. git init                                                │
│  6. git add .                                               │
│  7. git commit -m "Mensagem do commit"                      │
│  8. git remote add origin https://github.com/...            │
│  9. git branch -M main                                      │
│ 10. git push -u origin main                                 │
└─────────────────────────────────────────────────────────────┘
```

---

### **Explicação de Cada Passo:**

| # | Comando | O que faz | Por quê? |
|---|---------|-----------|----------|
| 1 | (no site) | Cria repo vazio | Ter "pasta" no GitHub |
| 2 | `git config user.name` | Configura nome | Saber QUEM fez |
| 3 | `git config user.email` | Configura email | Saber ONDE notificar |
| 4 | `cd` | Muda de pasta | Ir para o projeto |
| 5 | `git init` | Inicia Git | Ativar versionamento |
| 6 | `git add .` | Adiciona tudo | Preparar para salvar |
| 7 | `git commit` | Salva versão | Criar save point |
| 8 | `git remote add` | Conecta GitHub | Dizer para onde enviar |
| 9 | `git branch -M` | Renomeia branch | Usar nome moderno |
| 10 | `git push` | Envia | Upload para nuvem |

---

## 4. TABELA DE COMANDOS

### **Comandos Básicos (Dia a Dia)**

| Comando | O que faz | Quando usar |
|---------|-----------|-------------|
| `git status` | Mostra status dos arquivos | Sempre, para ver o que mudou |
| `git add <arquivo>` | Adiciona arquivo | Antes de commit |
| `git add .` | Adiciona TUDO | Antes de commit (tudo) |
| `git commit -m "msg"` | Salva versão | Quando terminar uma mudança |
| `git push` | Envia para GitHub | Depois do commit |
| `git pull` | Baixa do GitHub | Antes de começar a trabalhar |

---

### **Comandos de Configuração (Uma Vez)**

| Comando | O que faz |
|---------|-----------|
| `git config --global user.name "Nome"` | Define seu nome |
| `git config --global user.email "email"` | Define seu email |
| `git config --list` | Lista todas configurações |

---

### **Comandos de Repositório**

| Comando | O que faz |
|---------|-----------|
| `git init` | Inicia Git na pasta atual |
| `git clone <url>` | Baixa repositório do GitHub |
| `git remote -v` | Mostra repositórios remotos |
| `git remote add origin <url>` | Adiciona repositório remoto |

---

### **Comandos de Branch**

| Comando | O que faz |
|---------|-----------|
| `git branch` | Lista branchs |
| `git branch -M main` | Renomeia branch para main |
| `git checkout -b nome-branch` | Cria e muda para nova branch |
| `git checkout main` | Muda para branch main |

---

### **Comandos de Visualização**

| Comando | O que faz |
|---------|-----------|
| `git log` | Histórico de commits |
| `git log --oneline` | Histórico resumido |
| `git diff` | Mudanças não commitadas |
| `git show` | Detalhes de um commit |

---

## 5. COMO ATUALIZAR PROJETOS NO FUTURO

### **Cenário: Você já tem o projeto no GitHub e quer fazer mudanças**

```
┌─────────────────────────────────────────────────────────────┐
│  FLUXO DE ATUALIZAÇÃO (Dia a Dia)                           │
├─────────────────────────────────────────────────────────────┤
│  1. git pull                    ← Baixa do GitHub           │
│  2. (faça suas mudanças no código)                          │
│  3. git status                  ← Veja o que mudou          │
│  4. git add .                   ← Adiciona mudanças         │
│  5. git commit -m "o que fez"   ← Salva versão              │
│  6. git push                    ← Envia para GitHub         │
└─────────────────────────────────────────────────────────────┘
```

---

### **Exemplo Prático:**

Você quer adicionar uma nova funcionalidade:

```bash
# 1. Baixe a versão mais recente
git pull

# 2. Edite os arquivos na IntelliJ
# (adicione nova classe, mude código, etc.)

# 3. Veja o que mudou
git status
# Vai mostrar arquivos modificados em vermelho

# 4. Adicione as mudanças
git add .
# Ou específico: git add src/main/java/.../NovaClasse.java

# 5. Salve a versão
git commit -m "Adiciona funcionalidade de relatório"

# 6. Envie para o GitHub
git push
```

---

### **Mensagens de Commit Boas vs Ruins:**

| ❌ Ruim | ✅ Bom |
|--------|--------|
| `"mudanças"` | `"Adiciona cálculo de horas extras"` |
| `"arrumei bug"` | `"Corrige erro no cálculo de minutos"` |
| `"atualização"` | `"Atualiza README com instruções de Git"` |
| `"novo arquivo"` | `"Cria DAO de Funcionário com JOIN"` |

**Dica:** A mensagem deve responder:
- **O que** você mudou?
- **Por que** (se não for óbvio)?

---

## 6. DICAS E SOLUÇÃO DE PROBLEMAS

### **Dica 1: Commit Frequente**

```
✅ FAÇA: Muitos commits pequenos
❌ NÃO FAÇA: Um commit gigante no final

Por quê?
- Se algo der errado, é fácil voltar
- É mais fácil entender o histórico
- Outras pessoas (e você!) entendem melhor
```

---

### **Dica 2: Sempre Dê Pull Antes de Começar**

```bash
git pull
```

**Por quê?**
- Garante que você tem a versão mais recente
- Evita conflitos
- Especialmente importante em equipe!

---

### **Dica 3: Use .gitignore**

Alguns arquivos **NÃO** devem ir para o Git:

```
# Arquivos que NÃO vão para o Git
target/
*.class
.idea/
*.iml
```

**Por quê?**
- Arquivos gerados automaticamente
- Configurações da sua IDE (pessoal)
- Ocupam espaço desnecessário

---

### **Problema Comum 1: Esqueci de Adicionar Arquivo**

```bash
# Você fez commit mas esqueceu um arquivo?

# Sem problema! Adicione e faça outro commit:
git add arquivo-esquecido.java
git commit -m "Adiciona arquivo que faltava"
git push
```

---

### **Problema Comum 2: Queria Desfazer Último Commit**

```bash
# Commit errado? Desfaça (mantém mudanças):
git reset --soft HEAD~1

# Agora os arquivos estão "unstaged"
# Edite como precisar e faça commit de novo!
```

---

### **Problema Comum 3: Conflito de Merge**

```
<<<<<<< HEAD
Seu código aqui
=======
Código do GitHub
>>>>>>> origin/main
```

**O que fazer:**
1. Abra o arquivo com conflito
2. Escolha qual código manter (ou combine os dois)
3. Delete as marcações `<<<<<<<`, `=======`, `>>>>>>>`
4. Salve o arquivo
5. `git add arquivo.txt`
6. `git commit`
7. `git push`

---

### **Problema Comum 4: Git Pedindo Senha Todo Hora**

**Solução no Windows:**

```bash
# Salvar credenciais permanentemente
git config --global credential.helper wincred
```

Na próxima vez que digitar a senha, o Windows salva!

---

## 📊 **FLUXOGRAMA DECISÓRIO**

```
Começou a trabalhar no projeto?
         │
         ▼
    git pull? ──┐
         │      │
         ▼      │
    Faça mudanças │
         │      │
         ▼      │
    git status  │
         │      │
         ▼      │
    git add .   │
         │      │
         ▼      │
    git commit  │
         │      │
         ▼      │
    git push ───┘
         
Precisa voltar no tempo?
         │
         ▼
    git log (veja commits)
         │
         ▼
    git reset --hard <commit>
```

---

## 🎓 **CHECKLIST DE APRENDIZADO**

Marque o que você domina:

### **Básico**
- [ ] Entendi diferença entre Git e GitHub
- [ ] Sei o que é um repositório
- [ ] Sei o que é um commit
- [ ] Sei o que é uma branch

### **Comandos Essenciais**
- [ ] `git status`
- [ ] `git add`
- [ ] `git commit`
- [ ] `git push`
- [ ] `git pull`

### **Intermediário**
- [ ] `git log`
- [ ] `git branch`
- [ ] `git remote`
- [ ] `git clone`
- [ ] `git diff`

### **Avançado**
- [ ] `git reset`
- [ ] `git checkout`
- [ ] Resolver conflitos
- [ ] Trabalhar com branches

---

## 📚 **RECURSOS ADICIONAIS**

### **Sites Úteis:**

| Site | O que é |
|------|---------|
| [git-scm.com](https://git-scm.com) | Documentação oficial |
| [github.com](https://github.com) | Hospedagem de repositórios |
| [learngitbranching.js.org](https://learngitbranching.js.org) | Jogo para aprender Git |
| [gitignore.io](https://gitignore.io) | Gerador de .gitignore |

### **Comando de Ajuda:**

```bash
# Ajuda sobre qualquer comando
git help <comando>

# Exemplo:
git help commit
git help push
```

---

## 🎯 **RESUMÃO (PARA COLAR NA PAREDE!)**

```
┌─────────────────────────────────────────────────────────────┐
│  COMANDOS QUE VOCÊ MAIS USA (90% DO TEMPO)                  │
├─────────────────────────────────────────────────────────────┤
│                                                             │
│  git status              ← O que mudou?                     │
│  git add .               ← Adiciona tudo                    │
│  git commit -m "msg"     ← Salva versão                     │
│  git push                ← Envia para GitHub                │
│  git pull                ← Baixa do GitHub                  │
│                                                             │
└─────────────────────────────────────────────────────────────┘
```

---

## 🚀 **PRÓXIMOS PASSOS**

Agora que você sabe o básico, que tal aprender:

1. **Trabalhar com Branches** - Teste ideias sem mexer no main
2. **Pull Requests** - Sugira mudanças em projetos
3. **Git Flow** - Metodologia profissional de trabalho
4. **Rebase** - Reescreva histórico (cuidado!)

---

**Bons commits! 🎉**

*Guia criado durante aprendizado de Git com projeto SistemaDeCartaoPonto*
