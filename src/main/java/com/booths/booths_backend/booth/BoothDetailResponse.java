package com.booths.booths_backend.booth;

import com.booths.booths_backend.product.ProductSummaryResponse;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public record BoothDetailResponse(
        UUID id,
        String slug,
        String name,
        String about,
        String logoUrl,
        String coverUrl,
        String city,
        String area,
        boolean isHomeBusiness,
        BigDecimal ratingAverage,
        int ratingCount,
        List<ProductSummaryResponse> products) {

    static BoothDetailResponse from(Booth booth, List<ProductSummaryResponse> products) {
        return new BoothDetailResponse(
                booth.getId(),
                booth.getSlug(),
                booth.getName(),
                booth.getAbout(),
                booth.getLogoUrl(),
                booth.getCoverUrl(),
                booth.getCity(),
                booth.getArea(),
                booth.isHomeBusiness(),
                booth.getRatingAverage(),
                booth.getRatingCount(),
                products);
    }
}
