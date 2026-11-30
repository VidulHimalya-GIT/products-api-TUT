# POST /products/addProduct

```mermaid
sequenceDiagram
    actor Client
    participant C as ProductController
    participant S as ProductService
    participant R as ProductRepository
    Client->>C: POST /products/addProduct {name, price, downloadUrl, fileSizeMB}
    C->>S: addProduct(product)
    S->>R: save(product)
    R-->>S: savedProduct (id assigned)
    S-->>C: savedProduct
    C-->>Client: 201 Created {savedProduct}
```

`ProductRepository` is implemented by `InMemoryProductRepository`.
