package org.ghizlane.inventory.event;

public record StockReservedEvent(
        String productId,
        String orderId,
        int quantity,
        int remainingQuantity
) {}