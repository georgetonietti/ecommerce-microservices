# Guia de Contribuição - Order Service

Obrigado por considerar contribuir para o Order Service Microservice!

## 📋 Código de Conduta

Esperamos que todos os contribuidores sigam princípios de respeito e inclusão:

- Ser respeitoso com os outros
- Fornecer e aceitar críticas construtivas
- Focar no que é melhor para a comunidade
- Mostrar empatia com outros membros

## 🐛 Reportando Bugs

**Como apresentar um bom relatório de bug:**

1. Use um título descritivo e claro
2. Descreva os passos exatos para reproduzir
3. Descreva o comportamento observado
4. Explique o comportamento esperado
5. Inclua a sua versão do Java, Spring Boot e SO

### Exemplo de Relatório de Bug

```
Título: [BUG] Falha ao transicionar pedido de SHIPPED para CONFIRMED

Passos para reproduzir:
1. Criar um pedido com status CREATED
2. Atualizar para CONFIRMED
3. Atualizar para SHIPPED
4. Tentar atualizar para CONFIRMED novamente

Comportamento observado:
- A transição é permitida (incorreta)

Comportamento esperado:
- Retornar erro 400 pois SHIPPED não pode transicionar para CONFIRMED
```

## 💡 Sugerindo Melhorias

Melhorias bem-vindas incluem:

- Novas funcionalidades
- Melhorias de performance
- Melhorias na documentação
- Melhorias no build/deploy

## 🔄 Pull Request

### Preparação

```bash
git clone https://github.com/seu-usuario/order-service.git
cd order-service
git checkout -b feature/sua-feature
mvn clean install
mvn clean test
```

### Padrões de Código

- Use nomenclatura em inglês
- Siga convenções Java e Spring Boot
- Use nomes descritivos
- Máximo 120 caracteres por linha

### Padrão AAA para Testes

```java
@Test
@DisplayName("Should update order status successfully")
void shouldUpdateOrderStatusSuccessfully() {
    // Arrange
    Order order = Order.builder()
            .status(OrderStatus.CREATED)
            .build();

    // Act
    orderService.updateOrder(order.getId(), newStatus);

    // Assert
    assertEquals(newStatus, order.getStatus());
}
```

## 📚 Recursos Úteis

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [JUnit 5](https://junit.org/junit5/)
- [Mockito](https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html)

## 🎯 Áreas para Contribuição

- [ ] Implementar paginação para listagem
- [ ] Adicionar filtros por status
- [ ] Implementar soft delete
- [ ] Adicionar métricas
- [ ] Melhorar documentação
- [ ] Implementar CI/CD

Obrigado por contribuir! 🎉

