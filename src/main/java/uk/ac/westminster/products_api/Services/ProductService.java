package uk.ac.westminster.products_api.Services;


import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.Exceptions.ProductNotFoundException;
import uk.ac.westminster.products_api.Model.DigitalProduct;
import uk.ac.westminster.products_api.Model.PhysicalProduct;
import uk.ac.westminster.products_api.Model.Product;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private List<Product> products = new ArrayList<>();
    private Long nextId = 1L;

    public ProductService() {
        addProduct(new DigitalProduct(null, "Clean Code (E-book)", 29.99, "/downloads/clean-code.pdf", 4.2));
        addProduct(new PhysicalProduct(null, "27-inch Monitor", 249.99, "61cm x 41cm x 18cm", 5.4));
    }

    public List<Product> getAllProducts() {return products;}

    public Product addProduct(Product product) {
        product.setId(nextId++);
        products.add(product);
        return product;
    }

    public Product getProductById(Long id){
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public void deleteProduct(Long id){
        getProductById(id); // 404 if it is not there
        products.removeIf(p -> p.getId().equals(id));
    }

    public List<String> getAllSummaries() {
        List<String> summaries = new ArrayList<>();
        for (Product p : products) {
            summaries.add(p.getSummary());
        }
        return summaries;
    }

    public List<Product> findByName(String name){
        return products.stream()
                .filter(p -> p.getName().contains(name))
                .toList();
    }


}
