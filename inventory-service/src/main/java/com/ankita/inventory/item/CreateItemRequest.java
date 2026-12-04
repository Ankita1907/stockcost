package com.ankita.inventory.item;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;


public record CreateItemRequest(

        @NotBlank(message = "Item number is required")
        @Size(max = 40, message = "Item number must be within 40 characters")
        @Pattern(regexp = "^[A-Za-z0-9_.-]+$", message = "Item number may only contain letters, digits, '_', '.' and '-'")
        String itemNumber,

        @Size(max = 255, message = "Description must be within 255 characters")
        String description,     // optional

        @Size(max = 10, message = "UOM must be within 10 characters")
        String uom              // optional: if left out, the item keeps its "EA" default
) {}
