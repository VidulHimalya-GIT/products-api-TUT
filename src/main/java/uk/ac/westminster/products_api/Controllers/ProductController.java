package uk.ac.westminster.products_api.Controllers;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import uk.ac.westminster.products_api.Model.DigitalProduct;
import uk.ac.westminster.products_api.Model.PhysicalProduct;
import uk.ac.westminster.products_api.Model.Product;
import uk.ac.westminster.products_api.Services.ProductService;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/getAllProducts")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/getProductById/{id}")
    public Product getProductById(@PathVariable Long id){
        return productService.getProductById(id);
    }

    @PostMapping("/addProduct")
    @ResponseStatus(HttpStatus.CREATED)
    // Product is abstract, so Jackson needs a concrete type to build.
    public Product addProduct(@RequestBody DigitalProduct product){
        return productService.addProduct(product);
    }

    @PostMapping("/addDigitalProduct")
    @ResponseStatus(HttpStatus.CREATED)
    public Product addDigitalProduct(@RequestBody DigitalProduct product){return productService.addProduct(product);}

    @PostMapping("/addPhysicalProduct")
    @ResponseStatus(HttpStatus.CREATED)
    public Product addPhysicalProduct(@RequestBody PhysicalProduct product){return productService.addProduct(product);}

    @DeleteMapping("/deleteProduct/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable Long id){productService.deleteProduct(id);}

    @GetMapping("/summaries")
    public List<String> getSummaries(){
        return productService.getAllSummaries();
    }

    @GetMapping("/search/{name}")
    public List<Product> findByName(@PathVariable String name){
        return productService.findByName(name);
    }
}
