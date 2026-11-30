package org.ghizlane.customerservice.controllers;

import org.ghizlane.customerservice.dtos.CustomerRequest;
import org.ghizlane.customerservice.entities.Customer;
import org.ghizlane.customerservice.services.CustomerService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Customer save(
            @Valid @RequestBody CustomerRequest request
    ) {
        return service.save(request);
    }

    @GetMapping
    public List<Customer> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Customer findById(@PathVariable String id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public Customer update(
            @PathVariable String id,
            @Valid @RequestBody CustomerRequest request
    ) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        service.delete(id);
    }
}