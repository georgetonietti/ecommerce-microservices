# 👥 User Service Microservice

Um microserviço robusto e escalável de gestão de usuários construído com Spring Boot, projetado para ser utilizado como base em arquiteturas de microserviços. Este serviço fornece operações completas de CRUD (Create, Read, Update, Delete) com validação de dados, criptografia de senhas e documentação automática via Swagger.

## 📋 Tabela de Conteúdos

- [Características](#características)
- [Pré-requisitos](#pré-requisitos)
- [Instalação e Configuração](#instalação-e-configuração)
- [Executar o Projeto](#executar-o-projeto)
- [Endpoints da API](#endpoints-da-api)
- [Estrutura do Projeto](#estrutura-do-projeto)
- [Tecnologias Utilizadas](#tecnologias-utilizadas)
- [Configuração do Banco de Dados](#configuração-do-banco-de-dados)
- [Testes Unitários](#testes-unitários)
- [Docker e Containerização](#docker-e-containerização)
- [Contribuindo](#contribuindo)
- [Licença](#licença)

## ✨ Características

- ✅ **CRUD Completo**: Criar, ler, atualizar e deletar usuários
- 🔐 **Segurança**: Criptografia de senhas com BCrypt
- ✔️ **Validação Robusta**: Validações em todas as camadas com Jakarta Validation
- 📖 **Documentação Automática**: Swagger UI integrado para exploração da API
- 🐳 **Containerização**: Dockerfile multi-stage otimizado e docker-compose para orquestração
- 🗄️ **Persistência**: JPA/Hibernate com PostgreSQL
- 🧪 **Testes Unitários**: Suite completa de testes com Mockito e padrão AAA
- 🏗️ **Arquitetura em Camadas**: Separação clara entre Controller, Service e Repository
- 📊 **Logs Formatados**: Formatação SQL e logs estruturados

## 🔧 Pré-requisitos

Antes de começar, certifique-se de que você possui os seguintes itens instalados:

- **Java 21** ou superior
- **Maven 3.9.11** ou superior
- **Docker** e **Docker Compose** (para execução containerizada)
- **PostgreSQL 17** (opcional, se não utilizar Docker)
- **Git**

## 🚀 Instalação e Configuração

### 1. Clone o Repositório

```bash
git clone <seu-repositorio-url>
cd user-service
```

### 2. Configurar Variáveis de Ambiente

O serviço utiliza variáveis de ambiente para configuração. Crie um arquivo `.env` ou configure as variáveis no seu ambiente:

```env
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/db_users
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=postgres
```

### 3. Instalar Dependências

```bash
mvn clean install
```

## ▶️ Executar o Projeto

### Opção 1: Sem Docker (Desenvolvimento Local)

#### 1. Iniciar o PostgreSQL

```bash
# Utilizando Docker apenas para o banco de dados
docker run --name postgres-local \
  -e POSTGRES_DB=db_users \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=postgres \
  -p 5432:5432 \
  postgres:17.9-alpine3.22
```

#### 2. Executar a Aplicação

```bash
mvn spring-boot:run
```

A aplicação será iniciada em `http://localhost:8080`

### Opção 2: Com Docker Compose (Recomendado)

```bash
# Construir e iniciar todos os serviços
docker-compose up --build

# Ou, em segundo plano
docker-compose up -d --build
```

Acesse:
- **Aplicação**: http://localhost:8080
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/v3/api-docs

### Parar os Serviços

```bash
docker-compose down

# Remover volumes (limpar dados)
docker-compose down -v
```

## 📡 Endpoints da API

Todos os endpoints estão prefixados com `/v1/users` e retornam respostas em JSON.

### 1. Criar Usuário

**POST** `/v1/users`

Cria um novo usuário no sistema.

**Request Body:**
```json
{
  "name": "João Silva",
  "email": "joao@example.com",
  "password": "senha123"
}
```

**Validações:**
- `name`: Obrigatório, não pode ser vazio
- `email`: Obrigatório, deve ser um email válido
- `password`: Obrigatório, não pode ser vazio

**Respostas:**
- `201 Created`: Usuário criado com sucesso
- `400 Bad Request`: Requisição inválida ou email duplicado
- `500 Internal Server Error`: Erro no servidor

**Exemplo:**
```bash
curl -X POST http://localhost:8080/v1/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "João Silva",
    "email": "joao@example.com",
    "password": "senha123"
  }'
```

---

### 2. Buscar Usuário por ID

**GET** `/v1/users/{id}`

Busca um usuário específico pelo seu UUID.

**Parâmetros:**
- `id` (path): UUID do usuário

**Respostas:**
- `200 OK`: Usuário encontrado com sucesso
```json
{
  "id": "550e8400-e29b-41d4-a716-446655440000",
  "name": "João Silva",
  "email": "joao@example.com"
}
```
- `404 Not Found`: Usuário não encontrado
- `500 Internal Server Error`: Erro no servidor

**Exemplo:**
```bash
curl http://localhost:8080/v1/users/550e8400-e29b-41d4-a716-446655440000
```

---

### 3. Listar Todos os Usuários

**GET** `/v1/users`

Retorna a lista completa de todos os usuários cadastrados.

**Respostas:**
- `200 OK`: Lista de usuários retornada com sucesso
```json
[
  {
    "id": "550e8400-e29b-41d4-a716-446655440000",
    "name": "João Silva",
    "email": "joao@example.com"
  },
  {
    "id": "550e8400-e29b-41d4-a716-446655440001",
    "name": "Maria Santos",
    "email": "maria@example.com"
  }
]
```
- `404 Not Found`: Nenhum usuário encontrado
- `500 Internal Server Error`: Erro no servidor

**Exemplo:**
```bash
curl http://localhost:8080/v1/users
```

---

### 4. Atualizar Usuário

**PATCH** `/v1/users/{id}`

Atualiza dados de um usuário específico (nome e/ou email). Pelo menos um campo deve ser informado.

**Parâmetros:**
- `id` (path): UUID do usuário

**Request Body:**
```json
{
  "name": "João Silva Updated",
  "email": "joao.updated@example.com"
}
```

**Validações:**
- Pelo menos um campo (`name` ou `email`) deve ser informado
- `email`: Deve ser um email válido (se informado)

**Respostas:**
- `200 OK`: Usuário atualizado com sucesso
```json
{
  "id": "550e8400-e29b-41d4-a716-446655440000",
  "name": "João Silva Updated",
  "email": "joao.updated@example.com"
}
```
- `400 Bad Request`: Requisição inválida ou nenhum campo para atualizar
- `404 Not Found`: Usuário não encontrado
- `500 Internal Server Error`: Erro no servidor

**Exemplo:**
```bash
curl -X PATCH http://localhost:8080/v1/users/550e8400-e29b-41d4-a716-446655440000 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "João Silva Updated"
  }'
```

---

### 5. Deletar Usuário

**DELETE** `/v1/users/{id}`

Remove um usuário do sistema de forma permanente.

**Parâmetros:**
- `id` (path): UUID do usuário

**Respostas:**
- `200 OK`: Usuário deletado com sucesso
- `404 Not Found`: Usuário não encontrado
- `500 Internal Server Error`: Erro no servidor

**Exemplo:**
```bash
curl -X DELETE http://localhost:8080/v1/users/550e8400-e29b-41d4-a716-446655440000
```

---

## 📁 Estrutura do Projeto

```
user-service/
├── src/
│   ├── main/
│   │   ├── java/com/dev/user_service/
│   │   │   ├── UserServiceApplication.java        # Classe principal da aplicação
│   │   │   ├── config/
│   │   │   │   └── EncryptConfig.java             # Configuração de criptografia BCrypt
│   │   │   ├── controller/
│   │   │   │   └── UserController.java            # Endpoints da API REST
│   │   │   ├── DTO/
│   │   │   │   ├── CreateUserDTO.java             # DTO para criação de usuário
│   │   │   │   ├── ResponseUserDTO.java           # DTO para resposta de usuário
│   │   │   │   └── UpdateUserDTO.java             # DTO para atualização de usuário
│   │   │   ├── entity/
│   │   │   │   └── User.java                      # Entidade JPA do usuário
│   │   │   ├── repository/
│   │   │   │   └── UserRepository.java            # Interface de acesso a dados
│   │   │   └── service/
│   │   │       └── UserService.java               # Lógica de negócio
│   │   └── resources/
│   │       ├── application.yaml                   # Configurações da aplicação
│   │       ├── static/                            # Arquivos estáticos
│   │       └── templates/                         # Templates (se necessário)
│   └── test/
│       └── java/com/dev/user_service/
│           ├── UserServiceApplicationTests.java   # Testes de integração
│           └── service/
│               └── UserServiceTest.java           # Testes unitários com padrão AAA
├── Dockerfile                                      # Imagem Docker multi-stage
├── docker-compose.yaml                            # Orquestração de containers
├── pom.xml                                        # Arquivo de dependências Maven
└── README.md                                      # Este arquivo
```

## 🛠️ Tecnologias Utilizadas

| Tecnologia | Versão | Propósito |
|---|---|---|
| **Java** | 21 | Linguagem de programação |
| **Spring Boot** | 4.0.5 | Framework web e IoC |
| **Spring Data JPA** | Latest | ORM e acesso a dados |
| **Spring Security Crypto** | Latest | Criptografia BCrypt |
| **Spring Validation** | Latest | Validação de dados |
| **PostgreSQL** | 17.9 | Banco de dados relacional |
| **Lombok** | Latest | Redução de boilerplate |
| **Springdoc OpenAPI** | 3.0.2 | Swagger/OpenAPI |
| **Maven** | 3.9.11+ | Gerenciador de dependências |
| **JUnit 5** | Latest | Framework de testes |
| **Mockito** | Latest | Mock objects para testes |
| **Docker** | Latest | Containerização |

## 🗄️ Configuração do Banco de Dados

### Schema do Banco

O banco de dados é criado automaticamente pelo Hibernate. A tabela `users` possui a seguinte estrutura:

```sql
CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### Variáveis de Ambiente

A configuração do banco de dados utiliza as seguintes variáveis:

- `SPRING_DATASOURCE_URL`: URL de conexão (padrão: `jdbc:postgresql://localhost:5432/db_users`)
- `SPRING_DATASOURCE_USERNAME`: Usuário do banco (padrão: `postgres`)
- `SPRING_DATASOURCE_PASSWORD`: Senha do banco (padrão: `postgres`)

### Migrations

O serviço utiliza Hibernate com `ddl-auto: update` para manter o schema sincronizado automaticamente.

## 🧪 Testes Unitários

Os testes foram desenvolvidos seguindo o padrão **AAA (Arrange, Act, Assert)** e cobrem todos os cenários de sucesso e falha.

### Executar Testes

```bash
# Executar todos os testes
mvn test

# Executar testes com cobertura
mvn clean test jacoco:report

# Executar apenas uma classe de testes
mvn test -Dtest=UserServiceTest
```

### Cobertura de Testes

Testes inclusos:

#### **CreateUser**
- ✅ Criar usuário com sucesso
- ✅ Lançar exceção quando email já existe

#### **GetUserById**
- ✅ Buscar usuário por ID com sucesso
- ✅ Lançar exceção quando usuário não existe

#### **GetAllUsers**
- ✅ Obter lista de usuários com sucesso
- ✅ Lançar exceção quando nenhum usuário existe

#### **UpdateUser**
- ✅ Atualizar nome com sucesso
- ✅ Atualizar email com sucesso
- ✅ Atualizar nome e email simultaneamente
- ✅ Lançar exceção quando usuário não existe

#### **DeleteUser**
- ✅ Deletar usuário com sucesso
- ✅ Lançar exceção quando usuário não existe

**Total de Testes**: 13 testes unitários

### Exemplo de Teste (Padrão AAA)

```java
@Test
@DisplayName("Should create a user successfully")
void shouldCreateUserSuccessfully() {
    // Arrange
    CreateUserDTO createUserDTO = new CreateUserDTO(
        "Test User",
        "test@email.com",
        "password123"
    );
    
    // Act
    userService.createUser(createUserDTO);
    
    // Assert
    verify(userRepository, times(1)).save(any());
}
```

## 🐳 Docker e Containerização

### Build da Imagem

A imagem Docker é construída com otimizações de multi-stage para reduzir o tamanho final:

```bash
# Build manual
docker build -t user-service:latest .

# Verificar imagem criada
docker images | grep user-service
```

### Executar Container Isoladamente

```bash
# Com banco de dados PostgreSQL rodando localmente
docker run -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://host.docker.internal:5432/db_users \
  -e SPRING_DATASOURCE_USERNAME=postgres \
  -e SPRING_DATASOURCE_PASSWORD=postgres \
  user-service:latest
```

### Docker Compose

O arquivo `docker-compose.yaml` orquestra dois serviços:

- **db**: Banco de dados PostgreSQL 17.9
- **user-service**: Aplicação Spring Boot

**Iniciar:**
```bash
docker-compose up -d --build
```

**Ver logs:**
```bash
docker-compose logs -f user-service
docker-compose logs -f db
```

**Parar:**
```bash
docker-compose down
```

## 🚀 Deploy

### Verificar Saúde da Aplicação

```bash
curl http://localhost:8080/actuator/health
```

### Acessar Swagger UI

```
http://localhost:8080/swagger-ui.html
```

### Acessar JSON de Documentação

```
http://localhost:8080/v3/api-docs
```

## 🤝 Contribuindo

Contribuições são bem-vindas! Para contribuir:

1. Faça um fork do repositório
2. Crie uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. Push para a branch (`git push origin feature/AmazingFeature`)
5. Abra um Pull Request

## 📝 Boas Práticas

Este projeto segue as seguintes boas práticas:

- ✅ **Arquitetura em Camadas**: Controller → Service → Repository
- ✅ **Separação de Responsabilidades**: Cada classe tem um propósito único
- ✅ **DTOs**: Uso de Data Transfer Objects para API e validação
- ✅ **Validação**: Validações em DTOs com Jakarta Validation
- ✅ **Tratamento de Exceções**: Exceções significativas e apropriadas
- ✅ **Logging**: Logs estruturados com formatação SQL
- ✅ **Testes**: Cobertura abrangente com testes unitários
- ✅ **Documentação**: Swagger/OpenAPI integrado
- ✅ **Imutabilidade**: DTOs como records (Java 21)
- ✅ **Injeção de Dependência**: IoC container do Spring

## 📄 Licença

Este projeto está licenciado sob a MIT License - veja o arquivo [LICENSE](LICENSE) para detalhes.

## 👤 Autor

**George Lucas**  
- GitHub: [@george-lucas](https://github.com/george-lucas)

## 📞 Suporte

Se encontrar problemas ou tiver dúvidas, abra uma issue no repositório.

---

**Última atualização**: Abril de 2026


