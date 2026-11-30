package org.ghizlane.customerservice.command.api;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record DeleteCustomerCommand(
        @TargetAggregateIdentifier String id
) {}