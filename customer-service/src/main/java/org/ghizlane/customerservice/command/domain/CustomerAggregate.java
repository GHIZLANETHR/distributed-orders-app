package org.ghizlane.customerservice.command.domain;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;
import org.ghizlane.customerservice.command.api.CreateCustomerCommand;
import org.ghizlane.customerservice.command.api.DeleteCustomerCommand;
import org.ghizlane.customerservice.command.api.UpdateCustomerCommand;
import org.ghizlane.customerservice.event.CustomerCreatedEvent;
import org.ghizlane.customerservice.event.CustomerDeletedEvent;
import org.ghizlane.customerservice.event.CustomerUpdatedEvent;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
public class CustomerAggregate {

    @AggregateIdentifier
    private String id;

    private String name;
    private String email;
    private boolean deleted;

    protected CustomerAggregate() {
    }

    @CommandHandler
    public CustomerAggregate(CreateCustomerCommand command) {
        if (command.name() == null || command.name().isBlank()) {
            throw new IllegalArgumentException("Customer name is required");
        }

        if (command.email() == null || command.email().isBlank()) {
            throw new IllegalArgumentException("Customer email is required");
        }

        apply(new CustomerCreatedEvent(
                command.id(),
                command.name(),
                command.address(),
                command.email(),
                command.phone()
        ));
    }

    @CommandHandler
    public void handle(UpdateCustomerCommand command) {
        verifyNotDeleted();

        apply(new CustomerUpdatedEvent(
                command.id(),
                command.name(),
                command.address(),
                command.email(),
                command.phone()
        ));
    }

    @CommandHandler
    public void handle(DeleteCustomerCommand command) {
        verifyNotDeleted();
        apply(new CustomerDeletedEvent(command.id()));
    }

    @EventSourcingHandler
    public void on(CustomerCreatedEvent event) {
        id = event.id();
        name = event.name();
        email = event.email();
        deleted = false;
    }

    @EventSourcingHandler
    public void on(CustomerUpdatedEvent event) {
        name = event.name();
        email = event.email();
    }

    @EventSourcingHandler
    public void on(CustomerDeletedEvent event) {
        deleted = true;
    }

    private void verifyNotDeleted() {
        if (deleted) {
            throw new IllegalStateException("Customer has already been deleted");
        }
    }
}