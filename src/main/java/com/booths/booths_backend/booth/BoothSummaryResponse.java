package com.booths.booths_backend.booth;

import java.math.BigDecimal;
import java.util.UUID;

public record BoothSummaryResponse(
        UUID id,
        String slug,
        String name,
        String logoUrl,
        String city,
        boolean isHomeBusiness,
        BigDecimal ratingAverage,
        int ratingCount) {

    static BoothSummaryResponse from(Booth booth) {
        return new BoothSummaryResponse(
                booth.getId(),
                booth.getSlug(),
                booth.getName(),
                booth.getLogoUrl(),
                booth.getCity(),
                booth.isHomeBusiness(),
                booth.getRatingAverage(),
                booth.getRatingCount());
    }



        }
