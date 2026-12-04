package com.ankita.inventory.organization;

import java.time.Instant;

import jakarta.persistence.*;

@Entity 
@Table(name = "subinventories",
    uniqueConstraints = @UniqueConstraint (name="uq_subinventory_org_code",
        columnNames = {"organization_id","code"}
    )
)

public class Subinventory {
    
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)

    private Long id;

    @ManyToOne (fetch = FetchType.LAZY, optional = false)
    @JoinColumn (name = "organization_id", nullable = false)
    private Organization organization;

    @Column (nullable = false, length = 10)
    private String code;

    @Column (length = 255)
    private String description;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;


    public Long getId() {
        return id;
    }
    public String getCode() {
        return code;
    }
    public String getDescription() {
        return description;
    }
    public Organization getOrganization() {
        return organization;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCode(String code) {
        this.code = code;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public void setOrganization(Organization organization) {
    this.organization = organization;
    }
    
    @PrePersist
    void onCreate() {
        createdAt = Instant.now();
    }

}
