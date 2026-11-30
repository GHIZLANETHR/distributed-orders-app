
package org.ghizlane.customerservice.controller;

import org.ghizlane.customerservice.entity.Customer;
import org.ghizlane.customerservice.query.FindAllCustomersQuery;
import org.ghizlane.customerservice.query.FindCustomerByIdQuery;
import org.axonframework.messaging.queryhandling.gateway.QueryGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/customers")
public class CustomerQueryController {

    private final QueryGateway queryGateway;

    public CustomerQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping
    public CompletableFuture<List<Customer>> getAllCustomers() {
        return queryGateway.queryMany(
                new FindAllCustomersQuery(),
                Customer.class
        );
    }

    @GetMapping("/{id}")
    public CompletableFuture<ResponseEntity<Customer>> getCustomerById(
            @PathVariable String id) {

        return queryGateway.query(
                new FindCustomerByIdQuery(id),
                Customer.class
        ).thenApply(customer ->
                ResponseEntity.ok(customer)
        ).exceptionally(error ->
                ResponseEntity.notFound().build()
        );
    }
}
