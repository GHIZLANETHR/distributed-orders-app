package org.ghizlane.inventory.command.domain;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;
import org.ghizlane.inventory.command.api.CreateProductCommand;
import org.ghizlane.inventory.command.api.ReserveStockCommand;
import org.ghizlane.inventory.domain.ProductStatus;
import org.ghizlane.inventory.event.ProductCreatedEvent;
import org.ghizlane.inventory.event.StockReservedEvent;

import java.math.BigDecimal;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
public class ProductAggregate {

    @AggregateIdentifier
    private String id;

    private String name;
    private BigDecimal price;
    private int stockQuantity;
    private ProductStatus status;

    protected ProductAggregate() {
    }

    @CommandHandler
    public ProductAggregate(CreateProductCommand command) {
        if (command.price().signum() < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }

        if (command.stockQuantity() < 0) {
            throw new IllegalArgumentException("Stock cannot be negative");
        }

        apply(new ProductCreatedEvent(
                command.id(),
                command.categoryId(),
                command.name(),
                command.price(),
                command.stockQuantity(),
                command.status()
        ));
    }

    @CommandHandler
    public void handle(ReserveStockCommand command) {
        if (command.quantity() <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }

        if (stockQuantity < command.quantity()) {
            throw new IllegalStateException("Insufficient stock for product " + id);
        }

        apply(new StockReservedEvent(
                id,
                command.orderId(),
                command.quantity(),
                stockQuantity - command.quantity()
        ));
    }

    @EventSourcingHandler
    public void on(ProductCreatedEvent event) {
        id = event.id();
        name = event.name();
        price = event.price();
        stockQuantity = event.stockQuantity();
        status = event.status();
    }

    @EventSourcingHandler
    public void on(StockReservedEvent event) {
        stockQuantity = event.remainingQuantity();

        if (stockQuantity == 0) {
            status = ProductStatus.OUT_OF_STOCK;
        }
    }
}