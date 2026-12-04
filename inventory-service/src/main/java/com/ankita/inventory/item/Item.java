package com.ankita.inventory.item;

import java.time.Instant;

import jakarta.persistence.*;

@Entity 
@Table (name="items")

public class Item {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false , length =40, unique = true)
    private String item_number;

    @Column (length = 255)
    private String description;

    @Column (nullable = false,length = 10)
    private String uom="EA";

    @Column (nullable = false, updatable = false)
    private Instant createdAt;

    public Long getId() {
        return id;
    }
    public String getItem_number() {
        return item_number;
    }
    public String getDescription() {
        return description;
    }
    public Instant getCreatedAt() {
        return createdAt;
    }
    public String getUom() {
        return uom;
    }

   @PrePersist
    void onCreate() {
        createdAt = Instant.now();
    }

    public void setItem_number(String item_number) {
        this.item_number = item_number;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setUom(String uom) {
        this.uom = uom;
    }
    
}
