# Guia de Contribuição - Payment Service

Obrigado por considerar contribuir para o Payment Service Microservice!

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
Título: [BUG] Falha ao transicionar pagamento de FAILED para COMPLETED

Passos para reproduzir:
1. Criar um pagamento com status PENDING
2. Atualizar para FAILED
3. Tentar atualizar para COMPLETED

Comportamento observado:
- A transição é permitida (incorreta)

Comportamento esperado:
- Retornar erro 400 pois FAILED não pode transicionar para COMPLETED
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
git clone https://github.com/seu-usuario/payment-service.git
cd payment-service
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
@DisplayName("Should update payment status successfully")
void shouldUpdatePaymentStatusSuccessfully() {
    // Arrange
    Payment payment = Payment.builder()
            .status(PaymentStatus.PENDING)
            .build();

    // Act
    paymentService.updatePayment(payment.getId(), newStatus);

    // Assert
    assertEquals(newStatus, payment.getStatus());
}
```

## 📚 Recursos Úteis

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [JUnit 5](https://junit.org/junit5/)
- [Mockito](https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html)

## 🎯 Áreas para Contribuição

- [ ] Implementar paginação para listagem
- [ ] Adicionar filtros por status
- [ ] Adicionar suporte a múltiplos métodos de pagamento
- [ ] Implementar retry automático
- [ ] Melhorar documentação
- [ ] Implementar CI/CD

Obrigado por contribuir! 🎉

