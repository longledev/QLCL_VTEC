package com.felix.service;

import java.util.List;
import com.felix.domain.Checking;

public interface CheckingService extends GenericService<Checking> {

    public List<Checking> find(String keyword);

    public List<Checking> find(String code, String name, Long zoneId, Integer skip, Integer limit);

    public Checking findByCode(String code);
    
    public Checking findByName(String name);

    public Boolean checkUsed(String code);

}
