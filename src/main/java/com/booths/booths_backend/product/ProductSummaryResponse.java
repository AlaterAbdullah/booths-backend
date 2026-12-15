package com.booths.booths_backend.product;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductSummaryResponse(
        UUID id,
        String name,
        String categorySlug,
        String currency,
        BigDecimal price,
        BigDecimal compareAtPrice,
        String imageUrl,
        boolean inStock) {

    public static ProductSummaryResponse from(ProductSummary p) {
        return new ProductSummaryResponse(
                p.getId(),
                p.getName(),
                p.getCategorySlug(),
                p.getCurrency(),
                p.getPrice(),
                p.getCompareAtPrice(),
                p.getImageUrl(),
                Boolean.TRUE.equals(p.getInStock()));
    }
}
