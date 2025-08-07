package com.moshe.cache_mechanism.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.moshe.cache_mechanism.DTO.SearchCriteria;
import com.moshe.cache_mechanism.DTO.SearchResult;
import com.moshe.cache_mechanism.Service.ProductService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/product")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping()
    public ResponseEntity<SearchResult> searchProducts(SearchCriteria criteria, HttpServletRequest request) {
        String cacheKey = request.getQueryString().toLowerCase();
        SearchResult result = productService.findByCriteria(criteria, cacheKey);
        return ResponseEntity.ok(result);
    }
}
