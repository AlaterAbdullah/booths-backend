package com.booths.booths_backend.product;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * One row of ProductRepository.findActiveSummariesForBooth.
 * Getter names match the quoted column aliases in that query.
 */
public interface ProductSummary {
    UUID getId();
    String getName();
    String getCategorySlug();
    String getCurrency();
    BigDecimal getPrice();
    BigDecimal getCompareAtPrice();
    String getImageUrl();
    Boolean getInStock();
}
