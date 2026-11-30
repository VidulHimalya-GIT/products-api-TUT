package uk.ac.westminster.products_api.Controllers;

import io.swagger.v3.oas.annotations.Operation;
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

    @Operation(summary = "Get all products", description = "Returns every product in the catalogue with status 200.")
    @GetMapping("/getAllProducts")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @Operation(summary = "Get a product by ID", description = "Returns one product with status 200. Responds 404 Not Found if no product has this id.")
    @GetMapping("/getProductById/{id}")
    public Product getProductById(@PathVariable Long id){
        return productService.getProductById(id);
    }

    @Operation(summary = "Add a digital product", description = "Creates a digital product and returns it with status 201. Responds 400 if the body is invalid, a number field is missing or the price is negative.")
    @PostMapping("/addProduct")
    @ResponseStatus(HttpStatus.CREATED)
    // Product is abstract, so Jackson needs a concrete type to build.
    public Product addProduct(@RequestBody DigitalProduct product){
        return productService.addProduct(product);
    }

    @Operation(summary = "Create a digital product", description = "Returns the saved product with status 201. Responds 400 if the body is invalid, a number field is missing or the price is negative.")
    @PostMapping("/addDigitalProduct")
    @ResponseStatus(HttpStatus.CREATED)
    public Product addDigitalProduct(@RequestBody DigitalProduct product){return productService.addProduct(product);}

    @Operation(summary = "Create a physical product", description = "Returns the saved product with status 201. Responds 400 if the body is invalid, a number field is missing or the price is negative.")
    @PostMapping("/addPhysicalProduct")
    @ResponseStatus(HttpStatus.CREATED)
    public Product addPhysicalProduct(@RequestBody PhysicalProduct product){return productService.addProduct(product);}

    @Operation(summary = "Delete a product by ID", description = "Responds 204 No Content on success and 404 Not Found if no product has this id.")
    @DeleteMapping("/deleteProduct/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable Long id){productService.deleteProduct(id);}

    @Operation(summary = "List product summaries")
    @GetMapping("/summaries")
    public List<String> getSummaries(){
        return productService.getAllSummaries();
    }

    @Operation(summary = "Search products by name", description = "Returns products whose name contains the text, or an empty list.")
    @GetMapping("/search/{name}")
    public List<Product> findByName(@PathVariable String name){
        return productService.findByName(name);
    }
}
