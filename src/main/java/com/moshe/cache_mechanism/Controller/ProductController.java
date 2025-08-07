package com.moshe.cache_mechanism.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.moshe.cache_mechanism.Annotation.UseCache;
import com.moshe.cache_mechanism.DTO.SearchCriteria;
import com.moshe.cache_mechanism.DTO.SearchResult;
import com.moshe.cache_mechanism.Service.ProductService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/product")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping()
    @UseCache(expirationTimeMs = 30000L) // 1 minute cache
    public ResponseEntity<SearchResult> searchProducts(SearchCriteria criteria) {
        SearchResult result = productService.findByCriteria(criteria);
        return ResponseEntity.ok(result);
    }

}
