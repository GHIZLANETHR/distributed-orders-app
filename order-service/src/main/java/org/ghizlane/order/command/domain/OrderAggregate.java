package org.ghizlane.order.command.domain;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;
import org.ghizlane.order.command.api.CreateOrderCommand;
import org.ghizlane.order.domain.OrderLineData;
import org.ghizlane.order.domain.OrderStatus;
import org.ghizlane.order.event.OrderCreatedEvent;

import java.math.BigDecimal;
import java.time.Instant;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
public class OrderAggregate {

    @AggregateIdentifier
    private String id;

    private String customerId;
    private OrderStatus status;
    private BigDecimal total;

    protected OrderAggregate() {
    }

    @CommandHandler
    public OrderAggregate(CreateOrderCommand command) {
        if (command.lines() == null || command.lines().isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one line");
        }

        if (command.deliveryDate().isBefore(Instant.now())) {
            throw new IllegalArgumentException("Delivery date must be in the future");
        }

        command.lines().forEach(this::validateLine);

        BigDecimal total = command.lines().stream()
                .map(OrderLineData::total)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        apply(new OrderCreatedEvent(
                command.id(),
                command.customerId(),
                Instant.now(),
                command.deliveryDate(),
                command.deliveryAddress(),
                OrderStatus.CREATED,
                command.lines(),
                total
        ));
    }

    private void validateLine(OrderLineData line) {
        if (line.quantity() <= 0) {
            throw new IllegalArgumentException("Line quantity must be positive");
        }

        if (line.unitPrice().signum() < 0) {
            throw new IllegalArgumentException("Unit price cannot be negative");
        }

        if (line.discount().signum() < 0 ||
                line.discount().compareTo(BigDecimal.ONE) > 0) {
            throw new IllegalArgumentException(
                    "Discount must be between 0 and 1"
            );
        }
    }

    @EventSourcingHandler
    public void on(OrderCreatedEvent event) {
        id = event.id();
        customerId = event.customerId();
        status = event.status();
        total = event.total();
    }
}