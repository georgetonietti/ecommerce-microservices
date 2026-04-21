# Auth Service

Um microserviço de autenticação desenvolvido em Spring Boot 4.0 que fornece funcionalidades de login e geração de tokens JWT. O serviço comunica-se com um microserviço de usuários via OpenFeign para validar credenciais.

## 📋 Características

- **Autenticação via Email e Senha**: Sistema de login com validação de credenciais
- **Registro de Usuários**: Criação de novos usuários com integração ao User Service
- **JWT (JSON Web Token)**: Geração e validação de tokens JWT para autenticação
- **Integração com Microserviços**: Comunicação via OpenFeign com o serviço de usuários
- **Segurança**: Spring Security com criptografia de senhas via PasswordEncoder
- **Validação**: Validação de entrada via Jakarta Validation
- **Documentação OpenAPI**: Swagger UI integrado para exploração da API

## 🏗️ Arquitetura

```
┌─────────────────────────────────────┐
│     Auth Service                    │
├─────────────────────────────────────┤
│ AuthController                      │
│   ├── POST /v1/auth/login           │
│   └── POST /v1/auth/register        │
│       └── AuthService               │
│           ├── UserClient (OpenFeign)│
│           ├── PasswordEncoder       │
│           └── JwtUtil               │
└─────────────────────────────────────┘
         │
         └─→ User Service (via OpenFeign)
             ├── GET /v1/users/email
             └── POST /v1/users
```

## 🚀 Tecnologias

- **Java**: 21 (LTS)
- **Spring Boot**: 4.0.5
- **Spring Cloud**: 2025.1.1
- **Spring Security**: Starter
- **OpenFeign**: Cloud Starter
- **JWT**: JJWT 0.12.5
- **Lombok**: Para redução de boilerplate
- **Maven**: Build tool

## 📦 Dependências Principais

```xml
<!-- Security -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-security</artifactId>
</dependency>

<!-- Validation -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-validation</artifactId>
</dependency>

<!-- OpenFeign para comunicação com outros microserviços -->
<dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-starter-openfeign</artifactId>
</dependency>

<!-- JWT -->
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-api</artifactId>
    <version>0.12.5</version>
</dependency>
```

## ⚙️ Configuração

### Variáveis de Ambiente Requeridas

```bash
# URL do User Service para comunicação via OpenFeign
USER_SERVICE_URL=http://localhost:8081

# Chave secreta para assinar tokens JWT (mínimo 256 bits para HS256)
SECRET=sua-chave-secreta-muito-longa-e-segura-aqui
```

### application.yaml

```yaml
spring:
  application:
    name: auth-service
```

### SecurityConfig

O serviço está configurado com:
- CSRF desativado (apropriado para APIs RESTful)
- Todas as requisições permitidas sem autenticação (pode ser customizado conforme necessário)

## 🔑 Endpoints

### 1. Login

```http
POST /v1/auth/login
Content-Type: application/json

{
  "email": "user@example.com",
  "password": "password123"
}
```

**Resposta de Sucesso (200 OK):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ1c2VyQGV4YW1wbGUuY29tIiwiaWF0IjoxNjg0MzI1OTkzLCJleHAiOjE2ODQ0MTIzOTN9.abc123"
}
```

**Respostas de Erro:**
- `400 Bad Request` - Requisição inválida
- `401 Unauthorized` - Credenciais inválidas
- `500 Internal Server Error` - Usuário não encontrado ou erro interno

---

### 2. Registrar

```http
POST /v1/auth/register
Content-Type: application/json

{
  "name": "João Silva",
  "email": "joao@example.com",
  "password": "password123"
}
```

**Resposta de Sucesso (200 OK):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJqb2FvQGV4YW1wbGUuY29tIiwiaWF0IjoxNjg0MzI1OTkzLCJleHAiOjE2ODQ0MTIzOTN9.xyz789"
}
```

**Respostas de Erro:**
- `400 Bad Request` - Requisição inválida
- `500 Internal Server Error` - Falha na criação do usuário ou erro interno

**Fluxo de Registro:**
1. Valida os dados de entrada
2. Envia requisição POST para User Service (`/v1/users`)
3. User Service cria o usuário (retorna 201 Created)
4. Auth Service busca o usuário criado
5. Valida a senha
6. Gera e retorna token JWT

## 📁 Estrutura do Projeto

```
src/
├── main/
│   ├── java/com/dev/auth_service/
│   │   ├── AuthServiceApplication.java      # Classe principal
│   │   ├── controller/
│   │   │   └── AuthController.java          # Endpoint de login
│   │   ├── service/
│   │   │   └── AuthService.java             # Lógica de autenticação
│   │   ├── client/
│   │   │   └── UserClient.java              # Cliente OpenFeign
│   │   ├── security/
│   │   │   └── JwtUtil.java                 # Utilitário JWT
│   │   ├── config/
│   │   │   ├── SecurityConfig.java          # Configuração de segurança
│   │   │   └── EncryptConfig.java           # Configuração de encriptação
│   │   └── DTO/
│   │       ├── AuthRequestDTO.java          # DTO de requisição de login
│   │       ├── RegisterRequestDTO.java      # DTO de requisição de registro
│   │       └── UserResponse.java            # DTO de resposta do usuário
│   └── resources/
│       └── application.yaml                 # Configurações da aplicação
## 🔑 Endpoints

### Pré-requisitos
- Java 21
- Maven 3.8.9+
- Docker (opcional, para User Service)

### Build
```bash
# Build do projeto
mvn clean package

# Build sem testes
mvn clean package -DskipTests

# Build com profile específico
mvn clean package -P production
```

### Executar Aplicação
```bash
# Via Maven
mvn spring-boot:run

# Via JAR compilado
java -jar target/auth-service-0.0.1-SNAPSHOT.jar

# Com variáveis de ambiente
export USER_SERVICE_URL=http://localhost:8081
export SECRET=sua-chave-secreta
java -jar target/auth-service-0.0.1-SNAPSHOT.jar
```

### Desenvolvimento Local
```bash
# Clone o repositório
git clone <repository-url>
cd auth-service

# Instale as dependências
mvn clean install


# Inicie a aplicação
mvn spring-boot:run
```

## 🔒 Segurança

### Pontos Importantes
1. **JWT Secret**: Armazenar em variáveis de ambiente seguras, nunca em código
2. **HTTPS**: Em produção, usar HTTPS obrigatoriamente
3. **Token Expiration**: Tokens expiram em 24 horas
4. **Password Encoding**: Senhas são validadas via PasswordEncoder

### Recomendações
- Implementar rate limiting para proteção contra brute force
- Adicionar logging de tentativas de login falhas
- Implementar CORS apropriadamente
- Usar certificados SSL/TLS em produção
- Considerar implementar refresh tokens

## 📊 Fluxo de Autenticação

### Login

```
1. Cliente envia POST /v1/auth/login
   ├─ email: string (validado como @Email)
   └─ password: string (não branco)

2. AuthService.login() é chamado
   ├─ Busca usuário via UserClient.findByEmail()
   ├─ Valida se usuário existe
   ├─ Valida senha com PasswordEncoder.matches()
   └─ Gera JWT token (24h expiration)

3. Token JWT é retornado ao cliente
   └─ Cliente usa token em requisições subsequentes
```

### Registro

```
1. Cliente envia POST /v1/auth/register
   ├─ name: string (não branco)
   ├─ email: string (validado como @Email)
   └─ password: string (não branco)

2. AuthService.register() é chamado
   ├─ Envia dados via UserClient.registerUser() (POST /v1/users)
   ├─ User Service cria o usuário (retorna 201 Created)
   │  Se falhar, exceção é lançada automaticamente pelo FeignClient
   ├─ Busca usuário criado via UserClient.findByEmail()
   ├─ Valida senha com PasswordEncoder.matches()
   └─ Gera JWT token (24h expiration)

3. Token JWT é retornado ao cliente
   └─ Cliente usa token em requisições subsequentes
```

## 🔗 Integração com User Service

O Auth Service se comunica com User Service via OpenFeign:

```java
@FeignClient(
    name = "user-service",
    url = "${USER_SERVICE_URL}"
)
public interface UserClient {
    @GetMapping("/v1/users/email")
    UserResponse findByEmail(@RequestParam("email") String email);
    
    @PostMapping("/v1/users")
    ResponseEntity<Void> registerUser(@RequestBody RegisterRequestDTO registerRequestDTO);
}
```

**Contrato esperado do User Service:**

**1. GET /v1/users/email?email={email}**
- Resposta: `{ "email": "string", "password": "string" }` (senha hasheada)

**2. POST /v1/users**
- Request: `{ "name": "string", "email": "string", "password": "string" }`
- Response: Status 201 Created

## 📝 Logs

Os logs padrão do Spring Boot são utilizados. Para debug:

```yaml
logging:
  level:
    com.dev.auth_service: DEBUG
    org.springframework.security: DEBUG
    org.springframework.cloud.openfeign: DEBUG
```

## 🐛 Tratamento de Erros

### Exceções Comuns

| Erro | Causa | Solução |
|------|-------|--------|
| User not found | Email não existe no User Service | Verificar email ou criar usuário |
| Invalid credentials | Senha incorreta | Verificar senha |
| Feign error | User Service indisponível | Verificar USER_SERVICE_URL e conectividade |
| JWT validation error | Token inválido ou expirado | Fazer novo login |

## 🚢 Deploy

### Docker
```dockerfile
FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY target/auth-service-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
EXPOSE 8080
```

### Kubernetes
```yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: auth-service
spec:
  replicas: 2
  selector:
    matchLabels:
      app: auth-service
  template:
    metadata:
      labels:
        app: auth-service
    spec:
      containers:
      - name: auth-service
        image: auth-service:latest
        ports:
        - containerPort: 8080
        env:
        - name: USER_SERVICE_URL
          value: "http://user-service:8081"
        - name: SECRET
          valueFrom:
            secretKeyRef:
              name: auth-secrets
              key: secret
```

## 📈 Monitoramento e Health Check

```http
GET /actuator/health
GET /actuator/metrics
```

## 🤝 Contribuindo

1. Faça um fork do repositório
2. Crie uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. Push para a branch (`git push origin feature/AmazingFeature`)
5. Abra um Pull Request

## 📄 Licença

Este projeto está licenciado sob a MIT License - veja o arquivo LICENSE para detalhes.

## 📞 Suporte

Para questões, issues ou sugestões, abra uma issue no repositório ou entre em contato com o time de desenvolvimento.

## 🔄 Versioning

- **Versão Atual**: 0.0.1-SNAPSHOT
- **Java**: 21 (LTS)
- **Spring Boot**: 4.0.5
- **Spring Cloud**: 2025.1.1

---

**Desenvolvido com ❤️ usando Spring Boot**

