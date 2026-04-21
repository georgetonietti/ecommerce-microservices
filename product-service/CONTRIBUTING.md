# Guia de Contribuição - Product Service

Obrigado por considerar contribuir para o Product Service Microservice! Este documento fornece diretrizes e instruções para colaborar com o projeto.

## 📋 Código de Conduta

Este projeto adota um código de conduta para garantir um ambiente acolhedor e inclusivo para todos. Esperamos que todos os contribuidores sigam estes princípios:

- Ser respeitoso com os outros
- Fornecer e aceitar críticas construtivas
- Focar no que é melhor para a comunidade
- Mostrar empatia com outros membros da comunidade

## 🐛 Reportando Bugs

Antes de criar um relatório de bug, verifique a lista de issues para garantir que o problema não foi reportado. Se você encontrar seu bug na lista, você pode ajudá-lo aumentando o rastreamento ou adicionando um comentário.

**Como apresentar um bom relatório de bug:**

1. **Use um título descritivo e claro**
2. **Descreva os passos exatos para reproduzir o problema**
3. **Descreva o comportamento observado**
4. **Explique o comportamento esperado e por quê**
5. **Inclua screenshots ou GIFs se possível**
6. **Indique a sua versão do Java, Spring Boot e SO**

### Exemplo de Relatório de Bug

```
Título: [BUG] Falha ao criar produto com preço negativo

Passos para reproduzir:
1. Fazer POST para /v1/products
2. Incluir no body: {"name": "Product", "price": -10.00, "quantity": 5}
3. Observar a resposta

Comportamento observado:
- Produto é criado com preço negativo

Comportamento esperado:
- Retornar erro 400 Bad Request com mensagem clara sobre preço inválido

Ambiente:
- Java 21
- Spring Boot 4.0.5
- PostgreSQL 17.9
- Windows 11
```

## 💡 Sugerindo Melhorias

Melhorias são muito bem-vindas! Isso inclui:

- Novas funcionalidades
- Melhorias de performance
- Melhorias na documentação
- Melhorias no processo de build/deploy

**Como sugerir uma melhoria:**

1. Use um título claro e descritivo
2. Forneça uma descrição detalhada da melhoria sugerida
3. Liste alguns exemplos de como a melhoria seria usada
4. Explique por quê essa melhoria seria útil

## 🔄 Pull Request

### Preparação

1. **Fork o repositório** e crie uma branch local para sua contribuição:
   ```bash
   git clone https://github.com/seu-usuario/product-service.git
   cd product-service
   git checkout -b feature/sua-feature
   ```

2. **Configure o ambiente de desenvolvimento:**
   ```bash
   # Instalar dependências
   mvn clean install
   
   # Criar arquivo .env
   cp .env.example .env
   ```

3. **Crie e execute testes antes de fazer commit:**
   ```bash
   mvn clean test
   ```

### Fazendo Mudanças

1. **Siga o estilo de código do projeto:**
   - Use nomenclatura em inglês para código
   - Siga as convenções Java e Spring Boot
   - Use nomes descritivos para variáveis e métodos
   - Mantenha as linhas com até 120 caracteres

2. **Commits significativos:**
   - Faça commits pequenos e bem descritivos
   - Use mensagens de commit claras e objetivas
   - Exemplo: `feat: add product filtering by price range`

3. **Padrão de Código:**
   - Sempre inclua testes para novas funcionalidades
   - Use o padrão AAA (Arrange, Act, Assert) em testes
   - Adicione documentação para APIs públicas
   - Mantenha compatibilidade com versões anteriores

### Padrão AAA para Testes

Todos os testes devem seguir o padrão AAA (Arrange, Act, Assert):

```java
@Test
@DisplayName("Should update product price successfully")
void shouldUpdateProductPriceSuccessfully() {
    // Arrange - Preparar dados
    Product product = Product.builder()
            .name("Product")
            .price(100.00)
            .quantity(10)
            .build();

    // Act - Executar ação
    productService.updateProduct(product.getId(), newPrice);

    // Assert - Validar resultado
    assertEquals(newPrice, product.getPrice());
}
```

## 📝 Padrões de Código

### Estrutura de Pacotes

```
com.dev.product_service
├── controller     # Endpoints REST
├── service        # Lógica de negócio
├── repository     # Acesso a dados
├── entity         # Entidades JPA
├── DTO            # Data Transfer Objects
└── config         # Configurações
```

### Convenções

- **Classes**: PascalCase (ProductService, ProductController)
- **Métodos**: camelCase (createProduct, updateProduct)
- **Constantes**: UPPER_SNAKE_CASE (MAX_QUANTITY, DEFAULT_PRICE)
- **Variáveis**: camelCase (productId, quantity)

### Exemplo de Método

```java
/**
 * Creates a new product in the system
 *
 * @param productDTO the product data
 * @throws IllegalArgumentException if data is invalid
 */
public void createProduct(CreateProductDTO productDTO) {
    // Implementation
}
```

## 🧪 Testando

### Executar Testes

```bash
# Todos os testes
mvn clean test

# Apenas uma classe
mvn test -Dtest=ProductServiceTest

# Apenas um método
mvn test -Dtest=ProductServiceTest#shouldCreateProductSuccessfully
```

### Cobertura de Testes

Aim para cobertura mínima de 80% em novas classes. Use:

```bash
mvn clean test jacoco:report
```

## 📚 Recursos Úteis

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [JUnit 5 Documentation](https://junit.org/junit5/docs/current/user-guide/)
- [Mockito Documentation](https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html)

## 🎯 Áreas para Contribuição

- [ ] Implementar paginação para listagem de produtos
- [ ] Adicionar filtros de busca (por nome, preço, quantidade)
- [ ] Implementar cache com Redis
- [ ] Adicionar validações customizadas
- [ ] Melhorar documentação
- [ ] Adicionar CI/CD com GitHub Actions
- [ ] Implementar métricas com Micrometer

## 📞 Dúvidas?

Se tiver dúvidas, abra uma issue ou entre em contato com os mantenedores do projeto.

Obrigado por contribuir! 🎉

