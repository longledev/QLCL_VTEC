package com.felix.service;

import java.util.List;
import com.felix.domain.Zone;

public interface ZoneService extends GenericService<Zone> {

    public List<Zone> find(String keyword);

    public List<Zone> find(String code, String name, Integer skip, Integer limit);

    public Zone findByCode(String code);
    
    public Zone findByName(String name);

    public Boolean checkUsed(String code);

}
