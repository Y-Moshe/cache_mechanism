package com.moshe.cache_mechanism.Service;

import com.moshe.cache_mechanism.DTO.SearchCriteria;
import com.moshe.cache_mechanism.DTO.SearchResult;

public interface ProductService {

    SearchResult findByCriteria(SearchCriteria criteria, String cacheKey);

}
