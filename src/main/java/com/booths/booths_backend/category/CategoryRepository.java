package com.booths.booths_backend.category;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CategoryRepository extends JpaRepository<Category, UUID> {
    @Query(value = """ 
            SELECT * FROM categories ORDER BY sort_order
        """, nativeQuery = true)
        List<Category> findAllIndDisplatOrder();

        @Query(value = """
                SELECT EXISTS ( SELECT 1 FROM categories WHERE slug = :slug )
            """, nativeQuery = true)
            boolean existsBySlug(@Param("slug") String slug);
}
