package org.ghizlane.inventory.command.api;

import org.axonframework.modelling.command.TargetAggregateIdentifier;
import org.ghizlane.inventory.domain.ProductStatus;

import java.math.BigDecimal;

public record CreateProductCommand(
        @TargetAggregateIdentifier String id,
        String categoryId,
        String name,
        BigDecimal price,
        int stockQuantity,
        ProductStatus status
) {}