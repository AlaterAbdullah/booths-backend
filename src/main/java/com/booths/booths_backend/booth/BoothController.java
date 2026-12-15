package com.booths.booths_backend.booth;

import com.booths.booths_backend.category.CategoryRepository;
import com.booths.booths_backend.product.ProductRepository;
import com.booths.booths_backend.product.ProductSummaryResponse;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;


@RestController
public class BoothController {
    private final BoothRepository boothRepository;
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public BoothController(BoothRepository boothRepository,
                           CategoryRepository categoryRepository,
                           ProductRepository productRepository) {
        this.boothRepository = boothRepository;
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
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

    /**
     * The booth page: header info plus its active products.
     * ?category=clothes limits the products to one category (e.g. when the user came from Clothes).
     * Booths that are not LIVE are treated as not found.
     */
    @GetMapping("/api/v1/booths/{slug}")
    public BoothDetailResponse getBooth(@PathVariable String slug,
                                        @RequestParam(required = false) String category) {
        Booth booth = boothRepository.findBySlugAndStatus(slug, "LIVE")
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Booth not found"));

        if (category != null && !categoryRepository.existsBySlug(category)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found");
        }

        List<ProductSummaryResponse> products = productRepository
                .findActiveSummariesForBooth(booth.getId(), category).stream()
                .map(ProductSummaryResponse::from)
                .toList();

        return BoothDetailResponse.from(booth, products);
    }
}
