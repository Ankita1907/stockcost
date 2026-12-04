package com.ankita.inventory.organization;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;


public record CreateSubinventoryRequest(

        @NotBlank(message = "Code is required")
        @Size(max = 10, message = "Code must be within 10 characters")
        @Pattern(regexp = "^[A-Za-z0-9_-]+$", message = "Code may only contain letters, digits, '_' and '-'")
        String code,

        @Size(max = 255, message = "Description must be within 255 characters")
        String description      // optional: may be null or left out
) {}