# Class diagram

Getters and setters are omitted. The greeting and info controllers have no collaborators and are left out.

```mermaid
classDiagram
    class ProductController {
        <<RestController>>
        -productService : ProductService
        +getAllProducts() List~Product~
        +getProductById(id : Long) Product
        +addProduct(product : DigitalProduct) Product
        +addDigitalProduct(product : DigitalProduct) Product
        +addPhysicalProduct(product : PhysicalProduct) Product
        +deleteProduct(id : Long) void
        +getSummaries() List~String~
        +findByName(name : String) List~Product~
    }
    class ProductService {
        <<Service>>
        -repository : ProductRepository
        +getAllProducts() List~Product~
        +addProduct(product : Product) Product
        +getProductById(id : Long) Product
        +deleteProduct(id : Long) void
        +getAllSummaries() List~String~
        +findByName(name : String) List~Product~
    }
    class ProductRepository {
        <<interface>>
        +findAll() List~Product~
        +findById(id : Long) Optional~Product~
        +save(product : Product) Product
        +delete(id : Long) void
    }
    class InMemoryProductRepository {
        <<Repository>>
        -store : Map~Long, Product~
        -nextId : Long
    }
    class GlobalExceptionHandler {
        <<ControllerAdvice>>
        +handleNotFound(ex : ProductNotFoundException) ResponseEntity~ErrorResponse~
    }
    class ErrorResponse {
        -message : String
        -status : int
        -timestamp : LocalDateTime
    }
    class Product {
        <<abstract>>
        -id : Long
        -name : String
        -price : double
        +getSummary()* String
        +setPrice(price : double) void
    }
    class Discountable {
        <<interface>>
        +applyDiscount(rate : double) void
        +getDiscountedPrice() double
    }
    class DigitalProduct {
        -downloadUrl : String
        -fileSizeMB : double
        -discountedPrice : double
    }
    class PhysicalProduct {
        -weightKg : double
        -dimensions : String
        -discountedPrice : double
    }
    class CustomerController {
        <<RestController>>
        -customerService : CustomerService
        +getById(id : Long) Customer
    }
    class CustomerService {
        <<Service>>
        +getById(id : Long) Customer
    }
    class Customer {
        -id : Long
        -name : String
        -email : String
        -address : Address
    }
    class Address {
        -street : String
        -city : String
        -postcode : String
    }
    ProductController --> ProductService
    ProductService --> ProductRepository
    ProductRepository <|.. InMemoryProductRepository
    InMemoryProductRepository --> Product
    Product <|-- DigitalProduct
    Product <|-- PhysicalProduct
    Discountable <|.. DigitalProduct
    Discountable <|.. PhysicalProduct
    RuntimeException <|-- ProductNotFoundException
    ProductService ..> ProductNotFoundException : throws
    GlobalExceptionHandler ..> ProductNotFoundException : handles
    GlobalExceptionHandler ..> ErrorResponse : creates
    CustomerController --> CustomerService
    CustomerService ..> Customer : creates
    Customer --> Address
```
