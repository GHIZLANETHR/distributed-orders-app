package org.ghizlane.customerservice.query.repository;

import org.ghizlane.customerservice.query.entity.CustomerView;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<CustomerView, String> {
    boolean existsByEmail(String email);
}