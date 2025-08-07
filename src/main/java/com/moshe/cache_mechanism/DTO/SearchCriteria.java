package com.moshe.cache_mechanism.DTO;

import lombok.Data;

@Data
public class SearchCriteria {

    private String q;
    private Integer page = 1;
    private Integer limit = 10;

    public String getQuery() {
        return q;
    }

}
