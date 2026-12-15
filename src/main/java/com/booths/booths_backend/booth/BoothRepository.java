package com.booths.booths_backend.booth;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

import java.util.UUID;

public interface BoothRepository extends JpaRepository<Booth, UUID> {
    
 @Query(value = """
            SELECT b.*
            FROM booths b
            WHERE b.status = 'LIVE'
              AND EXISTS (
                  SELECT 1
                  FROM products p
                  JOIN categories c ON c.id = p.category_id
                  WHERE p.booth_id = b.id
                    AND p.is_active = true
                    AND c.slug = :categorySlug
              )
            ORDER BY b.rating_average DESC, b.name
            """, nativeQuery = true)
            List<Booth> findLiveBoothsSellingIn(@Param("categorySlug") String categorySlug);

    Optional<Booth> findBySlugAndStatus(String slug, String status);
}
