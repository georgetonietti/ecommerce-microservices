# Product Service Microservice

Um microserviço robusto e escalável de gestão de produtos construído com Spring Boot, projetado para ser utilizado como base em arquiteturas de microserviços. Este serviço fornece operações completas de CRUD (Create, Read, Update, Delete) com validação de dados e documentação automática via Swagger.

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

## ✨ Características

- ✅ **CRUD Completo**: Criar, ler, atualizar e deletar produtos
- ✔️ **Validação Robusta**: Validações em todas as camadas com Jakarta Validation
- 📖 **Documentação Automática**: Swagger UI integrado para exploração da API
- 🐳 **Containerização**: Dockerfile multi-stage otimizado e docker-compose para orquestração
- 🗄️ **Persistência**: JPA/Hibernate com PostgreSQL
- 🧪 **Testes Unitários**: Suite completa de testes com Mockito e padrão AAA
- 🏗️ **Arquitetura em Camadas**: Separação clara entre Controller, Service e Repository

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
cd product-service
```

### 2. Configurar Variáveis de Ambiente

O serviço utiliza variáveis de ambiente para configuração. Crie um arquivo `.env` ou configure as variáveis no seu ambiente:

```env
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5433/db_products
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
docker run --name postgres-local \
  -e POSTGRES_DB=db_products \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=postgres \
  -p 5433:5432 \
  postgres:17.9-alpine3.22
```

#### 2. Executar a Aplicação

```bash
mvn spring-boot:run
```

A aplicação será iniciada em `http://localhost:8081`

### Opção 2: Com Docker Compose (Recomendado)

```bash
# Construir e iniciar todos os serviços
docker-compose up --build

# Ou, em segundo plano
docker-compose up -d --build
```

Acesse:
- **Aplicação**: http://localhost:8081
- **Swagger UI**: http://localhost:8081/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8081/v3/api-docs

### Parar os Serviços

```bash
docker-compose down

# Remover volumes (limpar dados)
docker-compose down -v
```

## 📡 Endpoints da API

Todos os endpoints estão prefixados com `/v1/products` e retornam respostas em JSON.

### 1. Criar Produto

**POST** `/v1/products`

Cria um novo produto no sistema.

**Request Body:**
```json
{
  "name": "Notebook Dell",
  "description": "Notebook com processador Intel i7",
  "price": 3500.00,
  "quantity": 15
}
```

**Validações:**
- `name`: Obrigatório, não pode ser vazio
- `price`: Obrigatório, deve ser positivo
- `quantity`: Obrigatório, deve ser positivo

**Respostas:**
- `201 Created`: Produto criado com sucesso
- `400 Bad Request`: Requisição inválida
- `500 Internal Server Error`: Erro no servidor

### 2. Buscar Produto por ID

**GET** `/v1/products/{id}`

Busca um produto específico pelo seu UUID.

**Parâmetros:**
- `id` (path): UUID do produto

**Respostas:**
- `200 OK`: Produto encontrado com sucesso
- `404 Not Found`: Produto não encontrado
- `500 Internal Server Error`: Erro no servidor

### 3. Listar Todos os Produtos

**GET** `/v1/products`

Retorna a lista completa de todos os produtos cadastrados.

**Respostas:**
- `200 OK`: Lista de produtos retornada com sucesso
- `404 Not Found`: Nenhum produto encontrado
- `500 Internal Server Error`: Erro no servidor

### 4. Atualizar Produto

**PATCH** `/v1/products/{id}`

Atualiza dados de um produto específico (nome, descrição, preço e/ou quantidade). Pelo menos um campo deve ser informado.

**Parâmetros:**
- `id` (path): UUID do produto

**Request Body:**
```json
{
  "name": "Notebook Dell Updated",
  "price": 3200.00
}
```

**Respostas:**
- `200 OK`: Produto atualizado com sucesso
- `400 Bad Request`: Requisição inválida ou nenhum campo para atualizar
- `404 Not Found`: Produto não encontrado
- `500 Internal Server Error`: Erro no servidor

### 5. Deletar Produto

**DELETE** `/v1/products/{id}`

Remove um produto do sistema de forma permanente.

**Parâmetros:**
- `id` (path): UUID do produto

**Respostas:**
- `200 OK`: Produto deletado com sucesso
- `404 Not Found`: Produto não encontrado
- `500 Internal Server Error`: Erro no servidor

## 📁 Estrutura do Projeto

```
product-service/
├── src/
│   ├── main/
│   │   ├── java/com/dev/product_service/
│   │   │   ├── ProductServiceApplication.java        # Classe principal da aplicação
│   │   │   ├── controller/
│   │   │   │   └── ProductController.java            # Endpoints da API REST
│   │   │   ├── DTO/
│   │   │   │   ├── CreateProductDTO.java             # DTO para criação de produto
│   │   │   │   ├── ResponseProductDTO.java           # DTO para resposta de produto
│   │   │   │   └── UpdateProductDTO.java             # DTO para atualização de produto
│   │   │   ├── entity/
│   │   │   │   └── Product.java                      # Entidade JPA do produto
│   │   │   ├── repository/
│   │   │   │   └── ProductRepository.java            # Interface de acesso a dados
│   │   │   └── service/
│   │   │       └── ProductService.java               # Lógica de negócio
│   │   └── resources/
│   │       ├── application.yaml                      # Configurações da aplicação
│   │       ├── static/                               # Arquivos estáticos
│   │       └── templates/                            # Templates (se necessário)
│   └── test/
│       └── java/com/dev/product_service/
│           └── service/
│               └── ProductServiceTest.java           # Testes unitários com padrão AAA
├── Dockerfile                                         # Imagem Docker multi-stage
├── docker-compose.yaml                               # Orquestração de containers
├── pom.xml                                           # Arquivo de dependências Maven
└── README.md                                         # Este arquivo
```

## 🛠️ Tecnologias Utilizadas

| Tecnologia | Versão | Propósito |
|---|---|---|
| **Java** | 21 | Linguagem de programação |
| **Spring Boot** | 4.0.5 | Framework web e IoC |
| **Spring Data JPA** | Latest | ORM e acesso a dados |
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

O banco de dados é criado automaticamente pelo Hibernate. A tabela `products` possui a seguinte estrutura:

```sql
CREATE TABLE products (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(255) NOT NULL,
    description VARCHAR(255),
    price DECIMAL(10, 2) NOT NULL,
    quantity INTEGER NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### Variáveis de Ambiente

A configuração do banco de dados utiliza as seguintes variáveis:

- `SPRING_DATASOURCE_URL`: URL de conexão (padrão: `jdbc:postgresql://localhost:5433/db_products`)
- `SPRING_DATASOURCE_USERNAME`: Usuário do banco (padrão: `postgres`)
- `SPRING_DATASOURCE_PASSWORD`: Senha do banco (padrão: `postgres`)

## 🧪 Testes Unitários

Os testes foram desenvolvidos seguindo o padrão **AAA (Arrange, Act, Assert)** e cobrem todos os cenários de sucesso e falha.

### Executar Testes

```bash
# Executar todos os testes
mvn test

# Executar apenas uma classe de testes
mvn test -Dtest=ProductServiceTest
```

### Cobertura de Testes

Testes inclusos:

#### **CreateProduct**
- ✅ Criar produto com sucesso
- ✅ Lançar exceção quando criação falha

#### **GetProductById**
- ✅ Buscar produto por ID com sucesso
- ✅ Lançar exceção quando produto não existe

#### **GetAllProducts**
- ✅ Obter lista de produtos com sucesso
- ✅ Lançar exceção quando nenhum produto existe

#### **UpdateProduct**
- ✅ Atualizar nome com sucesso
- ✅ Atualizar preço com sucesso
- ✅ Atualizar quantidade com sucesso
- ✅ Atualizar múltiplos campos simultaneamente
- ✅ Lançar exceção quando produto não existe

#### **DeleteProduct**
- ✅ Deletar produto com sucesso
- ✅ Lançar exceção quando produto não existe

**Total de Testes**: 14 testes unitários

## 🐳 Docker e Containerização

### Build da Imagem

```bash
docker build -t product-service:latest .
```

### Executar Container Isoladamente

```bash
docker run -p 8081:8081 \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://host.docker.internal:5433/db_products \
  -e SPRING_DATASOURCE_USERNAME=postgres \
  -e SPRING_DATASOURCE_PASSWORD=postgres \
  product-service:latest
```

### Docker Compose

```bash
docker-compose up -d --build
```

## 🤝 Contribuindo

Por favor, leia [CONTRIBUTING.md](CONTRIBUTING.md) para detalhes sobre nosso código de conduta e processo de submissão de pull requests.

## 📄 Licença

Este projeto está licenciado sob a Licença MIT - veja o arquivo [LICENSE](LICENSE) para detalhes.

