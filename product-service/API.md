# API Documentation - Product Service

Este documento contém exemplos e documentação técnica detalhada de cada endpoint da Product Service API.

## 📡 Endpoints

### Base URL
```
http://localhost:8081/v1/products
```

### 1. Criar Produto (POST)

Cria um novo produto no sistema.

**Endpoint:**
```
POST /v1/products
```

**Headers:**
```
Content-Type: application/json
```

**Request Body:**
```json
{
  "name": "Notebook Dell XPS 13",
  "description": "Ultrabook com processador Intel i7 e 16GB RAM",
  "price": 4500.00,
  "quantity": 20
}
```

**Validações:**
- `name`: Obrigatório (NotBlank, NotNull)
- `description`: Opcional
- `price`: Obrigatório, deve ser positivo (@Positive)
- `quantity`: Obrigatório, deve ser positivo (@Positive)

**Response (201 Created):**
```
Location: /v1/products/{id}
```

**Response (400 Bad Request):**
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed for argument"
}
```

**cURL Example:**
```bash
curl -X POST http://localhost:8081/v1/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Notebook Dell XPS 13",
    "description": "Ultrabook com processador Intel i7 e 16GB RAM",
    "price": 4500.00,
    "quantity": 20
  }'
```

**Python Example:**
```python
import requests

url = "http://localhost:8081/v1/products"
payload = {
    "name": "Notebook Dell XPS 13",
    "description": "Ultrabook com processador Intel i7 e 16GB RAM",
    "price": 4500.00,
    "quantity": 20
}
response = requests.post(url, json=payload)
print(response.status_code)
```

**JavaScript Example:**
```javascript
const url = "http://localhost:8081/v1/products";
const payload = {
    name: "Notebook Dell XPS 13",
    description: "Ultrabook com processador Intel i7 e 16GB RAM",
    price: 4500.00,
    quantity: 20
};

fetch(url, {
    method: "POST",
    headers: {
        "Content-Type": "application/json"
    },
    body: JSON.stringify(payload)
})
.then(response => response.status === 201 ? console.log("Created") : console.error("Error"))
.catch(error => console.error("Error:", error));
```

**Java Example:**
```java
HttpClient client = HttpClient.newHttpClient();
String jsonBody = """
    {
        "name": "Notebook Dell XPS 13",
        "description": "Ultrabook com processador Intel i7 e 16GB RAM",
        "price": 4500.00,
        "quantity": 20
    }
    """;

HttpRequest request = HttpRequest.newBuilder()
    .uri(URI.create("http://localhost:8081/v1/products"))
    .header("Content-Type", "application/json")
    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
    .build();

HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
System.out.println("Status: " + response.statusCode());
```

---

### 2. Buscar Produto por ID (GET)

Busca um produto específico pelo seu UUID.

**Endpoint:**
```
GET /v1/products/{id}
```

**Path Parameters:**
- `id` (UUID): Identificador único do produto

**Response (200 OK):**
```json
{
  "id": "550e8400-e29b-41d4-a716-446655440000",
  "name": "Notebook Dell XPS 13",
  "description": "Ultrabook com processador Intel i7 e 16GB RAM",
  "price": 4500.00,
  "quantity": 20
}
```

**Response (404 Not Found):**
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Product not found with id: 550e8400-e29b-41d4-a716-446655440001"
}
```

**cURL Example:**
```bash
curl http://localhost:8081/v1/products/550e8400-e29b-41d4-a716-446655440000
```

**Python Example:**
```python
import requests

product_id = "550e8400-e29b-41d4-a716-446655440000"
url = f"http://localhost:8081/v1/products/{product_id}"
response = requests.get(url)
print(response.json())
```

**JavaScript Example:**
```javascript
const productId = "550e8400-e29b-41d4-a716-446655440000";
fetch(`http://localhost:8081/v1/products/${productId}`)
    .then(response => response.json())
    .then(data => console.log(data))
    .catch(error => console.error("Error:", error));
```

---

### 3. Listar Todos os Produtos (GET)

Retorna a lista completa de todos os produtos cadastrados.

**Endpoint:**
```
GET /v1/products
```

**Response (200 OK):**
```json
[
  {
    "id": "550e8400-e29b-41d4-a716-446655440000",
    "name": "Notebook Dell XPS 13",
    "description": "Ultrabook com processador Intel i7 e 16GB RAM",
    "price": 4500.00,
    "quantity": 20
  },
  {
    "id": "550e8400-e29b-41d4-a716-446655440001",
    "name": "Monitor LG 27\"",
    "description": "Monitor 4K com painel IPS",
    "price": 1500.00,
    "quantity": 15
  }
]
```

**Response (404 Not Found):**
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "No products found"
}
```

**cURL Example:**
```bash
curl http://localhost:8081/v1/products
```

**Python Example:**
```python
import requests

url = "http://localhost:8081/v1/products"
response = requests.get(url)
products = response.json()
for product in products:
    print(f"Product: {product['name']} - ${product['price']}")
```

---

### 4. Atualizar Produto (PATCH)

Atualiza dados de um produto específico. Pelo menos um campo deve ser informado.

**Endpoint:**
```
PATCH /v1/products/{id}
```

**Path Parameters:**
- `id` (UUID): Identificador único do produto

**Request Body:**
```json
{
  "name": "Notebook Dell XPS 13 Updated",
  "description": "Ultrabook atualizado",
  "price": 4200.00,
  "quantity": 18
}
```

**Validações:**
- Pelo menos um campo deve ser informado
- Se `price` for informado, deve ser positivo
- Se `quantity` for informado, deve ser positivo

**Response (200 OK):**
```json
{
  "id": "550e8400-e29b-41d4-a716-446655440000",
  "name": "Notebook Dell XPS 13 Updated",
  "description": "Ultrabook atualizado",
  "price": 4200.00,
  "quantity": 18
}
```

**Response (400 Bad Request):**
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "At least one field (name, description, price, or quantity) must be provided"
}
```

**Response (404 Not Found):**
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Product not found with id: 550e8400-e29b-41d4-a716-446655440001"
}
```

**cURL Example:**
```bash
curl -X PATCH http://localhost:8081/v1/products/550e8400-e29b-41d4-a716-446655440000 \
  -H "Content-Type: application/json" \
  -d '{
    "price": 4200.00,
    "quantity": 18
  }'
```

**Python Example:**
```python
import requests

product_id = "550e8400-e29b-41d4-a716-446655440000"
url = f"http://localhost:8081/v1/products/{product_id}"
payload = {
    "price": 4200.00,
    "quantity": 18
}
response = requests.patch(url, json=payload)
print(response.json())
```

---

### 5. Deletar Produto (DELETE)

Remove um produto do sistema de forma permanente.

**Endpoint:**
```
DELETE /v1/products/{id}
```

**Path Parameters:**
- `id` (UUID): Identificador único do produto

**Response (200 OK):**
```
(Empty body)
```

**Response (404 Not Found):**
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Product not found with id: 550e8400-e29b-41d4-a716-446655440001"
}
```

**cURL Example:**
```bash
curl -X DELETE http://localhost:8081/v1/products/550e8400-e29b-41d4-a716-446655440000
```

**Python Example:**
```python
import requests

product_id = "550e8400-e29b-41d4-a716-446655440000"
url = f"http://localhost:8081/v1/products/{product_id}"
response = requests.delete(url)
print(f"Status Code: {response.status_code}")
```

---

## 📊 Fluxo Completo de Exemplo

Aqui está um exemplo de fluxo completo usando a API:

### 1. Criar um Produto
```bash
curl -X POST http://localhost:8081/v1/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Mouse Logitech",
    "description": "Mouse sem fio 2.4GHz",
    "price": 150.00,
    "quantity": 50
  }'

# Response:
# 201 Created
# Location: /v1/products/550e8400-e29b-41d4-a716-446655440099
```

### 2. Buscar o Produto Criado
```bash
curl http://localhost:8081/v1/products/550e8400-e29b-41d4-a716-446655440099

# Response:
# {
#   "id": "550e8400-e29b-41d4-a716-446655440099",
#   "name": "Mouse Logitech",
#   "description": "Mouse sem fio 2.4GHz",
#   "price": 150.00,
#   "quantity": 50
# }
```

### 3. Atualizar o Preço
```bash
curl -X PATCH http://localhost:8081/v1/products/550e8400-e29b-41d4-a716-446655440099 \
  -H "Content-Type: application/json" \
  -d '{"price": 130.00}'

# Response:
# {
#   "id": "550e8400-e29b-41d4-a716-446655440099",
#   "name": "Mouse Logitech",
#   "description": "Mouse sem fio 2.4GHz",
#   "price": 130.00,
#   "quantity": 50
# }
```

### 4. Listar Todos os Produtos
```bash
curl http://localhost:8081/v1/products

# Response:
# [
#   {
#     "id": "550e8400-e29b-41d4-a716-446655440099",
#     "name": "Mouse Logitech",
#     "description": "Mouse sem fio 2.4GHz",
#     "price": 130.00,
#     "quantity": 50
#   },
#   ... outros produtos
# ]
```

### 5. Deletar o Produto
```bash
curl -X DELETE http://localhost:8081/v1/products/550e8400-e29b-41d4-a716-446655440099

# Response: 200 OK
```

## 🧪 Testando com Postman

Você pode importar a coleção abaixo no Postman para testar todos os endpoints:

```json
{
  "info": {
    "name": "Product Service API",
    "schema": "https://schema.getpostman.com/json/collection/v2.1.0/collection.json"
  },
  "item": [
    {
      "name": "Create Product",
      "request": {
        "method": "POST",
        "header": [{"key": "Content-Type", "value": "application/json"}],
        "url": {"raw": "http://localhost:8081/v1/products", "protocol": "http", "host": ["localhost"], "port": ["8081"], "path": ["v1", "products"]},
        "body": {"mode": "raw", "raw": "{\"name\":\"Product\",\"description\":\"Description\",\"price\":99.99,\"quantity\":10}"}
      }
    }
  ]
}
```

## 📖 Acessar Documentação Interativa

Após iniciar a aplicação, acesse:

- **Swagger UI**: http://localhost:8081/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8081/v3/api-docs

