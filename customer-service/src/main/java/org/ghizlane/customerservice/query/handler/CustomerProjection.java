package org.ghizlane.customerservice.query.handler;

import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.ghizlane.customerservice.event.CustomerCreatedEvent;
import org.ghizlane.customerservice.event.CustomerDeletedEvent;
import org.ghizlane.customerservice.event.CustomerUpdatedEvent;
import org.ghizlane.customerservice.query.api.FindAllCustomersQuery;
import org.ghizlane.customerservice.query.api.FindCustomerByIdQuery;
import org.ghizlane.customerservice.query.entity.CustomerView;
import org.ghizlane.customerservice.query.repository.CustomerRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class CustomerProjection {

    private final CustomerRepository repository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @EventHandler
    public void on(CustomerCreatedEvent event) {
        repository.save(CustomerView.builder()
                .id(event.id())
                .name(event.name())
                .address(event.address())
                .email(event.email())
                .phone(event.phone())
                .build());

        kafkaTemplate.send("customer-events", event.id(), event);
    }

    @EventHandler
    public void on(CustomerUpdatedEvent event) {
        CustomerView customer = repository.findById(event.id())
                .orElseThrow();

        customer.setName(event.name());
        customer.setAddress(event.address());
        customer.setEmail(event.email());
        customer.setPhone(event.phone());

        repository.save(customer);
    }

    @EventHandler
    public void on(CustomerDeletedEvent event) {
        repository.deleteById(event.id());
    }

    @QueryHandler
    public List<CustomerView> handle(FindAllCustomersQuery query) {
        return repository.findAll();
    }

    @QueryHandler
    public CustomerView handle(FindCustomerByIdQuery query) {
        return repository.findById(query.id())
                .orElseThrow(() -> new IllegalArgumentException("Customer not found"));
    }
}