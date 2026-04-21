# Order Service Microservice

Um microserviço robusto e escalável de gestão de pedidos construído com Spring Boot, projetado para ser utilizado como base em arquiteturas de microserviços. Este serviço fornece operações completas de CRUD (Create, Read, Update, Delete) com validação de dados, rastreamento de status de pedidos e documentação automática via Swagger.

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

- ✅ **CRUD Completo**: Criar, ler, atualizar e deletar pedidos
- 📊 **Rastreamento de Status**: Gerenciamento de estados de pedidos (CREATED, CONFIRMED, SHIPPED, CANCELLED)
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
cd order-service
```

### 2. Configurar Variáveis de Ambiente

O serviço utiliza variáveis de ambiente para configuração:

```env
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5434/db_orders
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
  -e POSTGRES_DB=db_orders \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=postgres \
  -p 5434:5432 \
  postgres:17.9-alpine3.22
```

#### 2. Executar a Aplicação

```bash
mvn spring-boot:run
```

A aplicação será iniciada em `http://localhost:8082`

### Opção 2: Com Docker Compose (Recomendado)

```bash
# Construir e iniciar todos os serviços
docker-compose up --build

# Ou, em segundo plano
docker-compose up -d --build
```

Acesse:
- **Aplicação**: http://localhost:8082
- **Swagger UI**: http://localhost:8082/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8082/v3/api-docs

## 📡 Endpoints da API

Todos os endpoints estão prefixados com `/v1/orders` e retornam respostas em JSON.

### 1. Criar Pedido

**POST** `/v1/orders`

Cria um novo pedido no sistema.

**Request Body:**
```json
{
  "userId": "550e8400-e29b-41d4-a716-446655440000",
  "productId": "550e8400-e29b-41d4-a716-446655440001",
  "quantity": 2
}
```

**Validações:**
- `userId`: Obrigatório (UUID válido)
- `productId`: Obrigatório (UUID válido)
- `quantity`: Obrigatório, deve ser positivo

**Respostas:**
- `201 Created`: Pedido criado com sucesso
- `400 Bad Request`: Requisição inválida
- `500 Internal Server Error`: Erro no servidor

### 2. Buscar Pedido por ID

**GET** `/v1/orders/{id}`

Busca um pedido específico pelo seu UUID.

**Respostas:**
- `200 OK`: Pedido encontrado com sucesso
- `404 Not Found`: Pedido não encontrado

### 3. Listar Todos os Pedidos

**GET** `/v1/orders`

Retorna a lista completa de todos os pedidos cadastrados.

**Respostas:**
- `200 OK`: Lista de pedidos retornada com sucesso
- `404 Not Found`: Nenhum pedido encontrado

### 4. Atualizar Status do Pedido

**PATCH** `/v1/orders/{id}`

Atualiza o status de um pedido específico.

**Request Body:**
```json
{
  "status": "CONFIRMED"
}
```

**Status Válidos:**
- `CREATED` → pode transicionar para `CONFIRMED` ou `CANCELLED`
- `CONFIRMED` → pode transicionar para `SHIPPED`
- `SHIPPED` → final (sem transição)
- `CANCELLED` → final (sem transição)

**Respostas:**
- `200 OK`: Pedido atualizado com sucesso
- `400 Bad Request`: Transição de status inválida
- `404 Not Found`: Pedido não encontrado

### 5. Deletar Pedido

**DELETE** `/v1/orders/{id}`

Remove um pedido do sistema de forma permanente.

**Respostas:**
- `200 OK`: Pedido deletado com sucesso
- `404 Not Found`: Pedido não encontrado

## 📁 Estrutura do Projeto

```
order-service/
├── src/
│   ├── main/
│   │   ├── java/com/dev/order_service/
│   │   │   ├── OrderServiceApplication.java      # Classe principal
│   │   │   ├── controller/
│   │   │   │   └── OrderController.java          # Endpoints REST
│   │   │   ├── DTO/
│   │   │   │   ├── CreateOrderDTO.java
│   │   │   │   ├── ResponseOrderDTO.java
│   │   │   │   └── UpdateOrderDTO.java
│   │   │   ├── entity/
│   │   │   │   └── Order.java
│   │   │   ├── enums/
│   │   │   │   └── OrderStatus.java
│   │   │   ├── repository/
│   │   │   │   └── OrderRepository.java
│   │   │   └── service/
│   │   │       └── OrderService.java
│   │   └── resources/
│   │       └── application.yaml
│   └── test/
│       └── java/com/dev/order_service/
│           └── service/
│               └── OrderServiceTest.java
├── Dockerfile
├── docker-compose.yaml
├── pom.xml
└── README.md
```

## 🛠️ Tecnologias Utilizadas

| Tecnologia | Versão |
|---|---|
| **Java** | 21 |
| **Spring Boot** | 4.0.5 |
| **Spring Data JPA** | Latest |
| **PostgreSQL** | 17.9 |
| **Lombok** | Latest |
| **Maven** | 3.9.11+ |

## 🧪 Testes Unitários

Total de **10 testes unitários** com cobertura de todos os cenários de sucesso e falha.

```bash
# Executar testes
mvn test

# Apenas uma classe
mvn test -Dtest=OrderServiceTest
```

## 🐳 Docker

```bash
# Build
docker build -t order-service:latest .

# Compose
docker-compose up -d --build
```

## 🤝 Contribuindo

Leia [CONTRIBUTING.md](CONTRIBUTING.md) para detalhes sobre padrões e processo de contribuição.

