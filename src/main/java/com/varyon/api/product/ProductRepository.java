package com.varyon.api.product;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("""
        SELECT DISTINCT p FROM Product p
        LEFT JOIN p.tags t
        WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :query, '%'))
           OR LOWER(p.storeLabel) LIKE LOWER(CONCAT('%', :query, '%'))
           OR LOWER(t) LIKE LOWER(CONCAT('%', :query, '%'))
    """)
    List<Product> search(@Param("query") String query);

    List<Product> findByStore(StoreType store);

    List<Product> findByCategory(String category);

    @Query("SELECT DISTINCT p.category FROM Product p WHERE p.category IS NOT NULL ORDER BY p.category")
    List<String> findDistinctCategories();
}
