package org.ghizlane.customerservice.query;

import org.ghizlane.customerservice.entity.Customer;
import org.ghizlane.customerservice.repository.CustomerRepository;
import org.axonframework.messaging.queryhandling.annotation.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class CustomerQueryHandler {

    private final CustomerRepository customerRepository;

    public CustomerQueryHandler(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @QueryHandler
    public List<Customer> handle(FindAllCustomersQuery query) {
        return customerRepository.findAll();
    }

    @QueryHandler
    public Optional<Customer> handle(FindCustomerByIdQuery query) {
        return customerRepository.findById(query.id());
    }
}