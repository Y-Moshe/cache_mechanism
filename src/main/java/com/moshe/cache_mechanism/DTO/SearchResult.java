package com.moshe.cache_mechanism.DTO;

import java.util.List;

import com.moshe.cache_mechanism.Entity.Product;

import lombok.Data;

@Data
public class SearchResult {

    private List<Product> products;
    private Integer total;
    private Long timeTookInMS;
    private String source;

}
