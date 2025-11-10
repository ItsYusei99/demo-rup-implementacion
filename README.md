# Demostración — Fase de Implementación (RUP) / Código generado

Este repo mini ilustra el paso **Modelo → Código → Build/Pruebas → CI**.

## Modelo (resumen)
- Entidades: `Product`, `OrderItem`, `Order`
- Repositorio: `ProductRepository` (memoria)
- Servicio: `OrderService` (calcula totales)

Diagrama (Mermaid):
```mermaid
classDiagram
  class Product { +UUID id +String name +BigDecimal price }
  class OrderItem { +Product product +int quantity +BigDecimal lineTotal() }
  class Order { +UUID id +List~OrderItem~ items +BigDecimal total() }
  class ProductRepository { +save(Product) +findById(UUID) +findAll() }
  class InMemoryProductRepository
  class OrderService { +createOrder(Map~UUID,Integer~): Order }

  ProductRepository <|.. InMemoryProductRepository
  Order --> OrderItem
  OrderItem --> Product
  OrderService --> ProductRepository
```

## Ejecutar pruebas
```bash
mvn -q test
```

## Empaquetar
```bash
mvn -q package
```

## Estructura
```
src/
  main/java/com/example/shop
    domain/ (Product, OrderItem, Order)
    repo/ (ProductRepository, InMemoryProductRepository)
    service/ (OrderService)
    App.java
  test/java/com/example/shop
    service/OrderServiceTest.java
    repo/InMemoryProductRepositoryTest.java
```

## CI (GitHub Actions)
El workflow `ci.yml` ejecuta `mvn -q -B test` en cada push/PR.
