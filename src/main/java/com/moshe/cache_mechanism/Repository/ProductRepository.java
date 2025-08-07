package com.moshe.cache_mechanism.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.moshe.cache_mechanism.DTO.SearchCriteria;
import com.moshe.cache_mechanism.Entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("""
            SELECT p FROM Product p WHERE
            LOWER(p.title) LIKE LOWER(CONCAT('%', :#{#criteria.query}, '%'))
            OR LOWER(p.description) LIKE LOWER(CONCAT('%', :#{#criteria.query}, '%'))
            """)
    public List<Product> findByCriteria(SearchCriteria criteria);

}
