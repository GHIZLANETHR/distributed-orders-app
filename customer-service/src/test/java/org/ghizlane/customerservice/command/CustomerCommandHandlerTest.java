package org.ghizlane.customerservice.command;

import org.ghizlane.customerservice.event.CustomerCreatedEvent;
import org.axonframework.messaging.eventhandling.gateway.EventAppender;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CustomerCommandHandlerTest {

    private final CustomerCommandHandler handler =
            new CustomerCommandHandler();

    private final EventAppender eventAppender =
            mock(EventAppender.class);

    @Test
    void shouldPublishCustomerCreatedEvent() {

        CreateCustomerCommand command = new CreateCustomerCommand(
                "C001",
                "Ghizlane",
                "Mohammedia",
                "ghizlane@example.com",
                "0600000000"
        );

        assertDoesNotThrow(() ->
                handler.handle(command, eventAppender)
        );

        verify(eventAppender).append(
                new CustomerCreatedEvent(
                        "C001",
                        "Ghizlane",
                        "Mohammedia",
                        "ghizlane@example.com",
                        "0600000000"
                )
        );
    }

    @Test
    void shouldRejectCustomerWithoutId() {

        CreateCustomerCommand command = new CreateCustomerCommand(
                "",
                "Ghizlane",
                "Mohammedia",
                "ghizlane@example.com",
                "0600000000"
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> handler.handle(command, eventAppender)
        );

        verifyNoInteractions(eventAppender);
    }

    @Test
    void shouldRejectCustomerWithoutName() {

        CreateCustomerCommand command = new CreateCustomerCommand(
                "C001",
                "",
                "Mohammedia",
                "ghizlane@example.com",
                "0600000000"
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> handler.handle(command, eventAppender)
        );

        verifyNoInteractions(eventAppender);
    }
}