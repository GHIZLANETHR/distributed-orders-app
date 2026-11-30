package org.ghizlane.customerservice.event;

public record CustomerCreatedEvent(
        String id,
        String name,
        String address,
        String email,
        String phone
) {
}