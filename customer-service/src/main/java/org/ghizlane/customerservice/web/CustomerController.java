package org.ghizlane.customerservice.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.ghizlane.customerservice.command.api.CreateCustomerCommand;
import org.ghizlane.customerservice.command.api.DeleteCustomerCommand;
import org.ghizlane.customerservice.command.api.UpdateCustomerCommand;
import org.ghizlane.customerservice.query.api.FindAllCustomersQuery;
import org.ghizlane.customerservice.query.api.FindCustomerByIdQuery;
import org.ghizlane.customerservice.query.entity.CustomerView;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CommandGateway commandGateway;
    private final QueryGateway queryGateway;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CompletableFuture<String> create(
            @Valid @RequestBody CustomerRequest request) {

        String id = UUID.randomUUID().toString();

        return commandGateway.send(new CreateCustomerCommand(
                id,
                request.name(),
                request.address(),
                request.email(),
                request.phone()
        ));
    }

    @PutMapping("/{id}")
    public CompletableFuture<String> update(
            @PathVariable String id,
            @Valid @RequestBody CustomerRequest request) {

        return commandGateway.send(new UpdateCustomerCommand(
                id,
                request.name(),
                request.address(),
                request.email(),
                request.phone()
        ));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public CompletableFuture<Void> delete(@PathVariable String id) {
        return commandGateway.send(new DeleteCustomerCommand(id));
    }

    @GetMapping
    public CompletableFuture<List<CustomerView>> findAll() {
        return queryGateway.query(
                new FindAllCustomersQuery(),
                ResponseTypes.multipleInstancesOf(CustomerView.class)
        );
    }

    @GetMapping("/{id}")
    public CompletableFuture<CustomerView> findById(@PathVariable String id) {
        return queryGateway.query(
                new FindCustomerByIdQuery(id),
                CustomerView.class
        );
    }
}