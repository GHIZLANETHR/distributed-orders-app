package org.ghizlane.customerservice.command;

import org.ghizlane.customerservice.event.CustomerCreatedEvent;
import org.axonframework.messaging.commandhandling.annotation.CommandHandler;
import org.axonframework.messaging.eventhandling.gateway.EventAppender;
import org.springframework.stereotype.Component;

@Component
public class CustomerCommandHandler {

    @CommandHandler
    public void handle(
            CreateCustomerCommand command,
            EventAppender eventAppender
    ) {
        if (command.id() == null || command.id().isBlank()) {
            throw new IllegalArgumentException("Customer ID is required");
        }

        if (command.name() == null || command.name().isBlank()) {
            throw new IllegalArgumentException("Customer name is required");
        }

        eventAppender.append(
                new CustomerCreatedEvent(
                        command.id(),
                        command.name(),
                        command.address(),
                        command.email(),
                        command.phone()
                )
        );
    }
}