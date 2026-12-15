package com.booths.booths_backend.product;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, UUID> {

    /**
     * Active products of a booth, one row each, for the booth page.
     * price / compareAtPrice come from the cheapest variant, so a discount badge
     * always matches the "from" price shown. Products with no variants are left out
     * because they can't be bought. categorySlug is optional (null = all categories).
     */
    @Query(value = """
            SELECT p.id                AS "id",
                   p.name              AS "name",
                   c.slug              AS "categorySlug",
                   p.currency          AS "currency",
                   v.price             AS "price",
                   v.compare_at_price  AS "compareAtPrice",
                   img.url             AS "imageUrl",
                   EXISTS (
                       SELECT 1 FROM product_variants s
                       WHERE s.product_id = p.id AND s.stock > 0
                   )                   AS "inStock"
            FROM products p
            JOIN categories c ON c.id = p.category_id
            JOIN LATERAL (
                SELECT pv.price, pv.compare_at_price
                FROM product_variants pv
                WHERE pv.product_id = p.id
                ORDER BY pv.price, pv.sort_order
                LIMIT 1
            ) v ON true
            LEFT JOIN LATERAL (
                SELECT pi.url
                FROM product_images pi
                WHERE pi.product_id = p.id
                ORDER BY pi.sort_order
                LIMIT 1
            ) img ON true
            WHERE p.booth_id = :boothId
              AND p.is_active = true
              AND (CAST(:categorySlug AS text) IS NULL OR c.slug = CAST(:categorySlug AS text))
            ORDER BY c.sort_order, p.created_at, p.name
            """, nativeQuery = true)
    List<ProductSummary> findActiveSummariesForBooth(@Param("boothId") UUID boothId,
                                                     @Param("categorySlug") String categorySlug);
}
