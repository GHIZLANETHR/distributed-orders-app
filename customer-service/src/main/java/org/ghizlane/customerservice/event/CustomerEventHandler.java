package org.ghizlane.customerservice.event;

import org.ghizlane.customerservice.entity.Customer;
import org.ghizlane.customerservice.repository.CustomerRepository;
import org.axonframework.messaging.eventhandling.annotation.EventHandler;
import org.springframework.stereotype.Component;

@Component
public class CustomerEventHandler {

    private final CustomerRepository customerRepository;

    public CustomerEventHandler(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @EventHandler
    public void on(CustomerCreatedEvent event) {

        Customer customer = new Customer(
                event.id(),
                event.name(),
                event.address(),
                event.email(),
                event.phone()
        );

        customerRepository.save(customer);
    }
}