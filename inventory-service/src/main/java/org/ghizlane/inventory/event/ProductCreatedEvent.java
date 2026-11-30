package org.ghizlane.inventory.event;

import org.ghizlane.inventory.domain.ProductStatus;

import java.math.BigDecimal;

public record ProductCreatedEvent(
        String id,
        String categoryId,
        String name,
        BigDecimal price,
        int stockQuantity,
        ProductStatus status
) {}