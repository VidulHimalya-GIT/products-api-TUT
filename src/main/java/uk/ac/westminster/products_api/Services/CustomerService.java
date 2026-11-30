package uk.ac.westminster.products_api.Services;

import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.Model.Address;
import uk.ac.westminster.products_api.Model.Customer;

@Service
public class CustomerService {

    public Customer getById(Long id) {
        Address address = new Address("115 New Cavendish Street", "london", "W1W 6UW");
        return new Customer(id, "Ada Lovelace", "ada@example.com", address);
    }
}
