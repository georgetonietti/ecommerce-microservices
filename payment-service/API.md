# API Documentation - Payment Service

Este documento contém exemplos e documentação técnica detalhada de cada endpoint da Payment Service API.

## 📡 Endpoints

### Base URL
```
http://localhost:8083/v1/payments
```

### 1. Criar Pagamento (POST)

Cria um novo pagamento no sistema.

**Endpoint:**
```
POST /v1/payments
```

**Request Body:**
```json
{
  "orderId": "550e8400-e29b-41d4-a716-446655440000",
  "amount": 99.99,
  "paymentMethod": "CREDIT_CARD"
}
```

**cURL Example:**
```bash
curl -X POST http://localhost:8083/v1/payments \
  -H "Content-Type: application/json" \
  -d '{
    "orderId": "550e8400-e29b-41d4-a716-446655440000",
    "amount": 99.99,
    "paymentMethod": "CREDIT_CARD"
  }'
```

**Python Example:**
```python
import requests

url = "http://localhost:8083/v1/payments"
payload = {
    "orderId": "550e8400-e29b-41d4-a716-446655440000",
    "amount": 99.99,
    "paymentMethod": "CREDIT_CARD"
}
response = requests.post(url, json=payload)
print(f"Status: {response.status_code}")
```

---

### 2. Buscar Pagamento por ID (GET)

**Endpoint:**
```
GET /v1/payments/{id}
```

**Response (200 OK):**
```json
{
  "id": "550e8400-e29b-41d4-a716-446655440200",
  "orderId": "550e8400-e29b-41d4-a716-446655440000",
  "amount": 99.99,
  "paymentMethod": "CREDIT_CARD",
  "status": "PENDING",
  "createdAt": "2024-01-15T10:30:00",
  "updatedAt": "2024-01-15T10:30:00"
}
```

**cURL Example:**
```bash
curl http://localhost:8083/v1/payments/550e8400-e29b-41d4-a716-446655440200
```

---

### 3. Listar Todos os Pagamentos (GET)

**Endpoint:**
```
GET /v1/payments
```

**Response (200 OK):**
```json
[
  {
    "id": "550e8400-e29b-41d4-a716-446655440200",
    "orderId": "550e8400-e29b-41d4-a716-446655440000",
    "amount": 99.99,
    "paymentMethod": "CREDIT_CARD",
    "status": "PENDING",
    "createdAt": "2024-01-15T10:30:00",
    "updatedAt": "2024-01-15T10:30:00"
  }
]
```

**cURL Example:**
```bash
curl http://localhost:8083/v1/payments
```

---

### 4. Atualizar Status do Pagamento (PATCH)

Atualiza o status de um pagamento com validação de transição.

**Endpoint:**
```
PATCH /v1/payments/{id}
```

**Request Body:**
```json
{
  "status": "COMPLETED"
}
```

**Status Transitions Válidas:**
- `PENDING` → `COMPLETED` ou `FAILED`
- `COMPLETED` → `REFUNDED`
- `FAILED`, `REFUNDED` → (final)

**cURL Example:**
```bash
curl -X PATCH http://localhost:8083/v1/payments/550e8400-e29b-41d4-a716-446655440200 \
  -H "Content-Type: application/json" \
  -d '{"status": "COMPLETED"}'
```

**Python Example:**
```python
import requests

payment_id = "550e8400-e29b-41d4-a716-446655440200"
url = f"http://localhost:8083/v1/payments/{payment_id}"
payload = {"status": "COMPLETED"}
response = requests.patch(url, json=payload)
print(response.json())
```

---

### 5. Deletar Pagamento (DELETE)

**Endpoint:**
```
DELETE /v1/payments/{id}
```

**cURL Example:**
```bash
curl -X DELETE http://localhost:8083/v1/payments/550e8400-e29b-41d4-a716-446655440200
```

---

## 📊 Fluxo Completo de Exemplo

```bash
# 1. Criar pagamento
curl -X POST http://localhost:8083/v1/payments \
  -H "Content-Type: application/json" \
  -d '{
    "orderId": "550e8400-e29b-41d4-a716-446655440000",
    "amount": 99.99,
    "paymentMethod": "CREDIT_CARD"
  }'

# 2. Buscar pagamento
curl http://localhost:8083/v1/payments/550e8400-e29b-41d4-a716-446655440200

# 3. Completar pagamento
curl -X PATCH http://localhost:8083/v1/payments/550e8400-e29b-41d4-a716-446655440200 \
  -H "Content-Type: application/json" \
  -d '{"status": "COMPLETED"}'

# 4. Reembolsar pagamento
curl -X PATCH http://localhost:8083/v1/payments/550e8400-e29b-41d4-a716-446655440200 \
  -H "Content-Type: application/json" \
  -d '{"status": "REFUNDED"}'

# 5. Deletar pagamento
curl -X DELETE http://localhost:8083/v1/payments/550e8400-e29b-41d4-a716-446655440200
```

---

## 📖 Acessar Documentação Interativa

- **Swagger UI**: http://localhost:8083/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8083/v3/api-docs

