package com.ankita.inventory.organization;
import java.time.Instant;

import jakarta.persistence.*;

@Entity 
@Table(name = "organizations")

public class Organization {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String code;
    private String name;
    private Instant createdAt;

    public Organization()
    {

    }

    public String getCode() {
        return code;
    }
    public String getName() {
        return name;
    }
    public Instant getCreatedAt() {
        return createdAt;
    }
    
}
