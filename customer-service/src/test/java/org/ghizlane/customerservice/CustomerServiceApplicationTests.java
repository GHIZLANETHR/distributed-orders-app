package org.ghizlane.customerservice;

import org.ghizlane.customerservice.dtos.CustomerRequest;
import org.ghizlane.customerservice.entities.Customer;
import org.ghizlane.customerservice.repositories.CustomerRepository;
import org.ghizlane.customerservice.services.CustomerService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    private CustomerRepository repository;

    @InjectMocks
    private CustomerService service;

    private CustomerRequest request;

    @BeforeEach
    void setUp() {
        request = new CustomerRequest(
                "Sara",
                "Casablanca",
                "sara@gmail.com",
                "0600000000"
        );
    }

    @Test
    void testSaveCustomer() {

        Customer customer = new Customer(
                "Sara",
                "Casablanca",
                "sara@gmail.com",
                "0600000000"
        );

        when(repository.existsByEmail("sara@gmail.com"))
                .thenReturn(false);

        when(repository.save(any(Customer.class)))
                .thenReturn(customer);

        Customer result = service.save(request);

        assertNotNull(result);
        assertEquals("Sara", result.getName());
        assertEquals("sara@gmail.com", result.getEmail());

        verify(repository, times(1)).save(any(Customer.class));
    }

    @Test
    void testFindAllCustomers() {

        List<Customer> customers = List.of(
                new Customer("Sara", "Casa",
                        "sara@gmail.com", "0600000000"),
                new Customer("Ali", "Rabat",
                        "ali@gmail.com", "0611111111")
        );

        when(repository.findAll()).thenReturn(customers);

        List<Customer> result = service.findAll();

        assertEquals(2, result.size());

        verify(repository).findAll();
    }

    @Test
    void testFindCustomerById() {

        Customer customer = new Customer(
                "Sara", "Casa",
                "sara@gmail.com", "0600000000"
        );

        when(repository.findById("C1"))
                .thenReturn(Optional.of(customer));

        Customer result = service.findById("C1");

        assertEquals("Sara", result.getName());
    }

    @Test
    void testCustomerNotFound() {

        when(repository.findById("UNKNOWN"))
                .thenReturn(Optional.empty());

        assertThrows(
                RuntimeException.class,
                () -> service.findById("UNKNOWN")
        );
    }

    @Test
    void testDeleteCustomer() {

        Customer customer = new Customer(
                "Sara", "Casa",
                "sara@gmail.com", "0600000000"
        );

        when(repository.findById("C1"))
                .thenReturn(Optional.of(customer));

        service.delete("C1");

        verify(repository).delete(customer);
    }
}