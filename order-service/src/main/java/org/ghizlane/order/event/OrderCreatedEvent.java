package org.ghizlane.order.event;

import org.ghizlane.order.domain.OrderLineData;
import org.ghizlane.order.domain.OrderStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public record OrderCreatedEvent(
        String id,
        String customerId,
        Instant orderDate,
        Instant deliveryDate,
        String deliveryAddress,
        OrderStatus status,
        List<OrderLineData> lines,
        BigDecimal total
) {}