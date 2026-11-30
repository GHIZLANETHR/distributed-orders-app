package org.ghizlane.customerservice.services;

import org.ghizlane.customerservice.dtos.CustomerRequest;
import org.ghizlane.customerservice.entities.Customer;
import org.ghizlane.customerservice.repositories.CustomerRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    // Ajouter un client
    public Customer save(CustomerRequest request) {

        if (repository.existsByEmail(request.email())) {
            throw new RuntimeException(
                    "Customer email already exists"
            );
        }

        Customer customer = new Customer(
                request.name(),
                request.address(),
                request.email(),
                request.phone()
        );

        return repository.save(customer);
    }

    // Récupérer tous les clients
    public List<Customer> findAll() {
        return repository.findAll();
    }

    // Chercher un client par ID
    public Customer findById(String id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found")
                );
    }

    // Modifier un client
    public Customer update(
            String id,
            CustomerRequest request
    ) {

        Customer customer = findById(id);

        repository.findByEmail(request.email())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new RuntimeException(
                            "Email already used"
                    );
                });

        customer.setName(request.name());
        customer.setAddress(request.address());
        customer.setEmail(request.email());
        customer.setPhone(request.phone());

        return repository.save(customer);
    }

    // Supprimer un client
    public void delete(String id) {

        Customer customer = findById(id);

        repository.delete(customer);
    }
}