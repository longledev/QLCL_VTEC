package com.felix.service;

import java.util.List;
import com.felix.domain.ProductCode;
import java.util.Set;

public interface ProductCodeService extends GenericService<ProductCode> {

    public List<ProductCode> find(String keyword);
    
    public List<ProductCode> findByIds(Set<Long> ids);

    public List<ProductCode> find(String code, String name, String vendor, Long customerId, Long categoryId, Integer skip, Integer limit);

    public ProductCode findByCode(String code);

    public Boolean checkUsed(String code);

}
