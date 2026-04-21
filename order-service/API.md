# API Documentation - Order Service

Este documento contém exemplos e documentação técnica detalhada de cada endpoint da Order Service API.

## 📡 Endpoints

### Base URL
```
http://localhost:8082/v1/orders
```

### 1. Criar Pedido (POST)

Cria um novo pedido no sistema.

**Endpoint:**
```
POST /v1/orders
```

**Request Body:**
```json
{
  "userId": "550e8400-e29b-41d4-a716-446655440000",
  "productId": "550e8400-e29b-41d4-a716-446655440001",
  "quantity": 2
}
```

**cURL Example:**
```bash
curl -X POST http://localhost:8082/v1/orders \
  -H "Content-Type: application/json" \
  -d '{
    "userId": "550e8400-e29b-41d4-a716-446655440000",
    "productId": "550e8400-e29b-41d4-a716-446655440001",
    "quantity": 2
  }'
```

**Python Example:**
```python
import requests

url = "http://localhost:8082/v1/orders"
payload = {
    "userId": "550e8400-e29b-41d4-a716-446655440000",
    "productId": "550e8400-e29b-41d4-a716-446655440001",
    "quantity": 2
}
response = requests.post(url, json=payload)
print(f"Status: {response.status_code}")
```

---

### 2. Buscar Pedido por ID (GET)

**Endpoint:**
```
GET /v1/orders/{id}
```

**Response (200 OK):**
```json
{
  "id": "550e8400-e29b-41d4-a716-446655440100",
  "orderNumber": 1,
  "userId": "550e8400-e29b-41d4-a716-446655440000",
  "productId": "550e8400-e29b-41d4-a716-446655440001",
  "quantity": 2,
  "status": "CREATED",
  "createdAt": "2024-01-15T10:30:00",
  "updatedAt": "2024-01-15T10:30:00"
}
```

**cURL Example:**
```bash
curl http://localhost:8082/v1/orders/550e8400-e29b-41d4-a716-446655440100
```

---

### 3. Listar Todos os Pedidos (GET)

**Endpoint:**
```
GET /v1/orders
```

**Response (200 OK):**
```json
[
  {
    "id": "550e8400-e29b-41d4-a716-446655440100",
    "orderNumber": 1,
    "userId": "550e8400-e29b-41d4-a716-446655440000",
    "productId": "550e8400-e29b-41d4-a716-446655440001",
    "quantity": 2,
    "status": "CREATED",
    "createdAt": "2024-01-15T10:30:00",
    "updatedAt": "2024-01-15T10:30:00"
  }
]
```

**cURL Example:**
```bash
curl http://localhost:8082/v1/orders
```

---

### 4. Atualizar Status do Pedido (PATCH)

Atualiza o status de um pedido com validação de transição.

**Endpoint:**
```
PATCH /v1/orders/{id}
```

**Request Body:**
```json
{
  "status": "CONFIRMED"
}
```

**Status Transitions Válidas:**
- `CREATED` → `CONFIRMED` ou `CANCELLED`
- `CONFIRMED` → `SHIPPED`
- `SHIPPED` → (final)
- `CANCELLED` → (final)

**cURL Example:**
```bash
curl -X PATCH http://localhost:8082/v1/orders/550e8400-e29b-41d4-a716-446655440100 \
  -H "Content-Type: application/json" \
  -d '{"status": "CONFIRMED"}'
```

**Python Example:**
```python
import requests

order_id = "550e8400-e29b-41d4-a716-446655440100"
url = f"http://localhost:8082/v1/orders/{order_id}"
payload = {"status": "CONFIRMED"}
response = requests.patch(url, json=payload)
print(response.json())
```

---

### 5. Deletar Pedido (DELETE)

**Endpoint:**
```
DELETE /v1/orders/{id}
```

**cURL Example:**
```bash
curl -X DELETE http://localhost:8082/v1/orders/550e8400-e29b-41d4-a716-446655440100
```

---

## 📊 Fluxo Completo de Exemplo

```bash
# 1. Criar pedido
curl -X POST http://localhost:8082/v1/orders \
  -H "Content-Type: application/json" \
  -d '{
    "userId": "550e8400-e29b-41d4-a716-446655440000",
    "productId": "550e8400-e29b-41d4-a716-446655440001",
    "quantity": 2
  }'

# 2. Buscar pedido
curl http://localhost:8082/v1/orders/550e8400-e29b-41d4-a716-446655440100

# 3. Confirmar pedido
curl -X PATCH http://localhost:8082/v1/orders/550e8400-e29b-41d4-a716-446655440100 \
  -H "Content-Type: application/json" \
  -d '{"status": "CONFIRMED"}'

# 4. Enviar pedido
curl -X PATCH http://localhost:8082/v1/orders/550e8400-e29b-41d4-a716-446655440100 \
  -H "Content-Type: application/json" \
  -d '{"status": "SHIPPED"}'

# 5. Deletar pedido
curl -X DELETE http://localhost:8082/v1/orders/550e8400-e29b-41d4-a716-446655440100
```

---

## 📖 Acessar Documentação Interativa

- **Swagger UI**: http://localhost:8082/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8082/v3/api-docs

