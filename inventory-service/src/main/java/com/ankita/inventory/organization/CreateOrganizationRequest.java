package com.ankita.inventory.organization;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;


public record CreateOrganizationRequest(

        @NotBlank(message = "Code is required")
        @Size(max = 10, message = "Code must be within 10 characters")
        @Pattern(regexp = "^[A-Za-z0-9_-]+$", message = "Code may only contain letters, digits, '_' and '-'")
        String code,

        @NotBlank(message = "Name is required")
        @Size(max = 100, message = "Name must be within 100 characters")
        String name
) {}