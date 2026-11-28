package com.booths.booths_backend.category;

import java.util.Locale;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table(name = "categories")
public class Category {

    @Id
    private UUID id;
    private 
    String slug;
    private String nameEn;
    private String nameAr;
    private String icon;
    private int sortOrder;

    protected Category() {
        
    }

    public String getSlug() {
        return slug;
    }

    public String getIcon() {
        return icon;
    }

    public String nameIn(Locale locale) {
        return "ar".equals(locale.getLanguage()) ? nameAr : nameEn;
    }

    
}
