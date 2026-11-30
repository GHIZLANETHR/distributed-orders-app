package org.ghizlane.customerservice.command;

public record CreateCustomerCommand(
        String id,
        String name,
        String address,
        String email,
        String phone
) {
}