package org.ghizlane.order.command.api;

import org.axonframework.modelling.command.TargetAggregateIdentifier;
import org.ghizlane.order.domain.OrderLineData;

import java.time.Instant;
import java.util.List;

public record CreateOrderCommand(
        @TargetAggregateIdentifier String id,
        String customerId,
        Instant deliveryDate,
        String deliveryAddress,
        List<OrderLineData> lines
) {}