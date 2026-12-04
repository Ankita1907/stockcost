package com.ankita.inventory.organization;

import java.time.Instant;

public record SubinventoryResponse(
        Long id,
        Long organizationId,
        String code,
        String description,
        Instant createdAt
) {

    public static SubinventoryResponse from(Subinventory sub) {
        return new SubinventoryResponse(
                sub.getId(),
                sub.getOrganization().getId(),   
                sub.getCode(),
                sub.getDescription(),
                sub.getCreatedAt());
    }
}