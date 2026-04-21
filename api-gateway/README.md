# API Gateway 🚀

Um API Gateway robusto e escalável desenvolvido com **Spring Cloud Gateway** para gerenciar e rotear requisições em uma arquitetura de microserviços de e-commerce.

## 📋 Visão Geral

O API Gateway é o ponto de entrada único para todas as requisições de clientes, responsável por:

- **Roteamento inteligente** de requisições para os microserviços apropriados
- **Autenticação e autorização** via JWT (JSON Web Tokens)
- **Filtragem de prefixos** nas URLs para simplificar o acesso aos serviços
- **Balanceamento de carga** e gerenciamento de conexões

## 🛠️ Stack Tecnológico

- **Java 21**: Linguagem de programação
- **Spring Boot 4.0.5**: Framework para desenvolvimento rápido
- **Spring Cloud Gateway 2025.1.1**: Gateway para roteamento de requisições
- **JWT (jjwt 0.12.5)**: Autenticação tokenizada
- **Lombok**: Redução de código boilerplate
- **Maven**: Gerenciador de dependências e build

## 🏗️ Arquitetura

### Serviços Integrados

O gateway roteia requisições para os seguintes microserviços:

| Rota | Serviço | Variável de Ambiente |
|------|---------|----------------------|
| `/api/v1/auth/**` | Autenticação | `AUTH_SERVICE_URL` |
| `/api/v1/users/**` | Usuários | `USER_SERVICE_URL` |
| `/api/v1/products/**` | Produtos | `PRODUCT_SERVICE_URL` |
| `/api/v1/orders/**` | Pedidos | `ORDER_SERVICE_URL` |
| `/api/v1/payments/**` | Pagamentos | `PAYMENT_SERVICE_URL` |

### Componentes Principais

- **ApiGatewayApplication**: Classe principal da aplicação
- **JwtValidator**: Valida tokens JWT
- **JwtFilter**: Filtro customizado para processamento de JWT

## 🚀 Como Iniciar

### Pré-requisitos

- Java 21 ou superior
- Maven 3.8.1+
- Microserviços rodando nos endereços configurados

### Instalação

1. Clone o repositório:
```bash
git clone <repository-url>
cd api-gateway
```

2. Configure as variáveis de ambiente necessárias:
```bash
export AUTH_SERVICE_URL=http://localhost:8001
export USER_SERVICE_URL=http://localhost:8002
export PRODUCT_SERVICE_URL=http://localhost:8003
export ORDER_SERVICE_URL=http://localhost:8004
export PAYMENT_SERVICE_URL=http://localhost:8005
```

3. Build e execute a aplicação:
```bash
mvn clean install
mvn spring-boot:run
```

Ou com o wrapper Maven:
```bash
./mvnw clean install
./mvnw spring-boot:run
```

A aplicação iniciará na porta **8080** por padrão.

## 🐳 Docker

### Build da imagem Docker

```bash
docker build -t api-gateway:latest .
```

### Executar container

```bash
docker run -p 8080:8080 \
  -e AUTH_SERVICE_URL=http://host.docker.internal:8001 \
  -e USER_SERVICE_URL=http://host.docker.internal:8002 \
  -e PRODUCT_SERVICE_URL=http://host.docker.internal:8003 \
  -e ORDER_SERVICE_URL=http://host.docker.internal:8004 \
  -e PAYMENT_SERVICE_URL=http://host.docker.internal:8005 \
  api-gateway:latest
```

## 📝 Configuração

### application.yaml

```yaml
server:
  port: 8080

spring:
  application:
    name: api-gateway
```

### Variáveis de Ambiente

Todas as URLs dos microserviços devem ser configuradas através de variáveis de ambiente:

| Variável | Descrição | Exemplo |
|----------|-----------|---------|
| `AUTH_SERVICE_URL` | URL do serviço de autenticação | `http://auth-service:8001` |
| `USER_SERVICE_URL` | URL do serviço de usuários | `http://user-service:8002` |
| `PRODUCT_SERVICE_URL` | URL do serviço de produtos | `http://product-service:8003` |
| `ORDER_SERVICE_URL` | URL do serviço de pedidos | `http://order-service:8004` |
| `PAYMENT_SERVICE_URL` | URL do serviço de pagamentos | `http://payment-service:8005` |

## 🔐 Segurança

### JWT Authentication

O gateway implementa validação de JWT através do filtro customizado `JwtFilter`:

1. **Recebimento**: Token JWT nos headers da requisição
2. **Validação**: Verificação de assinatura e validade do token
3. **Autorização**: Permissão ou bloqueio da requisição baseado no token

### Endpoints Públicos

Alguns endpoints podem ser configurados como públicos (ex: `/api/v1/auth/login`).

## 🧪 Testes

Execute os testes unitários:

```bash
mvn test
```

Ou com o wrapper:
```bash
./mvnw test
```

## 📚 Estrutura do Projeto

```
api-gateway/
├── src/
│   ├── main/
│   │   ├── java/com/dev/api_gateway/
│   │   │   ├── ApiGatewayApplication.java     # Classe principal
│   │   │   └── security/
│   │   │       ├── JwtFilter.java             # Filtro JWT
│   │   │       └── JwtValidator.java          # Validador JWT
│   │   └── resources/
│   │       └── application.yaml               # Configuração
│   └── test/java/...                          # Testes
├── pom.xml                                     # Dependências Maven
├── Dockerfile                                  # Build do container
└── README.md                                   # Este arquivo
```

## 🔄 Fluxo de Requisições

```
Cliente
   ↓
[API Gateway - Porta 8080]
   ↓
[JwtFilter - Validação de Token]
   ↓
[RouteLocator - Roteamento]
   ↓
[Microserviço Apropriado]
   ↓
Resposta
```

## 📊 Métricas e Monitoramento

Para adicionar monitoramento e métricas (recomendado para produção):

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-actuator</artifactId>
</dependency>
```

Endpoints disponíveis em: `http://localhost:8080/actuator`

## 🤝 Contribuindo

1. Faça um fork do projeto
2. Crie uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. Push para a branch (`git push origin feature/AmazingFeature`)
5. Abra um Pull Request

## 📄 Licença

Este projeto está sob licença MIT. Veja o arquivo LICENSE para detalhes.

## 📧 Contato

Para sugestões, dúvidas ou reportar bugs, entre em contato através das issues do repositório.

---

**Desenvolvido com ❤️ como parte da arquitetura de microserviços de e-commerce**

