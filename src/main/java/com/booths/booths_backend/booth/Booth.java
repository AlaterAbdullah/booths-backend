package com.booths.booths_backend.booth;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.UUID;

@Entity
@Table(name = "booths")
public class Booth {
@Id
private UUID id;
private String slug;
private String name;
private String about;
private boolean isHomeBusiness;
private String city;
private String area;
private String logoUrl;
private String coverUrl;
private BigDecimal ratingAverage;
private int ratingCount;
private String status;

protected Booth() {

}

public UUID getId() { return id; }
    public String getSlug() { return slug; }
    public String getName() { return name; }
    public String getAbout() { return about; }
    public boolean isHomeBusiness() { return isHomeBusiness; }
    public String getCity() { return city; }
    public String getArea() { return area; }
    public String getLogoUrl() { return logoUrl; }
    public String getCoverUrl() { return coverUrl; }
    public BigDecimal getRatingAverage() { return ratingAverage; }
    public int getRatingCount() { return ratingCount; }
    public String getStatus() { return status; }

}
