# Layers (Tutorial 7)

```mermaid
classDiagram
    class ProductController {
        -productService : ProductService
    }
    class ProductService {
        -repository : ProductRepository
        +getProductById(id : Long) Product
    }
    class ProductRepository {
        <<interface>>
        +findAll() List~Product~
        +findById(id : Long) Optional~Product~
        +save(product : Product) Product
        +delete(id : Long) void
    }
    class InMemoryProductRepository {
        -store : Map~Long, Product~
        -nextId : Long
    }
    ProductController ..> ProductService
    ProductService ..> ProductRepository
    ProductRepository <|.. InMemoryProductRepository
```
