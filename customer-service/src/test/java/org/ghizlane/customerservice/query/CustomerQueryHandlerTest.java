
package org.ghizlane.customerservice.query;

import org.ghizlane.customerservice.entity.Customer;
import org.ghizlane.customerservice.repository.CustomerRepository;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CustomerQueryHandlerTest {

    private final CustomerRepository repository =
            mock(CustomerRepository.class);

    private final CustomerQueryHandler handler =
            new CustomerQueryHandler(repository);

    @Test
    void shouldReturnAllCustomers() {
        List<Customer> customers = List.of(
                new Customer("C001", "Ghizlane", "Mohammedia",
                        "ghizlane@example.com", "0600000000")
        );

        when(repository.findAll()).thenReturn(customers);

        List<Customer> result =
                handler.handle(new FindAllCustomersQuery());

        assertEquals(1, result.size());
        assertEquals("Ghizlane", result.get(0).getName());

        verify(repository).findAll();
    }

    @Test
    void shouldFindCustomerById() {
        Customer customer = new Customer(
                "C001", "Ghizlane", "Mohammedia",
                "ghizlane@example.com", "0600000000"
        );

        when(repository.findById("C001"))
                .thenReturn(Optional.of(customer));

        Optional<Customer> result =
                handler.handle(new FindCustomerByIdQuery("C001"));

        assertTrue(result.isPresent());
        assertEquals("C001", result.get().getId());
    }

    @Test
    void shouldReturnEmptyWhenCustomerDoesNotExist() {
        when(repository.findById("UNKNOWN"))
                .thenReturn(Optional.empty());

        Optional<Customer> result =
                handler.handle(new FindCustomerByIdQuery("UNKNOWN"));

        assertTrue(result.isEmpty());
    }
}
