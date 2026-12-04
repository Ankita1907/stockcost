package com.ankita.inventory.organization;

import java.time.Instant;

public record OrganizationResponse(
        Long id,
        String code,
        String name,
        Instant createdAt
) {

    
    public static OrganizationResponse from(Organization org) {
        return new OrganizationResponse(
                org.getId(),
                org.getCode(),
                org.getName(),
                org.getCreatedAt());
    }
}