# Payment Service Microservice

Um microserviço robusto e escalável de gestão de pagamentos construído com Spring Boot, projetado para ser utilizado como base em arquiteturas de microserviços. Este serviço fornece operações completas de CRUD (Create, Read, Update, Delete) com validação de dados, rastreamento de status de pagamentos e documentação automática via Swagger.

## 📋 Tabela de Conteúdos

- [Características](#características)
- [Pré-requisitos](#pré-requisitos)
- [Instalação e Configuração](#instalação-e-configuração)
- [Executar o Projeto](#executar-o-projeto)
- [Endpoints da API](#endpoints-da-api)
- [Estrutura do Projeto](#estrutura-do-projeto)
- [Tecnologias Utilizadas](#tecnologias-utilizadas)
- [Testes Unitários](#testes-unitários)
- [Docker e Containerização](#docker-e-containerização)

## ✨ Características

- ✅ **CRUD Completo**: Criar, ler, atualizar e deletar pagamentos
- 💳 **Gestão de Pagamentos**: Rastreamento de status (PENDING, COMPLETED, FAILED, REFUNDED)
- ✔️ **Validação Robusta**: Validações em todas as camadas com Jakarta Validation
- 📖 **Documentação Automática**: Swagger UI integrado para exploração da API
- 🐳 **Containerização**: Dockerfile multi-stage otimizado e docker-compose
- 🗄️ **Persistência**: JPA/Hibernate com PostgreSQL
- 🧪 **Testes Unitários**: Suite completa de testes com Mockito e padrão AAA
- 🏗️ **Arquitetura em Camadas**: Separação clara entre Controller, Service e Repository

## 🔧 Pré-requisitos

- **Java 21** ou superior
- **Maven 3.9.11** ou superior
- **Docker** e **Docker Compose**
- **PostgreSQL 17** (opcional)

## 🚀 Instalação e Configuração

### 1. Clone o Repositório

```bash
git clone <seu-repositorio-url>
cd payment-service
```

### 2. Variáveis de Ambiente

```env
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5435/db_payments
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=postgres
```

### 3. Instalar Dependências

```bash
mvn clean install
```

## ▶️ Executar o Projeto

### Com Docker Compose (Recomendado)

```bash
docker-compose up -d --build
```

Acesse:
- **Aplicação**: http://localhost:8083
- **Swagger UI**: http://localhost:8083/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8083/v3/api-docs

### Executar Localmente

```bash
# Terminal 1: PostgreSQL
docker run --name postgres-local \
  -e POSTGRES_DB=db_payments \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=postgres \
  -p 5435:5432 \
  postgres:17.9-alpine3.22

# Terminal 2: Aplicação
mvn spring-boot:run
```

## 📡 Endpoints da API

Todos os endpoints estão prefixados com `/v1/payments`.

### 1. Criar Pagamento

**POST** `/v1/payments`

```json
{
  "orderId": "550e8400-e29b-41d4-a716-446655440000",
  "amount": 99.99,
  "paymentMethod": "CREDIT_CARD"
}
```

### 2. Buscar Pagamento por ID

**GET** `/v1/payments/{id}`

### 3. Listar Todos os Pagamentos

**GET** `/v1/payments`

### 4. Atualizar Status do Pagamento

**PATCH** `/v1/payments/{id}`

```json
{
  "status": "COMPLETED"
}
```

**Status Transitions:**
- `PENDING` → `COMPLETED` ou `FAILED`
- `COMPLETED` → `REFUNDED`
- `FAILED`, `REFUNDED` → (final)

### 5. Deletar Pagamento

**DELETE** `/v1/payments/{id}`

## 📁 Estrutura do Projeto

```
payment-service/
├── src/
│   ├── main/
│   │   ├── java/com/dev/payment_service/
│   │   │   ├── PaymentServiceApplication.java
│   │   │   ├── controller/PaymentController.java
│   │   │   ├── DTO/
│   │   │   ├── entity/Payment.java
│   │   │   ├── enums/PaymentStatus.java
│   │   │   ├── repository/PaymentRepository.java
│   │   │   └── service/PaymentService.java
│   │   └── resources/application.yaml
│   └── test/java/...
├── Dockerfile
├── docker-compose.yaml
├── pom.xml
└── README.md
```

## 🛠️ Tecnologias Utilizadas

| Tecnologia | Versão |
|---|---|
| Java | 21 |
| Spring Boot | 4.0.5 |
| Spring Data JPA | Latest |
| PostgreSQL | 17.9 |
| Maven | 3.9.11+ |

## 🧪 Testes Unitários

**10 testes unitários** com cobertura completa:

```bash
mvn test
```

## 🐳 Docker

```bash
docker-compose up -d --build
docker-compose down
```

## 🤝 Contribuindo

Leia [CONTRIBUTING.md](CONTRIBUTING.md) para detalhes sobre padrões e contribuição.

