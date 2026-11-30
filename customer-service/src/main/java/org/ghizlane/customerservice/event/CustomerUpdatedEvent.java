package org.ghizlane.customerservice.event;

public record CustomerUpdatedEvent(
        String id,
        String name,
        String address,
        String email,
        String phone
) {}