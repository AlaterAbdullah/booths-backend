package com.booths.booths_backend.category;

import java.util.Locale;

public record CategoryResponse(String slug, String name, String icon) {

   static CategoryResponse from(Category category, Locale locale) {
    return new CategoryResponse(category.getSlug(), category.nameIn(locale), category.getIcon());
   }


}
