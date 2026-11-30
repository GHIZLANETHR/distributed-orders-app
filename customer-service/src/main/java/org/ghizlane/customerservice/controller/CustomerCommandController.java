package org.ghizlane.customerservice.controller;

import org.ghizlane.customerservice.command.CreateCustomerCommand;
import org.axonframework.messaging.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/customers")
public class CustomerCommandController {

    private final CommandGateway commandGateway;

    public CustomerCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping
    public ResponseEntity<String> createCustomer(
            @RequestBody CreateCustomerRequest request) {

        String customerId = UUID.randomUUID().toString();

        CreateCustomerCommand command = new CreateCustomerCommand(
                customerId,
                request.name(),
                request.address(),
                request.email(),
                request.phone()
        );

        commandGateway.sendAndWait(command);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(customerId);
    }

    public record CreateCustomerRequest(
            String name,
            String address,
            String email,
            String phone
    ) {
    }
}