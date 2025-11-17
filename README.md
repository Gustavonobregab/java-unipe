# Catálogo de Livros, Séries e Filmes

Aplicação web CRUD completa para gerenciamento de catálogo de mídias, desenvolvida com Java, JSP, Servlets e JDBC.

## 📋 Sobre o Projeto

Sistema web desenvolvido como projeto acadêmico para gerenciar um catálogo de livros, séries e filmes. Implementa todas as operações CRUD (Create, Read, Update, Delete) e funcionalidade de busca.

## 🛠️ Tecnologias Utilizadas

- **Java 11**
- **JSP (JavaServer Pages)**
- **Servlets**
- **JDBC** (Java Database Connectivity)
- **MySQL** ou **PostgreSQL**
- **JSTL** (JavaServer Pages Standard Tag Library)
- **Maven** (Gerenciamento de dependências)
- **HTML5** e **CSS3**

## 📁 Estrutura do Projeto

```
java-unipe/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── unipe/
│       │           └── catalogo/
│       │               ├── model/
│       │               │   └── ItemMidia.java
│       │               ├── dao/
│       │               │   └── ItemMidiaDAO.java
│       │               ├── util/
│       │               │   └── FabricaDeConexoes.java
│       │               └── servlet/
│       │                   ├── CadastrarItemServlet.java
│       │                   ├── ListarItensServlet.java
│       │                   ├── EditarItemServlet.java
│       │                   ├── ExcluirItemServlet.java
│       │                   ├── BuscarItemServlet.java
│       │                   └── DetalhesItemServlet.java
│       └── webapp/
│           ├── WEB-INF/
│           │   └── web.xml
│           ├── css/
│           │   └── style.css
│           ├── index.jsp
│           ├── listarItens.jsp
│           ├── cadastroItem.jsp
│           ├── editarItem.jsp
│           ├── detalhesItem.jsp
│           └── resultadoBusca.jsp
├── database/
│   └── script.sql
├── pom.xml
└── README.md
```

## 🗄️ Banco de Dados

### Estrutura da Tabela

A tabela `item_midia` possui os seguintes campos:

- `id` (INT, PK, AUTO_INCREMENT)
- `titulo` (VARCHAR(255), NOT NULL)
- `autor_diretor` (VARCHAR(255), NOT NULL)
- `ano_lancamento` (INT, NOT NULL)
- `genero` (VARCHAR(100), NOT NULL)
- `sinopse` (TEXT)
- `tipo_midia` (VARCHAR(20), NOT NULL) - Valores: 'Livro', 'Filme', 'Série'
- `data_cadastro` (TIMESTAMP, DEFAULT CURRENT_TIMESTAMP)

## ⚙️ Configuração do Ambiente

### Pré-requisitos

- Java JDK 11 ou superior
- Maven 3.6 ou superior
- MySQL 8.0+ ou PostgreSQL 12+
- Servidor de aplicação (Tomcat 9.0+ ou similar)

### Variáveis de Ambiente

O projeto utiliza variáveis de ambiente para configuração do banco de dados. Configure as seguintes variáveis:

```bash
export DB_HOST=localhost
export DB_PORT=3306
export DB_NAME=catalogo_midia
export DB_USER=root
export DB_PASSWORD=sua_senha
export DB_TYPE=mysql
```

**Para PostgreSQL:**
```bash
export DB_HOST=localhost
export DB_PORT=5432
export DB_NAME=catalogo_midia
export DB_USER=postgres
export DB_PASSWORD=sua_senha
export DB_TYPE=postgresql
```

**Windows (PowerShell):**
```powershell
$env:DB_HOST="localhost"
$env:DB_PORT="3306"
$env:DB_NAME="catalogo_midia"
$env:DB_USER="root"
$env:DB_PASSWORD="sua_senha"
$env:DB_TYPE="mysql"
```

**Windows (CMD):**
```cmd
set DB_HOST=localhost
set DB_PORT=3306
set DB_NAME=catalogo_midia
set DB_USER=root
set DB_PASSWORD=sua_senha
set DB_TYPE=mysql
```

Se as variáveis de ambiente não forem configuradas, o sistema utilizará os valores padrão:
- DB_HOST: localhost
- DB_PORT: 3306 (MySQL) ou 5432 (PostgreSQL)
- DB_NAME: catalogo_midia
- DB_USER: root
- DB_PASSWORD: root
- DB_TYPE: mysql

## 🚀 Como Executar

### 1. Clone o repositório

```bash
git clone <url-do-repositorio>
cd java-unipe
```

### 2. Configure o banco de dados

Execute o script SQL para criar o banco e a tabela:

```bash
mysql -u root -p < database/script.sql
```

Ou para PostgreSQL:

```bash
psql -U postgres -f database/script.sql
```

### 3. Configure as variáveis de ambiente

Configure as variáveis de ambiente conforme mostrado acima.

### 4. Compile o projeto

```bash
mvn clean compile
```

### 5. Empacote o projeto

```bash
mvn clean package
```

Isso gerará um arquivo WAR em `target/catalogo-midia-1.0.0.war`

### 6. Deploy no servidor

#### Tomcat

1. Copie o arquivo WAR para a pasta `webapps` do Tomcat:
```bash
cp target/catalogo-midia-1.0.0.war $CATALINA_HOME/webapps/
```

2. Inicie o Tomcat:
```bash
$CATALINA_HOME/bin/startup.sh
```

3. Acesse a aplicação:
```
http://localhost:8080/catalogo-midia-1.0.0/
```

#### Eclipse/IntelliJ

1. Importe o projeto como projeto Maven
2. Configure o servidor (Tomcat)
3. Execute o projeto como "Run on Server"

## 📝 Funcionalidades

### CRUD Completo

- ✅ **Criar**: Cadastrar novos itens (livros, filmes ou séries)
- ✅ **Ler**: Listar todos os itens cadastrados
- ✅ **Visualizar**: Ver detalhes completos de um item
- ✅ **Editar**: Atualizar informações de um item existente
- ✅ **Excluir**: Remover itens do catálogo

### Busca

- Pesquisa por título
- Pesquisa por autor/diretor
- Busca parcial (LIKE)

### Validações

- Campos obrigatórios
- Validação de ano (1000-9999)
- Validação de tipo de mídia
- Proteção contra SQL Injection (PreparedStatement)

## 🔒 Segurança

- Uso de `PreparedStatement` em todas as consultas SQL
- Validação de dados no servidor
- Tratamento de exceções com try/catch
- Sanitização de entrada do usuário

## 📊 Diagramas

### Diagrama de Classes

```
┌─────────────────┐
│   ItemMidia     │
├─────────────────┤
│ - id: Integer   │
│ - titulo: String│
│ - autorDiretor  │
│ - anoLancamento │
│ - genero        │
│ - sinopse       │
│ - tipoMidia     │
└─────────────────┘
         ▲
         │
         │
┌─────────────────┐
│  ItemMidiaDAO   │
├─────────────────┤
│ + inserir()     │
│ + atualizar()   │
│ + excluir()     │
│ + buscarPorId() │
│ + listarTodos() │
│ + buscarPor...() │
└─────────────────┘
         │
         │ usa
         ▼
┌─────────────────┐
│FabricaDeConexoes│
├─────────────────┤
│ + obterConexao()│
└─────────────────┘
```

### Casos de Uso

1. **Cadastrar Item**: Usuário cadastra novo item no catálogo
2. **Listar Itens**: Usuário visualiza todos os itens cadastrados
3. **Visualizar Detalhes**: Usuário vê informações completas de um item
4. **Editar Item**: Usuário atualiza informações de um item
5. **Excluir Item**: Usuário remove um item do catálogo
6. **Buscar Item**: Usuário pesquisa itens por título ou autor/diretor

## 🧪 Testando a Aplicação

1. Acesse a página inicial: `http://localhost:8080/catalogo-midia-1.0.0/`
2. Clique em "Cadastrar Novo Item"
3. Preencha o formulário e salve
4. Verifique se o item aparece na lista
5. Teste a edição e exclusão
6. Teste a busca por título ou autor

## 📦 Dependências Maven

- `javax.servlet:javax.servlet-api:4.0.1` (provided)
- `javax.servlet.jsp:javax.servlet.jsp-api:2.3.3` (provided)
- `javax.servlet:jstl:1.2`
- `mysql:mysql-connector-java:8.0.33`

## 🐛 Solução de Problemas

### Erro de conexão com banco de dados

- Verifique se o MySQL/PostgreSQL está rodando
- Confirme as credenciais nas variáveis de ambiente
- Verifique se o banco de dados foi criado

### Erro 404 nas páginas

- Verifique se o WAR foi deployado corretamente
- Confirme o contexto da aplicação na URL

### Erro de compilação

- Verifique se o Java 11+ está instalado
- Execute `mvn clean install` para baixar dependências

## 👥 Autor

Desenvolvido como projeto acadêmico para a UNIPE.

## 📄 Licença

Este projeto é de uso acadêmico.

## 🔄 Versão

1.0.0

