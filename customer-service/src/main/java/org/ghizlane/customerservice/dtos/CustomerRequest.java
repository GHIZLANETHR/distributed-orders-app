package org.ghizlane.customerservice.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CustomerRequest(

        @NotBlank
        String name,

        @NotBlank
        String address,

        @NotBlank
        @Email
        String email,

        String phone

) {
}