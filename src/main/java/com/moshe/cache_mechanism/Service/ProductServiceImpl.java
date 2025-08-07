package com.moshe.cache_mechanism.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.moshe.cache_mechanism.DTO.SearchCriteria;
import com.moshe.cache_mechanism.DTO.SearchResult;
import com.moshe.cache_mechanism.Entity.Product;
import com.moshe.cache_mechanism.Repository.ProductRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public SearchResult findByCriteria(SearchCriteria criteria) {
        long startTime = System.currentTimeMillis();

        SearchResult result = new SearchResult();
        List<Product> products = productRepository.findByCriteria(criteria);
        result.setSource("Database");

        if (products == null || products.isEmpty()) {
            products = this.getFromExternalApi(criteria);
            result.setSource("External API");
        }

        result.setProducts(products);
        result.setTotal(products.size());
        result.setTimeTookInMS(System.currentTimeMillis() - startTime);
        return result;
    }

    private List<Product> getFromExternalApi(SearchCriteria criteria) {
        List<Product> products = new ArrayList<>();
        Integer skip = criteria.getPage() * criteria.getLimit();
        String apiUrl = new StringBuffer("https://dummyjson.com/products")
                .append("?limit=")
                .append(criteria.getLimit())
                .append("&skip=")
                .append(skip)
                .toString();

        // Handling external API call & JSON parsing
        try {
            RestTemplate restTemplate = new RestTemplate();
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

            ResponseEntity<String> response = restTemplate.getForEntity(apiUrl, String.class);
            JsonNode jsonNode = objectMapper.readTree(response.getBody()).get("products");
            Product[] array = objectMapper.readValue(jsonNode.toString(), Product[].class);
            products = Arrays.asList(array);

        } catch (Exception e) {
            log.error("Had issues fetching products from external API: {}", e.getMessage());
            e.printStackTrace();
        }

        // Handling caching & insert into database
        try {
            List<Product> newProducts = products.stream()
                    .filter(product -> !productRepository.existsById(product.getId()))
                    .toList();

            // Saving just the new products to avoid duplicates
            productRepository.saveAll(newProducts);
        } catch (Exception e) {
            log.error("Had issues saving products to database: {}", e.getMessage());
            e.printStackTrace();
        }

        return products;
    }

}
