package com.booths.booths_backend.booth;

import com.booths.booths_backend.category.CategoryRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;


@RestController
public class BoothController {
    private final BoothRepository boothRepository;
    private final CategoryRepository categoryRepository;

    public BoothController(BoothRepository boothRepository, CategoryRepository categoryRepository) {
        this.boothRepository = boothRepository;
        this.categoryRepository = categoryRepository;
    }

    @GetMapping("/api/v1/categories/{categorySlug}/booths")
    public List<BoothSummaryResponse> getBoothsInCategory(@PathVariable String categorySlug) {
        if (!categoryRepository.existsBySlug(categorySlug)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found");
        }
        return boothRepository.findLiveBoothsSellingIn(categorySlug).stream()
                .map(BoothSummaryResponse::from)
                .toList();
    }
    
}
