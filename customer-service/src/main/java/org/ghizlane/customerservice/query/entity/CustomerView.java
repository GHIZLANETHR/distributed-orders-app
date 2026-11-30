
package org.ghizlane.customerservice.query.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "customers")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerView {

    @Id
    private String id;

    private String name;
    private String address;
    private String email;
    private String phone;
}