package com.booths.booths_backend.product;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;

@Entity
@Table(name = "products")
public class Product {

    @Id
    private UUID id;
    private UUID boothId;
    private UUID categoryId;
    private String name;
    private String description;
    private String currency;
    private boolean isActive;

    protected Product() {
    }

    public UUID getId() { return id; }
    public UUID getBoothId() { return boothId; }
    public UUID getCategoryId() { return categoryId; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getCurrency() { return currency; }
    public boolean isActive() { return isActive; }
}
