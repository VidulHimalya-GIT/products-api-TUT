package uk.ac.westminster.products_api.Services;

import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.Exceptions.ProductNotFoundException;
import uk.ac.westminster.products_api.Model.Product;
import uk.ac.westminster.products_api.Repositories.ProductRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Product addProduct(Product product) {
        // A client-sent id would overwrite an existing product, so the repository always assigns it.
        product.setId(null);
        return repository.save(product);
    }

    public Product getProductById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public void deleteProduct(Long id) {
        getProductById(id); // 404 if it is not there
        repository.delete(id);
    }

    public List<String> getAllSummaries() {
        List<String> summaries = new ArrayList<>();
        for (Product p : repository.findAll()) {
            summaries.add(p.getSummary());
        }
        return summaries;
    }

    public List<Product> findByName(String name) {
        return repository.findAll().stream()
                .filter(p -> p.getName().contains(name))
                .toList();
    }
}
