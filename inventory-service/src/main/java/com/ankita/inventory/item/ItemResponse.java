package com.ankita.inventory.item;

import java.time.Instant;


public record ItemResponse(
        Long id,
        String itemNumber,
        String description,
        String uom,
        Instant createdAt
) {

    public static ItemResponse from(Item item) {
        return new ItemResponse(
                item.getId(),
                item.getItemNumber(),
                item.getDescription(),
                item.getUom(),
                item.getCreatedAt());
    }
}
