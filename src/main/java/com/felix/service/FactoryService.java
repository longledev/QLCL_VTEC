package com.felix.service;

import java.util.List;
import com.felix.domain.Factory;
import java.util.Set;

public interface FactoryService extends GenericService<Factory> {

    public List<Factory> find(String keyword);
    
    public List<Factory> findByIds(Set<Long> ids);

    public List<Factory> find(String code, String name, Integer skip, Integer limit);

    public Factory findByCode(String code);

    public Boolean checkUsed(String code);

}
