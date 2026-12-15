package com.booths.booths_backend.booth;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "booths")
public class Booth {

    @Id
    private UUID id;
    private String slug;
    private String name;
    private String logoUrl;
    private String city;
    // Named isHomeBusiness so it maps to the is_home_business column.
    private boolean isHomeBusiness;
    private BigDecimal ratingAverage;
    private int ratingCount;

    protected Booth() {
    }

    public UUID getId() {
        return id;
    }

    public String getSlug() {
        return slug;
    }

    public String getName() {
        return name;
    }

    public String getLogoUrl() {
        return logoUrl;
    }

    public String getCity() {
        return city;
    }

    public boolean isHomeBusiness() {
        return isHomeBusiness;
    }

    public BigDecimal getRatingAverage() {
        return ratingAverage;
    }

    public int getRatingCount() {
        return ratingCount;
    }
}
